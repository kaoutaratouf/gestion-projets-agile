
package com.example.GestiondeProjetsAgile.security;

import com.example.GestiondeProjetsAgile.entity.MembreProjet;
import com.example.GestiondeProjetsAgile.entity.enums.RoleProjet;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.ArrayList;
import java.util.List;

public class ProjectAuthorities {

    public static List<GrantedAuthority> from(List<MembreProjet> membres) {

        List<GrantedAuthority> authorities = new ArrayList<>();

        for (MembreProjet membre : membres) {

            Long projectId = membre.getProjet().getId();
            RoleProjet role = membre.getRole();

            authorities.add(new SimpleGrantedAuthority(
                    "PROJECT_" + projectId + "_MEMBER_READ"
            ));

            if (role == RoleProjet.SCRUM_MASTER) {

                authorities.add(new SimpleGrantedAuthority(
                        "PROJECT_" + projectId + "_MEMBER_ADD"
                ));

                authorities.add(new SimpleGrantedAuthority(
                        "PROJECT_" + projectId + "_MEMBER_DELETE"
                ));

                authorities.add(new SimpleGrantedAuthority(
                        "PROJECT_" + projectId + "_MEMBER_ROLE_UPDATE"
                ));
            }
        }

        return authorities;
    }
}