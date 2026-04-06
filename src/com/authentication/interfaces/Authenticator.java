package com.authentication.interfaces;

public interface Authenticator {
    boolean authenticate (String username, String password);
}
