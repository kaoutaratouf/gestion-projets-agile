package com.example.GestiondeProjetsAgile.service.impl;

import com.example.GestiondeProjetsAgile.dto.response.JournalProjetResponse;
import com.example.GestiondeProjetsAgile.entity.JournalProjet;
import com.example.GestiondeProjetsAgile.entity.enums.ActionJournal;
import com.example.GestiondeProjetsAgile.entity.enums.StatutJournal;
import com.example.GestiondeProjetsAgile.entity.enums.TypeEntite;
import com.example.GestiondeProjetsAgile.mapper.JournalProjetMapper;
import com.example.GestiondeProjetsAgile.repository.JournalProjetRepository;
import com.example.GestiondeProjetsAgile.repository.MembreProjetRepository;
import com.example.GestiondeProjetsAgile.repository.UserRepository;
import com.example.GestiondeProjetsAgile.service.JournalProjetService;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import com.example.GestiondeProjetsAgile.entity.User;
import com.example.GestiondeProjetsAgile.entity.MembreProjet;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class JournalProjetServiceImpl implements JournalProjetService {


    private static final int MAX_PAGE_SIZE = 100;
    private static final int MAX_DETAILS_LENGTH = 500;

    private final JournalProjetRepository journalRepository;
    private final JournalProjetMapper journalMapper;

    private final MembreProjetRepository membreProjetRepository;
    private final UserRepository userRepository;
    public JournalProjetServiceImpl(
            JournalProjetRepository journalRepository,
            JournalProjetMapper journalMapper,
            MembreProjetRepository membreProjetRepository,
            UserRepository userRepository) {

        this.journalRepository = journalRepository;
        this.journalMapper = journalMapper;
        this.membreProjetRepository = membreProjetRepository;
        this.userRepository = userRepository;
    }
    private String roleCourant(Long projetId) {

        String email = utilisateurCourant();

        System.out.println("=== TEST ROLE ===");
        System.out.println("Email : " + email);
        System.out.println("Projet ID : " + projetId);

        return userRepository.findByEmail(email)
                .flatMap(user -> {
                    System.out.println("User ID : " + user.getId());

                    return membreProjetRepository
                            .findByProjetIdAndUserId(projetId, user.getId());
                })
                .map(membre -> {
                    System.out.println("Role trouvé : " + membre.getRole());
                    return membre.getRole().name();
                })
                .orElseGet(() -> {
                    System.out.println("Aucun rôle trouvé !");
                    return "NON_SPECIFIE";
                });
    }

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void enregistrer(ActionJournal action, TypeEntite entite, Long projetId,
                            Long entiteId, StatutJournal statut, String details) {
        JournalProjet ligne = JournalProjet.builder()
                .utilisateur(utilisateurCourant())
                .role(roleCourant(projetId))
                .action(action)
                .entite(entite)
                .projetId(projetId)
                .entiteId(entiteId)
                .statut(statut)
                .details(tronquer(details))
                .adresseIp(adresseIpCourante())
                .build();
        journalRepository.save(ligne);
    }

    @Override
    public List<JournalProjetResponse> findByProjet(Long projetId, int page, int size) {
        PageRequest pageable = PageRequest.of(Math.max(page, 0), Math.min(Math.max(size, 1), MAX_PAGE_SIZE));
        return journalRepository.findByProjetIdOrderByDateActionDesc(projetId, pageable)
                .getContent().stream()
                .map(journalMapper::toResponse)
                .toList();
    }

    private String utilisateurCourant() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated() || auth instanceof AnonymousAuthenticationToken) {
            return "anonymous";
        }
        return auth.getName();
    }

    private String adresseIpCourante() {
        if (RequestContextHolder.getRequestAttributes() instanceof ServletRequestAttributes attributes) {
            return attributes.getRequest().getRemoteAddr();
        }
        return null;
    }

    private String tronquer(String texte) {
        if (texte == null || texte.length() <= MAX_DETAILS_LENGTH) {
            return texte;
        }
        return texte.substring(0, MAX_DETAILS_LENGTH);
    }
}
