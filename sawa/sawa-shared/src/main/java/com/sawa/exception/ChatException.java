package com.sawa.exception;

import java.io.Serial;

public class ChatException extends Exception {
  @Serial
  private static final long serialVersionUID = 1L;

  private final String code;

  public ChatException(String code, String message) {
    super(message);
    this.code = code;
  }

  public String getCode() {
    return code;
  }
}
