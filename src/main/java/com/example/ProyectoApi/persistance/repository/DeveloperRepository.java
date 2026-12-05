package com.example.ProyectoApi.persistance.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.ProyectoApi.persistance.model.Developer;

public interface DeveloperRepository extends JpaRepository<Developer, Long> {

    @Query("select developer.id as devId, developer.name as devName, "
            + "size(developer.projects) as projectCount "
            + "from Developer developer "
            + "order by size(developer.projects) desc, developer.id asc")
    List<DeveloperRankingProjection> findDeveloperRanking();

    interface DeveloperRankingProjection {
        Long getDevId();
        String getDevName();
        Integer getProjectCount();
    }

}
