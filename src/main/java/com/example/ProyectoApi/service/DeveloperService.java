package com.example.ProyectoApi.service;

import java.util.List;

import com.example.ProyectoApi.controller.dto.DeveloperRankingDto;
import com.example.ProyectoApi.persistance.model.Developer;

public interface DeveloperService {
    
    public Developer createDeveloper(Developer developer);
    public void deleteDeveloper(Long id);
    public List<DeveloperRankingDto> getRanking();
}
