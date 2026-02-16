package com.incidenttracker.backend.services;

import com.incidenttracker.backend.Constants.Severity;
import com.incidenttracker.backend.Constants.Status;
import com.incidenttracker.backend.dto.CreateIncidentRequest;
import com.incidenttracker.backend.dto.UpdateIncidentRequest;
import com.incidenttracker.backend.entity.Incident;
import com.incidenttracker.backend.repository.IncidentRepository;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import jakarta.persistence.criteria.Predicate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class IncidentService {

    private final IncidentRepository repository;

    public IncidentService(IncidentRepository repository) {
        this.repository = repository;
    }

    public Incident create(CreateIncidentRequest request) {

        Incident incident = new Incident();
        incident.setTitle(request.getTitle());
        incident.setService(request.getService());
        incident.setSeverity(request.getSeverity());
        incident.setStatus(request.getStatus());
        incident.setOwner(request.getOwner());
        incident.setSummary(request.getSummary());
        incident.setCreatedAt(LocalDateTime.now());
        incident.setUpdatedAt(LocalDateTime.now());

        return repository.save(incident);
    }

    public Page<Incident> getIncidents(
            int page,
            int size,
            String service,
            Status status,
            Severity severity,
            String search,
            String sortBy,
            String direction
    ) {

        Sort sort = Sort.by(
                direction.equalsIgnoreCase("desc") ?
                        Sort.Direction.DESC :
                        Sort.Direction.ASC,
                sortBy
        );

        Pageable pageable = PageRequest.of(page, size, sort);

        Specification<Incident> spec = (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (service != null)
                predicates.add(cb.equal(root.get("service"), service));

            if (status != null)
                predicates.add(cb.equal(root.get("status"), status));

            if (severity != null)
                predicates.add(cb.equal(root.get("severity"), severity));

            if (search != null)
                predicates.add(cb.like(
                        cb.lower(root.get("title")),
                        "%" + search.toLowerCase() + "%"
                ));

            return cb.and(predicates.toArray(new Predicate[0]));
        };

        return repository.findAll(spec, pageable);
    }

    public Incident getById(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Incident not found"));
    }

    public Incident update(String id, UpdateIncidentRequest request) {

        Incident incident = getById(id);

        if (request.getSeverity() != null)
            incident.setSeverity(request.getSeverity());

        if (request.getStatus() != null)
            incident.setStatus(request.getStatus());

        if (request.getOwner() != null)
            incident.setOwner(request.getOwner());

        if (request.getSummary() != null)
            incident.setSummary(request.getSummary());

        incident.setUpdatedAt(LocalDateTime.now());

        return repository.save(incident);
    }
}
