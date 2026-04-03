package edu.utsa.cs3443.nau391_lab4.model;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/**
 * Represents a user of the GERO Aid Ship Management application.
 *
 * Extends Person with login credentials. Provides authentication
 * by loading user data from a CSV file and matching credentials.
 *
 * @author Cameron Hall
 */
public class User extends Person {

    private String username;
    private String password;

    /**
     * Constructs a User with the specified attributes.
     *
     * @param firstName the user's first name
     * @param lastName the user's last name
     * @param email the user's email address
     * @param phoneNumber the user's phone number
     * @param username the user's login username
     * @param password the user's login password
     */
    public User(String firstName, String lastName, String email, String phoneNumber, String username, String password) {
        super(firstName, lastName, email, phoneNumber);
        this.username = username;
        this.password = password;
    }

    /**
     * Authenticates a user by searching the users.csv file for matching credentials.
     *
     * @param username the username to search for
     * @param password the password to verify
     * @return the matching User object if found, or null if credentials are invalid
     */
    public static User authenticate(String username, String password) {
        String dataFile = "data/users.csv";

        try (BufferedReader reader = new BufferedReader(new FileReader(dataFile))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] tokens = line.split(",");

                if (tokens.length < 6) {
                    continue;
                }

                String firstName = tokens[0].trim();
                String lastName = tokens[1].trim();
                String email = tokens[2].trim();
                String phone = tokens[3].trim();
                String fileUsername = tokens[4].trim();
                String filePassword = tokens[5].trim();

                if (fileUsername.equals(username) && filePassword.equals(password)) {
                    return new User(firstName, lastName, email, phone, fileUsername, filePassword);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading user data: " + e.getMessage());
        }

        return null;
    }

    /**
     * Gets the user's username.
     *
     * @return the username
     */
    public String getUsername() {
        return username;
    }

    /**
     * Sets the user's username.
     *
     * @param username the username to set
     */
    public void setUsername(String username) {
        this.username = username;
    }

    /**
     * Gets the user's password.
     *
     * @return the password
     */
    public String getPassword() {
        return password;
    }

    /**
     * Sets the user's password.
     *
     * @param password the password to set
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * Returns a string representation of the User.
     *
     * @return formatted string containing user details
     */
    @Override
    public String toString() {
        return "User{" +
                "username='" + username + '\'' +
                ", " + super.toString() +
                '}';
    }
}