package se.iths.erikthorell.sentinelbackend.repositories;

import org.hibernate.internal.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import se.iths.erikthorell.sentinelbackend.entities.User;

@Repository
public interface AppUserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);
}
