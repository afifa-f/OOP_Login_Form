package com.loginform.authentication;

import com.loginform.authentication.interfaces.Authenticator;
import com.loginform.users.UserDetails;

public class SimpleAuthenticator implements Authenticator {

    public boolean authenticate(String enteredName, String enteredPassword) {
        UserDetails actualDetails = new UserDetails("Crazy", "Person");

        return enteredName.equals(actualDetails.getUserName()) &&
                enteredPassword.equals(actualDetails.getPassword());
    }

}
