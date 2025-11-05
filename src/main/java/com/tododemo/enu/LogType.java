package com.tododemo.enu;

public enum LogType {
    Info("Info"),
    Warn("Warn"),
    Error("Error");

    private final String type;

    LogType(String type) {
        this.type = type;
    }

    public String getType() {
        return this.type;
    }
}
