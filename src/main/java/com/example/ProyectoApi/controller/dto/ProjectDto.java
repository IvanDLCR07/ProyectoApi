package com.example.ProyectoApi.controller.dto;

import java.time.LocalDate;
import java.util.Set;

import lombok.Data;

@Data 
public class ProjectDto {
    private Long id;
    private String name;
    private String description;
    private LocalDate startDate;
    private LocalDate endDate;
    private String repositoryUrl;
    private String demoUrl;
    private String picture;
    private StatusDto status;
    private Set<DeveloperDto> developers;
    private Set<TechnologiesDto> technologies;
}
