package com.bridgelabz.hellomessagingapp.dto;

/*
 * UserDTO.java
 *
 * Data Transfer Object for the Hello Messaging Application.
 * Used in UC4 to capture firstName and lastName from the HTTP POST
 * request body sent as JSON. Spring automatically deserializes
 * the JSON payload into this object via @RequestBody and Jackson.
 *
 * Author  : Kartikeya
 * Version : 1.0
 * Since   : 2026-03-22
 */

public class UserDTO {

    // First name of the user received in the POST request body
    private String firstName;

    // Last name of the user received in the POST request body
    private String lastName;

    // Default no-args constructor required by Jackson for JSON deserialization
    public UserDTO() {
    }

    // Parameterised constructor to create a UserDTO with both names at once
    public UserDTO(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    // Returns the first name of the user
    public String getFirstName() {
        return firstName;
    }

    // Sets the first name of the user
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    // Returns the last name of the user
    public String getLastName() {
        return lastName;
    }

    // Sets the last name of the user
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
}
