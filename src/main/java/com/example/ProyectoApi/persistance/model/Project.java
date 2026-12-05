package com.example.ProyectoApi.persistance.model;

import java.time.LocalDate;
import java.util.Set;

import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity 
@Table (name = "projects")
@NoArgsConstructor
@Getter 
@Setter 
public class Project {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column (name = "project_id")
    private Long id;

    @Column (name = "project_name")
    private String name;

    @Column (name = "description")
    private String description;

    @Column (name = "start_date")
    private LocalDate startDate;

    @Column (name = "end_date")
    private LocalDate endDate;

    @Column (name = "repository_url")
    private String repositoryUrl;

    @Column (name = "demo_url")
    private String demoUrl;

    @Column (name = "picture")
    private String picture;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "status_id", referencedColumnName = "status_id")
    private Status status;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "technologies_used_in_projects",
            joinColumns = @JoinColumn(name = "projects_project_id", referencedColumnName = "project_id"),
            inverseJoinColumns = @JoinColumn(name = "technologies_tech_id", referencedColumnName = "tech_id"))
    private Set<Technologies> technologies;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "developers_worked_on_projects",
            joinColumns = @JoinColumn(name = "projects_project_id", referencedColumnName = "project_id"),
            inverseJoinColumns = @JoinColumn(name = "developers_dev_id", referencedColumnName = "dev_id"))
    private Set<Developer> developers;

}
