package se.iths.erikthorell.sentinelbackend.controllers;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import se.iths.erikthorell.sentinelbackend.dto.CreateIncidentRequest;
import se.iths.erikthorell.sentinelbackend.dto.IncidentResponseDTO;
import se.iths.erikthorell.sentinelbackend.services.IncidentService;

@RestController
@RequestMapping("/api/incidents")
public class IncidentController {

    private final IncidentService incidentService;

    public IncidentController(IncidentService incidentService) {
        this.incidentService = incidentService;
    }

    // Retrieve incident by id
    @GetMapping("/{id}")
    public ResponseEntity<IncidentResponseDTO> getIncidentById(@PathVariable Long id) {
        IncidentResponseDTO response = incidentService.getIncidentById(id);

        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<IncidentResponseDTO> createIncident(
            @Valid @RequestBody CreateIncidentRequest request) {
        IncidentResponseDTO response = incidentService.createIncident(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }
}
