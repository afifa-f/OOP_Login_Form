package com.authentication;

import com.authentication.interfaces.Authenticator;
import com.users.NewUser;

public class SimpleAuthenticator implements Authenticator {

    public boolean authenticate(String enteredName, String enteredPassword) {
        // hardcoded user details for easy testing purposes. Will be refactored so that user credentials are saved elsewhere and retrieved to check against entered details.
        NewUser actualDetails = new NewUser("Crazy", "Person");

        return enteredName.equals(actualDetails.getUserName()) &&
                enteredPassword.equals(actualDetails.getPassword());
    }
}
