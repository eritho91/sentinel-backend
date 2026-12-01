package se.iths.erikthorell.sentinelbackend.dto;

import lombok.Getter;
import lombok.Setter;
import se.iths.erikthorell.sentinelbackend.entities.*;

import java.time.LocalDateTime;

@Getter
@Setter
public class IncidentResponseDTO {
    private Long id;
    private String incidentNumber;
    private String title;
    private String description;
    private IncidentType type;
    private IncidentStatus status;
    private Priority priority;
    private String organizationName;
    private String reportedBy;
    private String assignedHandler;
    private LocalDateTime createdAt;
    private LocalDateTime closedAt;
    private String resolution;
}