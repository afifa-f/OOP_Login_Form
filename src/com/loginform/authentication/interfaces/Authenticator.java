package com.loginform.authentication.interfaces;

public interface Authenticator {
    boolean authenticate (String username, String password);
}
