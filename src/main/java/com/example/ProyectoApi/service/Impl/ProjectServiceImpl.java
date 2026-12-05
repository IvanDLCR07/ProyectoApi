package com.example.ProyectoApi.service.Impl;

import java.util.HashSet;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.example.ProyectoApi.persistance.model.Developer;
import com.example.ProyectoApi.persistance.model.Project;
import com.example.ProyectoApi.persistance.repository.DeveloperRepository;
import com.example.ProyectoApi.persistance.repository.ProjectRepository;
import com.example.ProyectoApi.persistance.repository.StatusRepository;
import com.example.ProyectoApi.service.ProjectService;

import lombok.AllArgsConstructor;

@Service 
@AllArgsConstructor 
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository projectRepository;
    private final StatusRepository statusRepository;
    private final DeveloperRepository developerRepository;

    @Override 
    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    @Override
    public List<Project> getProjectsByWord(String word) {
        return projectRepository.findByNameContainingIgnoreCase(word);
    }

    @Override
    public List<Project> getProjectsByStatus(Long statusId) {
        if (!statusRepository.existsById(statusId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Status no encontrado");
        }
        return projectRepository.findByStatusId(statusId);
    }

    @Override
    public Project createProject(Project project) {
        return projectRepository.save(project);
    }

    @Override
    public Project updateProject(Long id, Project project) {
        if (projectRepository.existsById(id)) {
            project.setId(id);
            return projectRepository.save(project);
        }
        return null;
    }

    @Override
    @Transactional
    public Project assignDeveloper(Long projectId, Long devId) {
        Project project = projectRepository.findById(projectId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Proyecto no encontrado"));
        Developer developer = developerRepository.findById(devId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Programador no encontrado"));

        if (project.getDevelopers() == null) {
            project.setDevelopers(new HashSet<>());
        }
        project.getDevelopers().add(developer);

        return projectRepository.save(project);
    }

    @Override
    public void deleteProject(Long id) {
        projectRepository.deleteById(id);
    }

}
