package com.sawa.dto;

import java.io.Serial;
import java.io.Serializable;

public record AttachmentDto(String attachmentId, String fileUrl, String fileType, long fileSize)
    implements Serializable {
  @Serial
  private static final long serialVersionUID = 1L;
}
