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

    // Körs före varje test och skapar nya objekt med testdata.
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

    // Kontrollerar att organisationen har rätt namn.
    @Test
    void shouldCreateOrganization() {
        assertEquals("Norrvik Fastigheter AB", organization.getName());
    }

    // Kontrollerar att användaren tillhör rätt organisation.
    @Test
    void shouldBelongToOrganization() {
        assertEquals(organization.getId(), user.getOrganizationId());
    }

    // Kontrollerar att incidenten har rätt ärendenummer,
    // organisation, rapportör och status.
    // Kontrollerar även att incidenten kan sakna handläggare.
    @Test
    void shouldCreateIncident() {
        assertEquals("INC-001", incident.getIncidentNumber());
        assertEquals(organization, incident.getOrganization());
        assertEquals(user, incident.getReportedBy());
        assertEquals(IncidentStatus.NEW, incident.getStatus());
        assertNull(incident.getAssignedHandler());
    }

    // Tilldelar incidenten en handläggare, sätter hög prioritet
    // och ändrar status till pågående.
    // Kontrollerar att ändringarna har genomförts.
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

    // Stänger incidenten, beskriver hur den löstes
    // och anger tidpunkten då den stängdes.
    // Kontrollerar status och att lösning och sluttid finns.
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