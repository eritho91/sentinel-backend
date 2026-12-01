package se.iths.erikthorell.sentinelbackend;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import se.iths.erikthorell.sentinelbackend.entities.*;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

public class IncidentTest {
    private Incident incident;
    private Organization organization;
    private User user;

    @BeforeEach
    void setUp() {
        incident = new Incident();
        organization = new Organization();
        user = new User();

        incident.setIncidentNumber("INC-001");
        incident.setOrganization(organization);
        incident.setReportedBy(user);
        incident.setStatus(IncidentStatus.NEW);

        organization.setId(1L);
        organization.setName("Norrvik Fastigheter AB");
        organization.setType(OrganizationType.CUSTOMER);

        user.setFirstName("Sara");
        user.setLastName("Lind");
        user.setOrganizationId(organization.getId());
        user.setRole(Role.CUSTOMER);
    }

    @Test
    void shouldCreateOrganization() {
        assertEquals("Norrvik Fastigheter AB", organization.getName());
    }

    @Test
    void shouldBelongToOrganization() {
        assertEquals(organization.getId(), user.getOrganizationId());
    }

    @Test
    void shouldCreateIncident() {
        assertEquals("INC-001", incident.getIncidentNumber());
        assertEquals(organization, incident.getOrganization());
        assertEquals(user, incident.getReportedBy());
        assertEquals(IncidentStatus.NEW, incident.getStatus());
        assertNull(incident.getAssignedHandler());
    }

    @Test
    void shouldAssignHandler() {
        User handler = new User();
        handler.setFirstName("Amir");
        handler.setRole(Role.HANDLER);

        incident.setAssignedHandler(handler);
        incident.setPriority(Priority.HIGH);
        incident.setStatus(IncidentStatus.IN_PROGRESS);

        assertEquals(handler, incident.getAssignedHandler());
        assertEquals(Priority.HIGH, incident.getPriority());
        assertEquals(IncidentStatus.IN_PROGRESS, incident.getStatus());
    }

    @Test
    void shouldCloseIncident() {
        incident.setStatus(IncidentStatus.IN_PROGRESS);

        incident.setStatus(IncidentStatus.CLOSED);
        incident.setResolution(
                "Kontot spärrades, aktiva sessioner avslutades " +
                        "och tre mottagare informerades."
        );
        incident.setClosedAt(LocalDateTime.now());

        assertEquals(IncidentStatus.CLOSED, incident.getStatus());
        assertNotNull(incident.getResolution());
        assertNotNull(incident.getClosedAt());
    }
}
