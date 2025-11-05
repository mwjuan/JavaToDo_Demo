package com.tododemo.enu;

public enum TaskStatus {
    NoStarted("NoStarted"),
    Finished("Finished"),
    Expired("Expired");
    private final String status;

    TaskStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return this.status;
    }
}
