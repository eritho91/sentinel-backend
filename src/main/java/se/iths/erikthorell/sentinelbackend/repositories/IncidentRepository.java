package se.iths.erikthorell.sentinelbackend.repositories;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import se.iths.erikthorell.sentinelbackend.entities.Incident;

import java.util.Optional;

@Repository
public interface IncidentRepository extends JpaRepository<Incident, Integer> {

    Optional<Incident> findbyIdAndOrganizationId(
            Integer incidentId, Integer organizationId);
}
