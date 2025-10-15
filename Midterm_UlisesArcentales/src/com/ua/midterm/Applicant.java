package com.ua.midterm;

//Abstract base class for all types of applicants
public abstract class Applicant {
    private String firstName;
    private String lastName;
    private String socialInsuranceNumber;

    
    public Applicant(String firstName, String lastName, String socialInsuranceNumber) {
        if (firstName.isEmpty() || lastName.isEmpty() || socialInsuranceNumber.isEmpty()) {
            throw new IllegalArgumentException("Fields cannot be empty");
        }
        this.firstName = firstName;
        this.lastName = lastName;
        this.socialInsuranceNumber = socialInsuranceNumber;
    }

    
    public abstract double earnings();

    
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) {
        if (firstName.isEmpty()) throw new IllegalArgumentException("First name cannot be empty");
        this.firstName = firstName;
    }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) {
        if (lastName.isEmpty()) throw new IllegalArgumentException("Last name cannot be empty");
        this.lastName = lastName;
    }

    public String getSocialInsuranceNumber() { return socialInsuranceNumber; }
    public void setSocialInsuranceNumber(String socialInsuranceNumber) {
        if (socialInsuranceNumber.isEmpty()) throw new IllegalArgumentException("SIN cannot be empty");
        this.socialInsuranceNumber = socialInsuranceNumber;
    }

    @Override
    public String toString() {
        return firstName + " " + lastName + " (SIN: " + socialInsuranceNumber + ")";
    }
}
