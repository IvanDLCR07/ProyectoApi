package com.example.ProyectoApi.persistance.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.ProyectoApi.persistance.model.Project;

public interface ProjectRepository extends JpaRepository<Project, Long> {

    @Override
    @EntityGraph(attributePaths = {"developers", "technologies", "status"})
    Optional<Project> findById(Long id);

    @Override
    @EntityGraph(attributePaths = {"developers", "technologies", "status"})
    List<Project> findAll();

    @EntityGraph(attributePaths = {"developers", "technologies", "status"})
    List<Project> findByNameContainingIgnoreCase(String word);

    @EntityGraph(attributePaths = {"developers", "technologies", "status"})
    @Query("select project from Project project where project.status.status_id = :statusId")
    List<Project> findByStatusId(@Param("statusId") Long statusId);
    
}
