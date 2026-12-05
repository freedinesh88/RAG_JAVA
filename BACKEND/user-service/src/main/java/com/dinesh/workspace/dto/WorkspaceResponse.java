package com.dinesh.workspace.dto;

import java.util.UUID;

import com.dinesh.workspace.Workspace;

import java.time.Instant;

public record WorkspaceResponse(UUID id, String name, String description, int docCount, int chatCount, long byteUsed,
		Instant createdAt, Instant updatedAt) {
	public static WorkspaceResponse from(Workspace ws) {
		return new WorkspaceResponse(ws.getId(), ws.getName(), ws.getDescription(), ws.getDocCount(), ws.getChatCount(),
				ws.getBytesUsed(), ws.getCreatedAt(), ws.getUpdatedAt());
	}

}
