package com.example.ProyectoApi.service.Impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.example.ProyectoApi.controller.dto.DeveloperRankingDto;
import com.example.ProyectoApi.persistance.model.Developer;
import com.example.ProyectoApi.persistance.repository.DeveloperRepository;
import com.example.ProyectoApi.service.DeveloperService;

import lombok.AllArgsConstructor;

@Service 
@AllArgsConstructor 
public class DeveloperServiceImpl implements DeveloperService {

    private final DeveloperRepository developerRepository;

    @Override 
    public Developer createDeveloper(Developer developer) {
        InputValidation.requireText(developer.getName(), "name", 45);
        InputValidation.requireText(developer.getSurname(), "surname", 45);
        InputValidation.optionalText(developer.getEmail(), "email", 255);
        InputValidation.optionalText(developer.getLinkedinUrl(), "linkedinUrl", 255);
        InputValidation.optionalText(developer.getGithubUrl(), "githubUrl", 255);
        return developerRepository.save(developer);
    }

    @Override
    @Transactional
    public void deleteDeveloper(Long id) {
        Developer developer = developerRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Programador no encontrado"));
        if (developer.getProjects() != null && !developer.getProjects().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "No se puede borrar un programador asignado a proyectos");
        }
        developerRepository.delete(developer);
    }

    @Override
    public List<DeveloperRankingDto> getRanking() {
        return developerRepository.findDeveloperRanking().stream()
                .map(ranking -> {
                    DeveloperRankingDto dto = new DeveloperRankingDto();
                    dto.setDevId(ranking.getDevId());
                    dto.setDevName(ranking.getDevName());
                    dto.setProjectCount(ranking.getProjectCount());
                    return dto;
                })
                .collect(Collectors.toList());
    }

}
