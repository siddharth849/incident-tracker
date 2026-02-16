package com.incidenttracker.backend.dto;

import com.incidenttracker.backend.Constants.Severity;
import com.incidenttracker.backend.Constants.Status;
import lombok.Data;

@Data
public class UpdateIncidentRequest {

    private Severity severity;
    private Status status;
    private String owner;
    private String summary;

    public UpdateIncidentRequest(Severity severity, Status status, String owner, String summary) {
        this.severity = severity;
        this.status = status;
        this.owner = owner;
        this.summary = summary;
    }

    public Severity getSeverity() {
        return severity;
    }

    public void setSeverity(Severity severity) {
        this.severity = severity;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }
}
