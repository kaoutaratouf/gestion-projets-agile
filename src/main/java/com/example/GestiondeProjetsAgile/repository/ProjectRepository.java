package com.example.GestiondeProjetsAgile.repository;
import com.example.GestiondeProjetsAgile.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProjectRepository extends JpaRepository<Project,Long>{

}
