package se.iths.erikthorell.sentinelbackend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import se.iths.erikthorell.sentinelbackend.entities.Organization;

@Repository
public interface OrganizationRepository extends JpaRepository<Organization, Long> {
}
