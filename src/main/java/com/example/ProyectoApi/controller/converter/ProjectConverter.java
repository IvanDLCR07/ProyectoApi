package com.example.ProyectoApi.controller.converter;

import java.util.Collections;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.example.ProyectoApi.controller.dto.DeveloperDto;
import com.example.ProyectoApi.controller.dto.ProjectDto;
import com.example.ProyectoApi.controller.dto.TechnologiesDto;
import com.example.ProyectoApi.persistance.model.Developer;
import com.example.ProyectoApi.persistance.model.Project;
import com.example.ProyectoApi.persistance.model.Technologies;
import com.example.ProyectoApi.persistance.repository.StatusRepository;

import lombok.AllArgsConstructor;

@Component 
@AllArgsConstructor 
public class ProjectConverter {

    private final StatusRepository statusRepository;
    private final DeveloperConverter developerConverter;
    private final TechnologiesConverter technologiesConverter;
    private final StatusConverter statusConverter;
    
    public ProjectDto entityToDto(Project project) {
        ProjectDto projectDto = new ProjectDto();
        projectDto.setId(project.getId());
        projectDto.setName(project.getName());
        projectDto.setDescription(project.getDescription());
        projectDto.setStartDate(project.getStartDate());
        projectDto.setEndDate(project.getEndDate());
        projectDto.setRepositoryUrl(project.getRepositoryUrl());
        projectDto.setDemoUrl(project.getDemoUrl());
        projectDto.setPicture(project.getPicture());
        projectDto.setStatus(project.getStatus() == null ? null : statusConverter.entityToDto(project.getStatus()));
        projectDto.setDevelopers((project.getDevelopers() == null ? Collections.<Developer>emptySet() : project.getDevelopers()).stream()
                .map(developerConverter::entityToDto)
                .collect(Collectors.toSet()));
        projectDto.setTechnologies((project.getTechnologies() == null ? Collections.<Technologies>emptySet() : project.getTechnologies()).stream()
                .map(technologiesConverter::entityToDto)
                .collect(Collectors.toSet()));
        return projectDto;
    }

    public Project dtoToEntity(ProjectDto projectDto) {
        Project project = new Project();
        project.setId(projectDto.getId());
        project.setName(projectDto.getName());
        project.setDescription(projectDto.getDescription());
        project.setStartDate(projectDto.getStartDate());
        project.setEndDate(projectDto.getEndDate());
        project.setRepositoryUrl(projectDto.getRepositoryUrl());
        project.setDemoUrl(projectDto.getDemoUrl());
        project.setPicture(projectDto.getPicture());
        if (projectDto.getStatus() != null && projectDto.getStatus().getStatusId() != null) {
            statusRepository.findById(projectDto.getStatus().getStatusId()).ifPresent(project::setStatus);
        } else {
            project.setStatus(null);
        }
        return project;
    }

}
