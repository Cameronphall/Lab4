package edu.utsa.cs3443.nau391_lab4.model;

/**
 * Abstract base class representing a person.
 *
 * Stores common personal information such as name, email,
 * and phone number. Subclasses should extend this to add
 * role-specific attributes.
 *
 * @author Cameron Hall
 */
public abstract class Person {

    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;

    /**
     * Constructs a Person with the specified attributes.
     *
     * @param firstName the person's first name
     * @param lastName the person's last name
     * @param email the person's email address
     * @param phoneNumber the person's phone number
     */
    public Person(String firstName, String lastName, String email, String phoneNumber) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    /**
     * Gets the person's first name.
     *
     * @return the first name
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * Gets the person's last name.
     *
     * @return the last name
     */
    public String getLastName() {
        return lastName;
    }

    /**
     * Gets the person's email address.
     *
     * @return the email address
     */
    public String getEmail() {
        return email;
    }

    /**
     * Gets the person's phone number.
     *
     * @return the phone number
     */
    public String getPhoneNumber() {
        return phoneNumber;
    }

    /**
     * Sets the person's first name.
     *
     * @param firstName the first name to set
     */
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    /**
     * Sets the person's last name.
     *
     * @param lastName the last name to set
     */
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    /**
     * Sets the person's email address.
     *
     * @param email the email address to set
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Sets the person's phone number.
     *
     * @param phoneNumber the phone number to set
     */
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    /**
     * Returns the person's full name.
     *
     * @return first name and last name separated by a space
     */
    public String getFullName() {
        return this.getFirstName() + " " + this.getLastName();
    }

    /**
     * Returns a string representation of the Person.
     *
     * @return formatted string containing person details
     */
    @Override
    public String toString() {
        return "First Name= " + firstName + ", Last Name= " + lastName + ", Email= " + email + ", Phone Number= " + phoneNumber;
    }
}