package com.flowmatrix.organization.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateOrganizationRequest {

    @NotBlank(message = "Organization name is required")
    @Size(max = 150)
    private String name;

    @NotBlank(message = "Organization code is required")
    @Size(max = 50)
    private String code;

    @Size(max = 500)
    private String description;
}