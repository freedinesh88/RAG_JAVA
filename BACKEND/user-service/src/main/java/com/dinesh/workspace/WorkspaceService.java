package com.dinesh.workspace;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.dinesh.workspace.dto.CreateWorkspaceRequest;
import com.dinesh.workspace.dto.UpdateWorkspaceRequest;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class WorkspaceService {

	private final WorkspaceRepository workspaceRepository;

	public Workspace create(UUID ownerId, CreateWorkspaceRequest request) throws Exception {
		if (workspaceRepository.existsByOwnerAndName(ownerId, request.name())) {
			throw new Exception("Workspace already exist with name " + request.name());
		}
		Workspace workspace = Workspace.create(ownerId, request.name(), request.description());
		return workspaceRepository.save(workspace);
	}

	public List<Workspace> listForOwner(UUID ownerId) {
		return workspaceRepository.findAllByOwnerIdAndDeletedAtIsNullOrderByCreatedAtDesc(ownerId);
	}

	public Workspace get(UUID workspaceId, UUID ownerId) throws Exception {
		return workspaceRepository.findByIdAndOwnerIdAndDeletedAtIsNull(workspaceId, ownerId)
				.orElseThrow(() -> new Exception("Not Found!!"));
	}

	public Workspace update(UUID workspaceId, UUID ownerId, UpdateWorkspaceRequest request) throws Exception {
		Workspace ws = get(workspaceId, ownerId);
		if (request.name() != null && !request.name().equals(ws.getName())) {
			if (workspaceRepository.existsByOwnerAndName(ownerId, request.name())) {
				throw new Exception("Workspace already exist with name " + request.name());
			}
			ws.setName(request.name());
		}
		if (request.description() != null) {
			ws.setDescription(request.description());
		}
		return workspaceRepository.save(ws);
	}

	public void delete(UUID workspaceId, UUID ownerId) throws Exception {
		Workspace ws = get(workspaceId, ownerId);
		ws.softDelete();
		workspaceRepository.save(ws);
	}

	public void adjustCounters(UUID workspaceId, int docDelta, long bytesDelta) throws Exception {
		Workspace ws = workspaceRepository.findById(workspaceId)
				.orElseThrow(() -> new Exception("Workspace not exists"));
		ws.setDocCount(Math.max(0, ws.getDocCount() + docDelta));
		ws.setBytesUsed(Math.max(0, ws.getBytesUsed() + docDelta));
		workspaceRepository.save(ws);
	}

}
