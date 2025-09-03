package com.kemalkeskin.customer_service.service.dtoS.requests;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public class CustomerRequest {

    @NotBlank(message = "First name cannot be empty")
    private String firstName;

    @NotBlank(message = "Last name cannot be empty")
    private String lastName;

    @NotBlank(message = "National id cannot be empty")
    @Pattern(regexp = "\\d{11}", message = "National ID must be 11 digits")
    private String nationalId;

    @NotBlank(message = "Phone numbers cannot be empty")
    @Pattern(regexp = "\\d{10}", message = "Phone number must be 10 digits, please enter without starting 0")
    private String phoneNumbers;


    public CustomerRequest() {
    }

    public CustomerRequest(String firstName, String lastName, String nationalId, String phoneNumbers) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.nationalId = nationalId;
        this.phoneNumbers = phoneNumbers;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getNationalId() {
        return nationalId;
    }

    public void setNationalId(String nationalId) {
        this.nationalId = nationalId;
    }

    public String getPhoneNumbers() {
        return phoneNumbers;
    }

    public void setPhoneNumbers(String phoneNumbers) {
        this.phoneNumbers = "0"+phoneNumbers;
    }
}
