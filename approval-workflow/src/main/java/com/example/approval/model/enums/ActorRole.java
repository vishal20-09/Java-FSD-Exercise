package com.example.approval.model.enums;

/**
 * Role stored with an actor inside a request.
 * Includes SYSTEM for automatic actions such as SLA escalation.
 */
public enum ActorRole {
    ADMIN,
    REVIEWER,
    USER,
    SYSTEM;

    public static ActorRole from(Role role) {
        return ActorRole.valueOf(role.name());
    }
}