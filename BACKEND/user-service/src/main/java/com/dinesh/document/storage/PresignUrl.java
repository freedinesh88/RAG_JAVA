package com.dinesh.document.storage;

import java.time.Instant;

public record PresignUrl(String url, Instant expiredAt) {

}
