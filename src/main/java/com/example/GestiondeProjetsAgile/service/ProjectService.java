
package com.example.GestiondeProjetsAgile.service;

import com.example.GestiondeProjetsAgile.dto.request.ProjectRequest;
import com.example.GestiondeProjetsAgile.dto.response.ProjectResponse;

import java.util.List;

public interface ProjectService {

    List<ProjectResponse> findAll();

    ProjectResponse create(ProjectRequest request);

    ProjectResponse findById(Long id);

    ProjectResponse update(Long id, ProjectRequest request);

    void delete(Long id);
}
