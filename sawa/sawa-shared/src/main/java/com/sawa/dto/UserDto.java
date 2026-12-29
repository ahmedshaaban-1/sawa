package com.sawa.dto;

import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;

public record UserDto(String userId, String username, String displayName, String avatarUrl, Instant lastSeenAt)
    implements Serializable {
  @Serial
  private static final long serialVersionUID = 1L;
}
