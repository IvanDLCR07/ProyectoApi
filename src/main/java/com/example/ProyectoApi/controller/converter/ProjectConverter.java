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

import lombok.AllArgsConstructor;

@Component 
@AllArgsConstructor 
public class ProjectConverter {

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
        project.setStatus(projectDto.getStatus() == null ? null : statusConverter.dtoToEntity(projectDto.getStatus()));
        project.setDevelopers((projectDto.getDevelopers() == null ? Collections.<DeveloperDto>emptySet() : projectDto.getDevelopers()).stream()
                .map(developerDto -> developerDto == null ? null : developerConverter.dtoToEntity(developerDto))
                .collect(Collectors.toSet()));
        project.setTechnologies((projectDto.getTechnologies() == null ? Collections.<TechnologiesDto>emptySet() : projectDto.getTechnologies()).stream()
                .map(technologiesDto -> technologiesDto == null ? null : technologiesConverter.dtoToEntity(technologiesDto))
                .collect(Collectors.toSet()));

        return project;
    }

}
