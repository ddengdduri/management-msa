package com.ksy.management.domain.constant;

public enum Position {
    MANAGER("매니저"),
    SENIOR("시니어"),
    JUNIOR("주니어"),
    INTERN("인턴");

    private final String description;

    Position(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
} 