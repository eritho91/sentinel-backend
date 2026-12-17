package se.iths.erikthorell.sentinelbackend.controllers;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import se.iths.erikthorell.sentinelbackend.entities.User;
import se.iths.erikthorell.sentinelbackend.entities.Organization;
import se.iths.erikthorell.sentinelbackend.repositories.AppUserRepository;
import se.iths.erikthorell.sentinelbackend.repositories.OrganizationRepository;

import java.util.Map;

@RestController
public class LoginController {

    private final AppUserRepository appUserRepository;
    private final OrganizationRepository organizationRepository;

    public LoginController(
            AppUserRepository appUserRepository,
            OrganizationRepository organizationRepository) {

        this.appUserRepository = appUserRepository;
        this.organizationRepository = organizationRepository;
    }

    // Get information about the logged-in user
    @GetMapping("/me")
    public Map<String, Object> me(Authentication authentication) {

        User user = appUserRepository
                .findByEmail(authentication.getName())
                .orElseThrow();

        Organization organization = organizationRepository
                .findById(user.getOrganizationId())
                .orElseThrow();

        return Map.of(
                "id", user.getId(),
                "firstName", user.getFirstName(),
                "lastName", user.getLastName(),
                "email", user.getEmail(),
                "role", user.getRole(),
                "organization", Map.of(
                        "id", organization.getId(),
                        "name", organization.getName()
                )
        );
    }
}