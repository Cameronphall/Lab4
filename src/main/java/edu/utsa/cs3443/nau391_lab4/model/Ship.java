package edu.utsa.cs3443.nau391_lab4.model;
/**
 * Abstract base class representing a generic ship.
 *
 * A Ship maintains common properties such as name, registration number,
 * tonnage, crew size, current speed, and current port.
 *
 * Implements the Navigable interface to allow movement between locations.
 *
 * @author Cameron Hall
 */

public abstract class Ship implements Navigable{
    private String name;
    private String registrationNumber;
    private double tonnage;
    private int crewSize;
    private double currentSpeed;
    private String currentPort;


    /**
     * Constructs a Ship with the specified attributes.
     *
     * @param name the name of the ship
     * @param registrationNumber the ship's registration number
     * @param tonnage the tonnage of the ship
     * @param crewSize the number of crew members
     * @param currentPort the port where the ship is currently located
     */
    public Ship(String name, String registrationNumber, double tonnage, int crewSize, String currentPort){
        setName(name);
        setRegistrationNumber(registrationNumber);
        setTonnage(tonnage);
        setCrewSize(crewSize);
        setCurrentSpeed(0);
        setCurrentPort(currentPort);
    }


    /**
     * Navigates the ship to a specified destination at a given speed.
     *
     * @param destination the destination location
     * @param speed the speed at which the ship will travel
     */
    @Override
    public void navigateTo(String destination, double speed) {
        setCurrentSpeed(speed);
        System.out.println(getName() + " navigating towards: " + destination + " at speed: " + getCurrentSpeed() + ".");
        setCurrentPort("At Sea");
    }

    /**
     * Docks the ship at the specified port and stops its movement.
     *
     * @param port the port where the ship will dock
     */
    public void dock(String port){
        setCurrentPort(port);
        setCurrentSpeed(0);
        System.out.println(getName() + " docked at " + getCurrentPort() + ".");
    }

    /**
     * Returns a string representation of the Ship and its current state.
     *
     * @return formatted string containing ship details
     */
    @Override
    public String toString(){
        return "Ship:{ name: " + getName() + ", registrationNumber: " + getRegistrationNumber() + ", tonnage: " + getTonnage()
                + ", crewSize: " + getCrewSize() + ", currentSpeed: " + getCurrentSpeed() + ", currentPort: " + getCurrentPort()
                + "}";
    }

    /**
     * Gets the ship's name.
     *
     * @return the ship's name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the ship's name.
     *
     * @param name the ship's name
     * @throws IllegalArgumentException if {@code name} is {@code null} or blank
     */
    public void setName(String name) {
        if (name != null && !name.isBlank()) {
            this.name = name;
        } else {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
    }

    /**
     * Gets the ship's registration number.
     *
     * @return the ship's registration number
     */
    public String getRegistrationNumber() {
        return registrationNumber;
    }

    /**
     * Sets the ship's registration number.
     *
     * @param registrationNumber the ship's registration number
     * @throws IllegalArgumentException if {@code registrationNumber} is {@code null} or blank
     */
    public void setRegistrationNumber(String registrationNumber) {
        if (registrationNumber != null && !registrationNumber.isBlank()) {
            this.registrationNumber = registrationNumber;
        } else {
            throw new IllegalArgumentException("Registration number cannot be empty.");
        }
    }

    /**
     * Gets the ship's tonnage.
     *
     * @return the ship's tonnage
     */
    public double getTonnage() {
        return tonnage;
    }

    /**
     * Sets the ship's tonnage.
     *
     * @param tonnage the ship's tonnage
     * @throws IllegalArgumentException if {@code tonnage} is negative
     */
    public void setTonnage(double tonnage) {
        if (tonnage >= 0) {
            this.tonnage = tonnage;
        } else {
            throw new IllegalArgumentException("Invalid tonnage. Must not be negative.");
        }
    }

    /**
     * Gets the number of crew members assigned to the ship.
     *
     * @return the crew size
     */
    public int getCrewSize() {
        return crewSize;
    }

    /**
     * Sets the number of crew members assigned to the ship.
     *
     * @param crewSize the number of crew members
     * @throws IllegalArgumentException if {@code crewSize} is negative
     */
    public void setCrewSize(int crewSize) {
        if (crewSize >= 0) {
            this.crewSize = crewSize;
        } else {
            throw new IllegalArgumentException("Invalid crew size. Must not be negative.");
        }
    }

    /**
     * Gets the ship's current speed.
     *
     * @return the current speed
     */
    public double getCurrentSpeed() {
        return currentSpeed;
    }

    /**
     * Sets the ship's current speed.
     *
     * @param currentSpeed the ship's current speed
     * @throws IllegalArgumentException if {@code currentSpeed} is negative
     */
    public void setCurrentSpeed(double currentSpeed) {
        if (currentSpeed >= 0) {
            this.currentSpeed = currentSpeed;
        } else {
            throw new IllegalArgumentException("Invalid current speed. Must not be negative.");
        }
    }

    /**
     * Gets the ship's current port (or current location label).
     *
     * @return the current port/location
     */
    public String getCurrentPort() {
        return currentPort;
    }

    /**
     * Sets the ship's current port (or current location label).
     * <p>
     * If {@code currentPort} is null or blank, the value defaults to {@code "At Sea"}.
     *
     * @param currentPort the port/location where the ship is currently located
     */
    public void setCurrentPort(String currentPort) {
        if (currentPort != null && !currentPort.isBlank()) {
            this.currentPort = currentPort;
        } else {
            this.currentPort = "At Sea";
        }
    }
}
