package com.example.ProyectoApi.persistance.model;

import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity 
@Table (name = "technologies")
@NoArgsConstructor 
@Getter 
@Setter 
public class Technologies {
    
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "tech_id")
    private Long techId;
    @Column (name = "tech_name", nullable = false)
    private String techName;

    @ManyToMany(mappedBy = "technologies", fetch = FetchType.LAZY)
    private Set<Project> projects;

}
