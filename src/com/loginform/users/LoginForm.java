package com.loginform.users;

import com.loginform.authentication.interfaces.Authenticator;

import java.util.Scanner;

public class LoginForm implements Authenticator {
    Scanner reader = new Scanner(System.in);

    private String enteredUsername;
    private String enteredPassword;

    public LoginForm(String enteredUsername, String enteredPassword){
        this.enteredUsername = enteredUsername;
        this.enteredPassword = enteredPassword;
    }

public void userLogin(){
        boolean detailsEntered = false;
        String usernameInput;
        String passwordInput;

        while (!detailsEntered){
            do {
                IO.println("Enter username:");
                usernameInput = reader.nextLine();
                if (usernameInput.isBlank()){
                    IO.println("invalid entry");
                }
            } while (usernameInput.isBlank());
            enteredUsername = usernameInput;

            do {
                IO.println("Enter your password");
                passwordInput = reader.nextLine();
                if (passwordInput.isBlank()){
                    IO.println("Password cannot be blank");
                }
            } while (passwordInput.isBlank());
            enteredPassword = passwordInput;

            detailsEntered = true;
        }

//        return new LoginForm(enteredUsername, enteredPassword);
    }

    public String getEnteredUsername() {
        return enteredUsername;
    }

    public String getEnteredPassword() {
        return enteredPassword;
    }

//    public LoginForm retrieveLogin(){
//        userLogin();
//        String nameToCheck = getEnteredUsername();
//        String passwordToCheck = getEnteredPassword();
//
//        LoginForm enteredDetails;
//        enteredDetails = new LoginForm(nameToCheck, passwordToCheck);
//        return enteredDetails;
//    }

    public boolean authenticate() {
        // hardcoded for testing purposes only, will be removed and refactored later.
        String userName = "CrazyCray";
        String password = "HelloWorld!";

        String nameToCheck = getEnteredUsername();
        String passwordToCheck = getEnteredPassword();

        return nameToCheck.equals(userName) && passwordToCheck.equals(password);
    }

}
