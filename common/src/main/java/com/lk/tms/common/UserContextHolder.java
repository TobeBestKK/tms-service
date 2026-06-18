package com.lk.tms.common;

public class UserContextHolder {
    private static final ThreadLocal<UserContext> USER_CONTEXTS = new ThreadLocal<>();

    public static void set(UserContext userContext) {
        USER_CONTEXTS.set(userContext);
    }

    public static UserContext get() {
        UserContext context = USER_CONTEXTS.get();
        if (context == null) {
            return UserContext.empty();
        }
        return context;
    }

    public static void remove() {
        USER_CONTEXTS.remove();
    }
}
