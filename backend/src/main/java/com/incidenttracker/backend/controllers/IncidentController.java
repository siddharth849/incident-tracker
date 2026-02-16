package com.incidenttracker.backend.controllers;

import com.incidenttracker.backend.Constants.Severity;
import com.incidenttracker.backend.Constants.Status;
import com.incidenttracker.backend.dto.CreateIncidentRequest;
import com.incidenttracker.backend.dto.UpdateIncidentRequest;
import com.incidenttracker.backend.entity.Incident;
import com.incidenttracker.backend.services.IncidentService;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/incidents")
@CrossOrigin(origins = "*")
public class IncidentController {

    private final IncidentService service;

    public IncidentController(IncidentService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Incident> create(
            @RequestBody CreateIncidentRequest request) {
        return ResponseEntity.ok(service.create(request));
    }

    @GetMapping
    public ResponseEntity<Page<Incident>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String serviceName,
            @RequestParam(required = false) Status status,
            @RequestParam(required = false) Severity severity,
            @RequestParam(required = false) String search,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "desc") String direction
    ) {

        return ResponseEntity.ok(
                service.getIncidents(page, size, serviceName, status, severity, search, sortBy, direction)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<Incident> getById(@PathVariable String id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Incident> update(
            @PathVariable String id,
            @RequestBody UpdateIncidentRequest request) {
        return ResponseEntity.ok(service.update(id, request));
    }
}
