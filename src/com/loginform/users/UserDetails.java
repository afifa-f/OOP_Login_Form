package com.loginform.users;

import java.util.Scanner;

public class UserDetails {
    Scanner reader = new Scanner(System.in);

    private String userName;
    private String password;

    public String getUserName() {
        return userName;
    }

    public String getPassword() {
        return password;
    }

    public UserDetails (String userName, String password){
        this.userName = userName;
        this.password = password;
    }

    UserDetails createUser (){
        String selectedUsername;
        String selectedPassword;

        do {
            IO.println("Please create a username. Username must be at least 5 characters. ");
            selectedUsername = reader.nextLine();
            if (selectedUsername.length() <5){
                IO.println("Invalid username. Username must be 5 or more characters long");
            }
        } while (selectedUsername.isBlank() || selectedUsername.length() <5);
        userName = selectedUsername;

        do {
            IO.println("Create your password. ");
            selectedPassword = reader.nextLine();
            if (selectedUsername.isBlank() || selectedPassword.length() <5){
                IO.println("Invalid username. Username must be 5 or more characters long");
            }
        } while(selectedPassword.isBlank() || selectedPassword.length() <5);
        password = selectedPassword;

        return new UserDetails(selectedUsername,selectedPassword);
    }
}
