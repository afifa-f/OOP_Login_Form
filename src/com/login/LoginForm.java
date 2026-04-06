package com.login;

import com.authentication.SimpleAuthenticator;
import com.authentication.interfaces.Authenticator;
import java.util.Scanner;

public class LoginForm {
    private final Scanner loginReader = new Scanner(System.in);

    private String enteredUsername;
    private String enteredPassword;

public void userLogin(){
        String usernameInput;
        String passwordInput;

        do {
            IO.println("Enter username:");
            usernameInput = loginReader.nextLine();
            if (usernameInput.isBlank()){
                IO.println("invalid entry");
            }
        } while (usernameInput.isBlank());
        enteredUsername = usernameInput.trim();

        do {
            IO.println("Enter your password");
            passwordInput = loginReader.nextLine();
            if (passwordInput.isBlank()){
                IO.println("Password cannot be blank");
            }
        } while (passwordInput.isBlank());
        enteredPassword = passwordInput.trim();

        //if statements within loops ensures prompt for input and prevents incrementing failed attempts.
    }

    //getters are private as they will only be used by method within this class
    private String getEnteredUsername() {
        return enteredUsername;
    }

    private String getEnteredPassword() {
        return enteredPassword;
    }

    public void loginLoop(){
        boolean loggedIn = false;
        int failedAttempts = 0;
        Authenticator auth = new SimpleAuthenticator();

        while (!loggedIn && failedAttempts < 3) {
            userLogin();
            boolean correctDetails = auth.authenticate(getEnteredUsername(), getEnteredPassword());

            if (correctDetails) {
                loggedIn = true;
                IO.println(getEnteredUsername() + " has logged in");
            } else {
                failedAttempts++;
                if (failedAttempts < 3) {
                    int attempts = 3 - failedAttempts;
                    IO.println("Incorrect username or password! " + attempts + " attempts remaining");
                }
                else {
                    IO.println("You are locked out!");
                }
            }
        }
    }
}
