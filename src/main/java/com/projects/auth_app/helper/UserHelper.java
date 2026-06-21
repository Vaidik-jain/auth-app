package com.projects.auth_app.helper;

import java.util.UUID;

public class UserHelper {
    public static UUID parseUUID(String userId){
        return UUID.fromString(userId);
    }
}
