package se.iths.erikthorell.sentinelbackend.mapper;

import org.springframework.stereotype.Component;
import se.iths.erikthorell.sentinelbackend.dto.IncidentResponseDTO;
import se.iths.erikthorell.sentinelbackend.entities.Incident;

@Component
public class IncidentMapper {
    public IncidentResponseDTO mapToResponseDTO(Incident incident) {
        IncidentResponseDTO incidentResponseDTO = new IncidentResponseDTO();

        incidentResponseDTO.setId(incident.getId());
        incidentResponseDTO.setIncidentNumber(incident.getIncidentNumber());
        incidentResponseDTO.setTitle(incident.getTitle());
        incidentResponseDTO.setDescription(incident.getDescription());
        incidentResponseDTO.setType(incident.getType());
        incidentResponseDTO.setStatus(incident.getStatus());
        incidentResponseDTO.setPriority(incident.getPriority());

        return incidentResponseDTO;
    }
}