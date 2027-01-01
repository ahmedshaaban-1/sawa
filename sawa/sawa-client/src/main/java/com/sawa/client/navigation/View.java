package com.sawa.client.navigation;

public enum View {
    CONNECTING("connecting"),
    LOGIN("login"),
    REGISTER("register"),
    SERVER_ERROR("server-error"),
    MAIN("main");

    private final String value;

    View(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
