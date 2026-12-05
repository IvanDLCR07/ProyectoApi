package com.example.ProyectoApi.service;

import java.util.List;

import com.example.ProyectoApi.persistance.model.Project;

public interface ProjectService {

    public List<Project> getAllProjects();
    public List<Project> getProjectsByWord(String word);
    public List<Project> getProjectsByStatus(Long statusId);
    public Project createProject(Project project);
    public Project updateProject(Long id, Project project); 
    public Project assignDeveloper(Long projectId, Long devId);
    public void deleteProject(Long id);

}
