package se.iths.erikthorell.sentinelbackend.mapper;

import org.springframework.stereotype.Component;
import se.iths.erikthorell.sentinelbackend.dto.IncidentResponseDTO;
import se.iths.erikthorell.sentinelbackend.entities.Incident;
import se.iths.erikthorell.sentinelbackend.entities.User;

@Component
public class IncidentMapper {

    public IncidentResponseDTO toDTO(Incident incident) {
        IncidentResponseDTO incidentResponseDTO = new IncidentResponseDTO();

        return incidentResponseDTO;
    }
}