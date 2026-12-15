package se.iths.erikthorell.sentinelbackend.mapper;

import org.springframework.stereotype.Component;
import se.iths.erikthorell.sentinelbackend.dto.IncidentResponseDTO;
import se.iths.erikthorell.sentinelbackend.entities.Incident;
import se.iths.erikthorell.sentinelbackend.entities.User;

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

        // Set the organization name in the response DTO if the organization is not null
        if (incident.getOrganization() != null){
            incidentResponseDTO.setOrganizationName(
                incident.getOrganization().getName()
            );
        }

        // Set the reporter's full name in the response DTO
        incidentResponseDTO.setReportedBy(
                getFullName(incident.getReportedBy())
        );

        // Set the assigned handler's full name in the response DTO
        incidentResponseDTO.setAssignedHandler(
                getFullName(incident.getAssignedHandler())
        );

        return incidentResponseDTO;
    }

    private String getFullName(User user){
        if (user == null){
            return null;
        }
        return user.getFirstName() + " " + user.getLastName();
    }
}