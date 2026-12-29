package com.sawa.dto;

import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import java.util.List;

import com.sawa.model.MessageType;

public record MessageDto(String messageId, MessageType type, String body, Instant createdAt, Instant editedAt,
    Instant deletedAt, String conversationId, String senderId, String replyToId, List<AttachmentDto> attachments)
    implements Serializable {
  @Serial
  private static final long serialVersionUID = 1L;
}
