package com.incidenttracker.backend.repository;

import com.incidenttracker.backend.entity.Incident;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface IncidentRepository extends
        JpaRepository<Incident, String>,
        JpaSpecificationExecutor<Incident> {
}
