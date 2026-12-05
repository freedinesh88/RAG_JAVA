package com.dinesh.workspace.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UpdateWorkspaceRequest(@NotBlank @Size(max = 120) String name, @Size(max = 500) String description) {

}
