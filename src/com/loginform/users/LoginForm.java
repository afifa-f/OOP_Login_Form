package com.loginform.users;

import java.util.Scanner;

public class LoginForm {
    Scanner reader = new Scanner(System.in);

    private String enteredUsername;
    private String enteredPassword;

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
    }

    public String getEnteredUsername() {
        return enteredUsername;
    }

    public String getEnteredPassword() {
        return enteredPassword;
    }
}
