package org.example;

public class loginrequest {
    private String userEmail;
    private String userPassword;

    // Default constructor (needed for serialization/deserialization)
    public void UserLogin() {
    }

    // Parameterized constructor
    public void UserLogin(String userEmail, String userPassword) {
        this.userEmail = userEmail;
        this.userPassword = userPassword;
    }

    // Getters and Setters
    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public String getUserPassword() {
        return userPassword;
    }

    public void setUserPassword(String userPassword) {
        this.userPassword = userPassword;
    }
}
