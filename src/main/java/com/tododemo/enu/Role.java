package com.tododemo.enu;

public enum Role {
    Admin("Admin"),
    Normal("Normal");

    private final String role;

    Role(String role) {
        this.role = role;
    }

    public String getRole() {
        return this.role;
    }
}
