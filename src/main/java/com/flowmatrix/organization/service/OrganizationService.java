package com.flowmatrix.organization.service;

import com.flowmatrix.organization.dto.CreateOrganizationRequest;
import com.flowmatrix.organization.dto.OrganizationResponse;
import com.flowmatrix.organization.entity.Organization;
import com.flowmatrix.organization.repository.OrganizationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class OrganizationService {

    private final OrganizationRepository repository;

    public OrganizationService(OrganizationRepository repository) {
        this.repository = repository;
    }

    // CREATE ORGANIZATION
    public OrganizationResponse create(CreateOrganizationRequest request) {

        if (repository.existsByName(request.getName())) {
            throw new RuntimeException("Organization name already exists");
        }

        if (repository.existsByCode(request.getCode())) {
            throw new RuntimeException("Organization code already exists");
        }

        Organization organization = Organization.builder()
                .name(request.getName().trim())
                .code(request.getCode().trim().toUpperCase())
                .description(request.getDescription())
                .active(true)
                .build();

        return mapToResponse(repository.save(organization));
    }

    // GET ALL ORGANIZATIONS
    @Transactional(readOnly = true)
    public List<OrganizationResponse> getAll() {
        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // GET ORGANIZATION BY ID
    @Transactional(readOnly = true)
    public OrganizationResponse getById(Long id) {

        Organization organization = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Organization not found"));

        return mapToResponse(organization);
    }

    // UPDATE ORGANIZATION
    public OrganizationResponse update(Long id, CreateOrganizationRequest request) {

        Organization organization = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Organization not found"));

        if (repository.existsByName(request.getName())
                && !organization.getName().equalsIgnoreCase(request.getName().trim())) {
            throw new RuntimeException("Organization name already exists");
        }

        repository.findByCode(request.getCode().trim().toUpperCase())
                .filter(existing -> !existing.getId().equals(id))
                .ifPresent(existing -> {
                    throw new RuntimeException("Organization code already exists");
                });

        organization.setName(request.getName().trim());
        organization.setCode(request.getCode().trim().toUpperCase());
        organization.setDescription(request.getDescription());

        return mapToResponse(repository.save(organization));
    }

    // DELETE ORGANIZATION
    public void delete(Long id) {

        Organization organization = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Organization not found"));

        repository.delete(organization);
    }

    // CONVERT ENTITY TO RESPONSE
    private OrganizationResponse mapToResponse(Organization organization) {

        return OrganizationResponse.builder()
                .id(organization.getId())
                .name(organization.getName())
                .code(organization.getCode())
                .description(organization.getDescription())
                .active(organization.getActive())
                .createdAt(organization.getCreatedAt())
                .updatedAt(organization.getUpdatedAt())
                .build();
    }
}