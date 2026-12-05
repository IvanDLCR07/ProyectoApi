package com.example.ProyectoApi.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ProyectoApi.controller.converter.DeveloperConverter;
import com.example.ProyectoApi.controller.dto.DeveloperDto;
import com.example.ProyectoApi.controller.dto.DeveloperRankingDto;
import com.example.ProyectoApi.service.DeveloperService;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api/v1/developers")
@CrossOrigin
@AllArgsConstructor 
public class DeveloperController {
    
    DeveloperService developerService;
    DeveloperConverter developerConverter;

    @GetMapping("/ranking")
    public ResponseEntity<List<DeveloperRankingDto>> getRanking() {
        return ResponseEntity.status(HttpStatus.OK).body(developerService.getRanking());
    }

    @PostMapping 
    public ResponseEntity<DeveloperDto> createDeveloper(@RequestBody DeveloperDto developerDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(developerConverter.entityToDto(developerService.createDeveloper(developerConverter.dtoToEntity(developerDto))));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<DeveloperDto> deleteDeveloper(@PathVariable Long id) {
        developerService.deleteDeveloper(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

}
