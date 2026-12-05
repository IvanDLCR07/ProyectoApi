package com.example.ProyectoApi.service.Impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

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
        return developerRepository.save(developer);
    }

    @Override
    public void deleteDeveloper(Long id) {
        developerRepository.deleteById(id);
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
