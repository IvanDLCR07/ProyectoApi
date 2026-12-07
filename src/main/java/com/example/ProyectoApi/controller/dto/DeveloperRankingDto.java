package com.example.ProyectoApi.controller.dto;

import lombok.Data;

@Data
public class DeveloperRankingDto {
    private Long devId;
    private String devName;
    private Integer projectCount;
}
