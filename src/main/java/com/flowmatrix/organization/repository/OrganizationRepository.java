package com.flowmatrix.organization.repository;

import com.flowmatrix.organization.entity.Organization;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface OrganizationRepository extends JpaRepository<Organization, Long> {

    Optional<Organization> findByCode(String code);

    boolean existsByName(String name);

    boolean existsByCode(String code);
}