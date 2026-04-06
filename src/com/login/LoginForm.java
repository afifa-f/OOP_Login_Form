package com.login;

import com.authentication.SimpleAuthenticator;

import java.util.Scanner;

public class LoginForm {
    Scanner reader = new Scanner(System.in);

    private String enteredUsername;
    private String enteredPassword;

public void userLogin(){
        String usernameInput;
        String passwordInput;

        do {
            IO.println("Enter username:");
            usernameInput = reader.nextLine();
            if (usernameInput.isBlank()){
                IO.println("invalid entry");
            }
        } while (usernameInput.isBlank());
        enteredUsername = usernameInput.trim();

        do {
            IO.println("Enter your password");
            passwordInput = reader.nextLine();
            if (passwordInput.isBlank()){
                IO.println("Password cannot be blank");
            }
        } while (passwordInput.isBlank());
        enteredPassword = passwordInput.trim();
    }

    public String getEnteredUsername() {
        return enteredUsername;
    }

    public String getEnteredPassword() {
        return enteredPassword;
    }

    public void loginLoop(){
        boolean loggedIn = false;
        int failedAttempts = 0;
        SimpleAuthenticator auth = new SimpleAuthenticator();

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
