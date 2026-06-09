package com.paynexa.account_service.dto;

public class UserResponse {
    private String userId;
    private String firstName;
    private String lastName;
    private String email;
    private String mobileNumber;
    private String status;

    public UserResponse() {}

    public UserResponse(String userId, String firstName, String lastName,
                        String email, String mobileNumber, String status) {
        this.userId = userId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.mobileNumber = mobileNumber;
        this.status = status;
    }

    // Getters
    public String getUserId() { return userId; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getEmail() { return email; }
    public String getMobileNumber() { return mobileNumber; }
    public String getStatus() { return status; }

    // Setters
    public void setUserId(String userId) { this.userId = userId; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public void setEmail(String email) { this.email = email; }
    public void setMobileNumber(String mobileNumber) { this.mobileNumber = mobileNumber; }
    public void setStatus(String status) { this.status = status; }
}