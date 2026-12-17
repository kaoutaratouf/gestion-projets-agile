package com.example.GestiondeProjetsAgile.mapper;




import com.example.GestiondeProjetsAgile.dto.request.UserStoryRequest;
import com.example.GestiondeProjetsAgile.dto.response.UserStoryResponse;
import com.example.GestiondeProjetsAgile.entity.UserStory;
import org.springframework.stereotype.Component;

@Component
public class UserStoryMapper {

    public void updateEntity(UserStory u, UserStoryRequest r) {
        u.setTitre(r.titre());
        u.setAsA(r.asA());
        u.setIWantTo(r.iWantTo());
        u.setSoThat(r.soThat());
        u.setCriteresAcceptation(r.criteresAcceptation());
        u.setPriorite(r.priorite());
    }

    public UserStoryResponse toResponse(UserStory u) {
        return new UserStoryResponse(u.getId(), u.getTitre(), u.getAsA(), u.getIWantTo(),
                u.getSoThat(), u.getRecit(), u.getCriteresAcceptation(), u.getPriorite(),
                u.getRang(), u.getStatut(), u.getDateTerminaison(),
                u.getEpic().getId(), u.getEpic().getTitre());
    }
}

