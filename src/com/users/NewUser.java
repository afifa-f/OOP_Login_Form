package com.users;

import java.util.Scanner;

public class NewUser {
    private final Scanner reader = new Scanner(System.in);

    private String userName;
    private String password;

    public NewUser(String userName, String password){
        this.userName = userName;
        this.password = password;
    }

    public void createUser (){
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
            if (selectedPassword.isBlank() || selectedPassword.length() <5){
                IO.println("Invalid password. Password must be 5 or more characters long");
            }
        } while(selectedPassword.isBlank() || selectedPassword.length() <5);
        password = selectedPassword;

//        return new NewUser(selectedUsername, selectedPassword);
        // commented out for now, may use code when refactoring for user repository
    }

    public String getUserName() {
        return userName;
    }
    public String getPassword() {
        return password;
    }

}
