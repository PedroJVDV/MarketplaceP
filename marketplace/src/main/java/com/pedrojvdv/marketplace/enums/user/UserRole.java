package com.pedrojvdv.marketplace.enums.user;

import lombok.Getter;

@Getter
public enum UserRole {

    ADMIN("ADMIN"),
    USER("USER"),
    SELLER("SELLER");

    private final String role;

    UserRole(String role){
        this.role = role;
    }

}
