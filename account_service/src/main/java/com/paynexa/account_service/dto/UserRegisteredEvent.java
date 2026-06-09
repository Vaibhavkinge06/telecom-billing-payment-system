package com.paynexa.account_service.dto;

public class UserRegisteredEvent {
    private String userId;
    private String email;
    private String mobileNumber;
    private String firstName;
    private String lastName;

    // Default constructor (required for serialization)
    public UserRegisteredEvent() {
    }

    // Constructor with all fields
    public UserRegisteredEvent(String userId, String email, String mobileNumber,
                               String firstName, String lastName) {
        this.userId = userId;
        this.email = email;
        this.mobileNumber = mobileNumber;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    // Getters (ALL are required)
    public String getUserId() {
        return userId;
    }

    public String getEmail() {
        return email;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    // Setters
    public void setUserId(String userId) {
        this.userId = userId;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
}