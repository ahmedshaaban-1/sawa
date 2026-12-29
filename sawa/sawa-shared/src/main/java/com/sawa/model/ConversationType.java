package com.sawa.model;

public enum ConversationType {
  DIRECT("direct"),
  GROUP("group");

  private final String value;

  ConversationType(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  public static ConversationType fromValue(String value) {
    for (ConversationType type : values()) {
      if (type.value.equals(value)) {
        return type;
      }
    }
    throw new IllegalArgumentException("Unknown conversation type: " + value);
  }
}