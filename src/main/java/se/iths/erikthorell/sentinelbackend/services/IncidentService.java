package se.iths.erikthorell.sentinelbackend.services;


import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import se.iths.erikthorell.sentinelbackend.dto.CreateIncidentRequest;
import se.iths.erikthorell.sentinelbackend.dto.IncidentResponseDTO;
import se.iths.erikthorell.sentinelbackend.entities.*;
import se.iths.erikthorell.sentinelbackend.mapper.IncidentMapper;
import se.iths.erikthorell.sentinelbackend.repositories.AppUserRepository;
import se.iths.erikthorell.sentinelbackend.repositories.IncidentRepository;
import se.iths.erikthorell.sentinelbackend.repositories.OrganizationRepository;

import java.util.NoSuchElementException;
import java.util.UUID;
import java.time.LocalDateTime;

@Service
public class IncidentService {

    private final IncidentRepository incidentRepository;
    private final AppUserRepository appUserRepository;
    private final IncidentMapper incidentMapper;
    private final OrganizationRepository organizationRepository;

    public IncidentService(IncidentRepository incidentRepository,
                           AppUserRepository appUserRepository,
                           IncidentMapper incidentMapper,
                           OrganizationRepository organizationRepository) {
        this.incidentRepository = incidentRepository;
        this.appUserRepository = appUserRepository;
        this.incidentMapper = incidentMapper;
        this.organizationRepository = organizationRepository;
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

        if (currentUser.getRole() == Role.HANDLER) {

            incident = incidentRepository.findById(id)
                    .orElseThrow(() ->
                            new NoSuchElementException("Incident with id " + id + " not found."));

        } else {

            //User can only access incidents that belong to their organization
            if (currentUser.getOrganizationId() == null) {
                throw new IllegalStateException("User with email " + email + " does not belong to any organization.");
            }
            incident = incidentRepository.findByIdAndOrganization_Id(id, currentUser.getOrganizationId())
                    .orElseThrow(() ->
                            new NoSuchElementException(
                                    "Incident with id " + id + " not found for organization with id " + currentUser.getOrganizationId() + "."));
        }

        return incidentMapper.mapToResponseDTO(incident);
    }

    public IncidentResponseDTO createIncident(CreateIncidentRequest request) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();

        User currentUser = appUserRepository.findByEmail(email)
                .orElseThrow(() ->
                        new IllegalStateException("User with email " + email + " not found."));

        // Ensure the user belongs to an organization before creating an incident
        if (currentUser.getOrganizationId() == null) {
            throw new IllegalStateException("User with email " + email + " does not belong to any organization.");
        }

        Organization organization = organizationRepository
                .findById(currentUser.getOrganizationId())
                .orElseThrow(() ->
                        new NoSuchElementException("Organization with id " + currentUser.getOrganizationId() + " not found."));

    // Create new incident
    Incident incident = new Incident();

    incident.setIncidentNumber("INC-" + UUID.randomUUID());
    incident.setTitle(request.getTitle());
    incident.setDescription(request.getDescription());
    incident.setType(request.getType());
    incident.setPriority(request.getPriority());
    incident.setStatus(IncidentStatus.NEW);
    incident.setOrganization(organization);
    incident.setReportedBy(currentUser);
    incident.setCreatedAt(LocalDateTime.now());

    Incident savedIncident = incidentRepository.save(incident);

    return incidentMapper.mapToResponseDTO(savedIncident);
    }
}