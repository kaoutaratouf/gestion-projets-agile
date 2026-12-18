
package com.example.GestiondeProjetsAgile.security;

import com.example.GestiondeProjetsAgile.entity.User;
import com.example.GestiondeProjetsAgile.repository.UserRepository;
import com.example.GestiondeProjetsAgile.repository.MembreProjetRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;
    private final MembreProjetRepository membreRepository;

    public CustomUserDetailsService(
            UserRepository userRepository,
            MembreProjetRepository membreRepository) {
        this.userRepository = userRepository;
        this.membreRepository = membreRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email)
            throws UsernameNotFoundException {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new UsernameNotFoundException("User not found"));

        var membres = membreRepository.findByUserId(user.getId());

        return org.springframework.security.core.userdetails.User
                .withUsername(user.getEmail())
                .password(user.getMotDePasse())
                .authorities(ProjectAuthorities.from(membres))
                .build();
    }
}