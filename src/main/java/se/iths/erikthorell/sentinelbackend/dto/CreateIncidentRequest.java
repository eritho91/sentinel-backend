package se.iths.erikthorell.sentinelbackend.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import se.iths.erikthorell.sentinelbackend.entities.IncidentType;
import se.iths.erikthorell.sentinelbackend.entities.Priority;

@Getter
@Setter
public class CreateIncidentRequest {

    @NotBlank(message = "Title is required")
    private String title;

    @NotBlank(message = "Description is required")
    private String description;

    private IncidentType type;

    private Priority priority;
}
