package com.flowmatrix.organization.controller;

import com.flowmatrix.organization.dto.CreateOrganizationRequest;
import com.flowmatrix.organization.dto.OrganizationResponse;
import com.flowmatrix.organization.service.OrganizationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/organizations")
public class OrganizationController {

    private final OrganizationService service;

    public OrganizationController(OrganizationService service) {
        this.service = service;
    }

    // CREATE ORGANIZATION
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OrganizationResponse create(
            @Valid @RequestBody CreateOrganizationRequest request) {
        return service.create(request);
    }

    // GET ALL ORGANIZATIONS
    @GetMapping
    public List<OrganizationResponse> getAll() {
        return service.getAll();
    }

    // GET ORGANIZATION BY ID
    @GetMapping("/{id}")
    public OrganizationResponse getById(@PathVariable Long id) {
        return service.getById(id);
    }

    // UPDATE ORGANIZATION
    @PutMapping("/{id}")
    public OrganizationResponse update(
            @PathVariable Long id,
            @Valid @RequestBody CreateOrganizationRequest request) {
        return service.update(id, request);
    }

    // DELETE ORGANIZATION
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}