package se.iths.erikthorell.sentinelbackend.services;


import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import se.iths.erikthorell.sentinelbackend.dto.IncidentResponseDTO;
import se.iths.erikthorell.sentinelbackend.entities.Incident;
import se.iths.erikthorell.sentinelbackend.entities.Role;
import se.iths.erikthorell.sentinelbackend.entities.User;
import se.iths.erikthorell.sentinelbackend.mapper.IncidentMapper;
import se.iths.erikthorell.sentinelbackend.repositories.AppUserRepository;
import se.iths.erikthorell.sentinelbackend.repositories.IncidentRepository;

@Service
public class IncidentService {

    private final IncidentRepository incidentRepository;
    private final AppUserRepository appUserRepository;
    private final IncidentMapper incidentMapper;

    public IncidentService(IncidentRepository incidentRepository,
                           AppUserRepository appUserRepository,
                           IncidentMapper incidentMapper) {
        this.incidentRepository = incidentRepository;
        this.appUserRepository = appUserRepository;
        this.incidentMapper = incidentMapper;
    }

    public IncidentResponseDTO getIncidentById(Long id) {

        // Get the currently authenticated user's email from the security context
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();

        User currentUser = appUserRepository.findByEmail(email)
                .orElseThrow(() ->
                        new IllegalStateException("User with email " + email + " not found."));

        //Handler can access all incidents
        Incident incident;

        if(currentUser.getRole() == Role.HANDLER) {
            incident = incidentRepository.findById(id)
                    .orElseThrow(() ->
                            new IllegalStateException("Incident with id " + id + " not found."));
        } else {
            //User can only access incidents that belong to their organization
            if (currentUser.getOrganizationId() == null) {
                throw new IllegalStateException("User with email " + email + " does not belong to any organization.");
            }
            incident = incidentRepository.findbyIdAndOrganizationId(id, currentUser.getOrganizationId())
                    .orElseThrow(() ->
                            new IllegalStateException("Incident with id " + id + " not found for organization with id " + currentUser.getOrganizationId() + "."));
        }

        return incidentMapper.mapToResponseDTO(incident);
    }
}
