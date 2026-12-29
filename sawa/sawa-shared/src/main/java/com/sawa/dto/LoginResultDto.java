package com.sawa.dto;

import java.io.Serial;
import java.io.Serializable;

public record LoginResultDto(String sessionToken, UserDto user) implements Serializable {
  @Serial
  private final static long serialVersionUID = 1L;
}
