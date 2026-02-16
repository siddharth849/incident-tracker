package com.incidenttracker.backend.data;


import com.incidenttracker.backend.Constants.Severity;
import com.incidenttracker.backend.Constants.Status;
import com.incidenttracker.backend.entity.Incident;
import com.incidenttracker.backend.repository.IncidentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class DataSeeder implements CommandLineRunner {

    private final IncidentRepository repository;

    // ✅ Constructor Injection
    public DataSeeder(IncidentRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {

        // Safety check
        if (repository == null) {
            System.out.println("Repository NOT injected!");
            return;
        }

        if (repository.count() > 0) return;

        for (int i = 1; i <= 200; i++) {
            Incident incident = new Incident();
            incident.setTitle("Incident " + i);
            incident.setService("Service-" + (i % 5));
            incident.setSeverity(Severity.values()[i % 4]);
            incident.setStatus(Status.values()[i % 3]);
            incident.setOwner("Owner-" + (i % 10));
            incident.setSummary("Auto generated incident summary " + i);
            incident.setCreatedAt(LocalDateTime.now().minusDays(i));
            incident.setUpdatedAt(LocalDateTime.now());

            repository.save(incident);
        }

        System.out.println("✅ Seeded 200 incidents");
    }
}

