package com.example.api.routes;

public final class Routes {
    private Routes() {}

    public static final String USERS = "/api/users";
    public static String userById(int id) { return USERS + "/" + id; }

    public static final String LOGIN = "/api/login";
    public static final String REGISTER = "/api/register";
}


