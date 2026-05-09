package com.lk.tms.auth;

public final class SecurityUtils {

    private static final String DEFAULT_USERNAME = "system";

    private SecurityUtils() {
    }

    public static String username() {
        return DEFAULT_USERNAME;
    }
}
