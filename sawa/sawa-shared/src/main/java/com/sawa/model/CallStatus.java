package com.sawa.model;

public enum CallStatus {
  RINGING("ringing"),
  ONGOING("ongoing"),
  ENDED("ended"),
  MISSED("missed");

  private final String value;

  CallStatus(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  public static CallStatus fromValue(String value) {
    for (CallStatus status : values()) {
      if (status.value.equals(value)) {
        return status;
      }
    }
    throw new IllegalArgumentException("Unknown call status: " + value);
  }
}