package com.example.ProyectoApi.service.Impl;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.example.ProyectoApi.persistance.model.Developer;
import com.example.ProyectoApi.persistance.model.Project;
import com.example.ProyectoApi.persistance.model.Status;
import com.example.ProyectoApi.persistance.model.Technologies;
import com.example.ProyectoApi.persistance.repository.DeveloperRepository;
import com.example.ProyectoApi.persistance.repository.ProjectRepository;
import com.example.ProyectoApi.persistance.repository.StatusRepository;
import com.example.ProyectoApi.persistance.repository.TechnologiesRepository;
import com.example.ProyectoApi.service.ProjectService;

import lombok.AllArgsConstructor;

@Service 
@AllArgsConstructor 
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository projectRepository;
    private final StatusRepository statusRepository;
    private final DeveloperRepository developerRepository;
    private final TechnologiesRepository technologiesRepository;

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
    @Transactional
    public Project createProject(Project project) {
        validateProject(project);
        return projectRepository.save(resolveReferences(project));
    }

    @Override
    @Transactional
    public Project updateProject(Long id, Project project) {
        if (projectRepository.existsById(id)) {
            project.setId(id);
            validateProject(project);
            return projectRepository.save(resolveReferences(project));
        }
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Proyecto no encontrado");
    }

    private void validateProject(Project project) {
        InputValidation.requireText(project.getName(), "name", 45);
        InputValidation.optionalText(project.getRepositoryUrl(), "repositoryUrl", 255);
        InputValidation.optionalText(project.getDemoUrl(), "demoUrl", 255);
        InputValidation.optionalText(project.getPicture(), "picture", 255);
    }

    private Project resolveReferences(Project project) {
        if (project.getStatus() != null) {
            Status status = project.getStatus();
            if (status.getStatus_id() == null) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El estado debe incluir su ID");
            }
            project.setStatus(statusRepository.findById(status.getStatus_id())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Estado no encontrado")));
        }

        Set<Developer> developers = project.getDevelopers() == null
                ? new HashSet<>()
                : project.getDevelopers().stream()
                        .map(this::resolveDeveloper)
                        .collect(Collectors.toSet());
        project.setDevelopers(developers);

        Set<Technologies> technologies = project.getTechnologies() == null
                ? new HashSet<>()
                : project.getTechnologies().stream()
                        .map(this::resolveTechnology)
                        .collect(Collectors.toSet());
        project.setTechnologies(technologies);

        return project;
    }

    private Developer resolveDeveloper(Developer developer) {
        if (developer == null || developer.getId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El programador debe incluir su ID");
        }
        return developerRepository.findById(developer.getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Programador no encontrado"));
    }

    private Technologies resolveTechnology(Technologies technology) {
        if (technology == null || technology.getTechId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La tecnología debe incluir su ID");
        }
        return technologiesRepository.findById(technology.getTechId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Tecnología no encontrada"));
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
        if (!projectRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Proyecto no encontrado");
        }
        projectRepository.deleteById(id);
    }

}
