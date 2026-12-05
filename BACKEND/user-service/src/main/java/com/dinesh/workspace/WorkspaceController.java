package com.dinesh.workspace;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.dinesh.common.ApiResponse;
import com.dinesh.security.CurrentUser;
import com.dinesh.workspace.dto.CreateWorkspaceRequest;
import com.dinesh.workspace.dto.UpdateWorkspaceRequest;
import com.dinesh.workspace.dto.WorkspaceResponse;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/workspaces")
@RequiredArgsConstructor
public class WorkspaceController {

	private final WorkspaceService workspaceService;

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	private ApiResponse<WorkspaceResponse> create(@CurrentUser UUID userId,
			@Valid @RequestBody CreateWorkspaceRequest request) throws Exception {
		Workspace workspace = workspaceService.create(userId, request);
		return ApiResponse.ok(WorkspaceResponse.from(workspace));
	}

	@GetMapping
	@ResponseStatus(HttpStatus.OK)
	private ApiResponse<List<WorkspaceResponse>> list(@CurrentUser UUID userId) {
		List<Workspace> workspace = workspaceService.listForOwner(userId);
		List<WorkspaceResponse> responses = workspace.stream().map(WorkspaceResponse::from).toList();
		return ApiResponse.ok(responses);
	}

	@GetMapping("/{wsId}")
	public ApiResponse<WorkspaceResponse> get(@CurrentUser UUID userId, @PathVariable UUID wsId) throws Exception {
		Workspace workspace = workspaceService.get(wsId, userId);
		return ApiResponse.ok(WorkspaceResponse.from(workspace));
	}

	@PatchMapping("/{wsId}")
	@ResponseStatus(HttpStatus.CREATED)
	private ApiResponse<WorkspaceResponse> update(@CurrentUser UUID userId,
			@Valid @RequestBody UpdateWorkspaceRequest request, @PathVariable UUID wsId) throws Exception {
		Workspace workspace = workspaceService.update(wsId, userId, request);
		return ApiResponse.ok(WorkspaceResponse.from(workspace));
	}

	@DeleteMapping("/{wsId}")
	public ApiResponse<Void> delete(@CurrentUser UUID userId, @PathVariable UUID wsId) throws Exception {
		workspaceService.delete(wsId, userId);
		return ApiResponse.ok(null);
	}
}
