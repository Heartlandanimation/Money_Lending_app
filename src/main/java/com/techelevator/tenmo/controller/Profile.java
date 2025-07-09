package com.techelevator.tenmo.controller;

public class Profile {

    //This has a JsonIgnore otherwise
    private int userId;

    private String userName;

    private String passwordHash;

    private String role;


    public Profile(int userId, String userName, String passwordHash, String role) {
        this.userId = userId;
        this.userName = userName;
        this.passwordHash = passwordHash;
        this.role = role;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public String isRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
