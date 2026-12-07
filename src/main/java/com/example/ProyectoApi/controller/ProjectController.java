package com.example.ProyectoApi.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ProyectoApi.controller.converter.ProjectConverter;
import com.example.ProyectoApi.controller.dto.ProjectDto;
import com.example.ProyectoApi.service.ProjectService;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping ("/api/v1/projects")
@CrossOrigin
@AllArgsConstructor
public class ProjectController {
    
    ProjectService projectService;
    ProjectConverter projectConverter;

    @GetMapping 
    public ResponseEntity<List<ProjectDto>> getAllProjects() {
        return ResponseEntity.status(HttpStatus.OK).body(projectService.getAllProjects().stream().map(projectConverter::entityToDto).collect(Collectors.toList()));
    }

    @GetMapping("/status/{statusId}")
    public ResponseEntity<List<ProjectDto>> getProjectsByStatus(@PathVariable Long statusId) {
        return ResponseEntity.status(HttpStatus.OK).body(projectService.getProjectsByStatus(statusId).stream().map(projectConverter::entityToDto).collect(Collectors.toList()));
    }

    @GetMapping ("/{word}")
    public ResponseEntity<List<ProjectDto>> getProjectsByWord(@PathVariable String word) {
        return ResponseEntity.status(HttpStatus.OK).body(projectService.getProjectsByWord(word).stream().map(projectConverter::entityToDto).collect(Collectors.toList()));
    }

    @PostMapping 
    public ResponseEntity<ProjectDto> createProject(@RequestBody ProjectDto projectDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(projectConverter.entityToDto(projectService.createProject(projectConverter.dtoToEntity(projectDto))));
    }

    @PutMapping ("/{id}")
    public ResponseEntity<ProjectDto> updateProject(@PathVariable Long id, @RequestBody ProjectDto projectDto) {
        return ResponseEntity.status(HttpStatus.OK).body(projectConverter.entityToDto(projectService.updateProject(id, projectConverter.dtoToEntity(projectDto))));
    }

    @PostMapping("/{projectId}/developers/{devId}")
    public ResponseEntity<ProjectDto> assignDeveloper(@PathVariable Long projectId, @PathVariable Long devId) {
        return ResponseEntity.status(HttpStatus.OK).body(projectConverter.entityToDto(projectService.assignDeveloper(projectId, devId)));
    }

    @DeleteMapping ("/{id}")
    public ResponseEntity<ProjectDto> deleteProject(@PathVariable Long id) {
        projectService.deleteProject(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
