package org.kacper.inventorymanagementsystem;

import org.kacper.inventorymanagementsystem.Entities.UserProfile;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
public class CurrentUser {
    private UserProfile user;

    public CurrentUser() {
        this.user = null;
    }

    public UserProfile getUser() {
        return user;
    }

    public void setUser(UserProfile user) {
        this.user = user;
    }
}