package com.sawa.dto;

import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;

import com.sawa.model.ConversationType;

public record ConversationDto(String conversationId, ConversationType type, String title, String avatarUrl,
    String createdBy,
    Instant createdAt) implements Serializable {
  @Serial
  private static final long serialVersionUID = 1L;
}
