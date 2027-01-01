package com.sawa.client;

public enum View {
    CONNECTING("connecting"),
    LOGIN("login"),
    REGISTER("register"),
    SERVER_ERROR("server-error");

    private final String value;

    View(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
