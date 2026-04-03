package edu.utsa.cs3443.nau391_lab4.model;
/**
 * Represents a ship that carries and deploys emergency aid supplies.
 *
 * An AidShip extends the Ship class and implements the EmergencySupport
 * interface, allowing it to deliver aid and unload supplies when docked.
 *
 * @author Cameron Hall
 */
public class AidShip extends Ship implements EmergencySupport{
    private String aidType;
    private int suppliesOnBoard;
    private boolean hasHelipad;

    /**
     * Constructs an AidShip with the specified attributes.
     *
     * @param name the name of the ship
     * @param registrationNumber the ship's registration number
     * @param tonnage the tonnage of the ship
     * @param crewSize the number of crew members
     * @param currentPort the current port of the ship
     * @param currentSpeed the current speed of the ship
     * @param aidType the type of aid carried by the ship
     * @param suppliesOnBoard the number of aid supplies available
     * @param hasHelipad indicates if the ship has a helipad
     */
    public AidShip(String name, String registrationNumber, double tonnage, int crewSize, String currentPort, double currentSpeed, String aidType, int suppliesOnBoard, boolean hasHelipad) {
        super(name, registrationNumber, tonnage, crewSize, currentPort);
        setAidType(aidType);
        setSuppliesOnBoard(suppliesOnBoard);
        setCurrentSpeed(currentSpeed);
        setHasHelipad(hasHelipad);
    }

    /**
     * Deploys one unit of aid if supplies are available.
     * If no supplies remain, a message is displayed.
     */
    @Override
    public void deployAid() {
        if (getAidType() == null) {
            System.out.println(getName() + " cannot deploy aid because aid type is not set.");
            return;
        }
        if (getSuppliesOnBoard() > 0) {
            System.out.println(getName() + " deploying " + getAidType() + " aid. Supplies before: " + getSuppliesOnBoard());
            setSuppliesOnBoard(getSuppliesOnBoard() - 1);
            System.out.println("Supplies remaining: " + getSuppliesOnBoard());
        } else {
            System.out.println(getName() + " has no supplies left to deploy.");
        }
    }

    /**
     * Docks the ship at the specified port and unloads all remaining supplies.
     *
     * @param port the port where the ship will dock
     */
    @Override
    public void dock(String port){
        super.dock(port);
        unloadSupplies();
    }

    /**
     * Returns a string representation of the AidShip and its current state.
     *
     * @return formatted string containing AidShip details
     */
    @Override
    public String toString() {
        return String.format(
                "%-18s %-20s %-20.2f %-15d %-30s %-25s %-15d %-10s\n",
                getName(),
                getRegistrationNumber(),
                getTonnage(),
                getCrewSize(),
                getCurrentPort(),
                getAidType(),
                getSuppliesOnBoard(),
                isHasHelipad() ? "Yes" : "No"
        );
    }
    /**
     * Returns the ship as a string along with header information for output
     *
     */
    public String displayShip(){
        return String.format(
                "%-18s %-20s %-20s %-15s %-30s %-25s %-15s %-10s\n-------------------------------------------------------------------------------------------------------------------------------------------------------------\n%s",
                "Name",
                "Reg Num",
                "Tonnage",
                "Crew",
                "Port",
                "Aid Type",
                "Supplies",
                "Helipad",
                this
        );
    }

    /**
     * Unloads all remaining supplies at the current port.
     */
    private void unloadSupplies() {
        System.out.println(getName() + " unloading supplies at " + getCurrentPort() + ". Supplies unloaded: " + getSuppliesOnBoard());
        setSuppliesOnBoard(0);
    }

    /**
     * Gets the type of aid carried by this ship (e.g., medical, food, water).
     *
     * @return the aid type, or {@code null} if not set
     */
    public String getAidType() {
        return aidType;
    }

    /**
     * Sets the type of aid carried by this ship.
     *
     * @param aidType the type of aid carried by the ship
     * @throws IllegalArgumentException if {@code aidType} is {@code null} or blank
     */
    public void setAidType(String aidType) {
        if (aidType != null && !aidType.isBlank()) {
            this.aidType = aidType;
        } else {
            throw new IllegalArgumentException("Aid type cannot be empty.");
        }
    }

    /**
     * Gets the number of aid supply units currently on board.
     *
     * @return the number of supply units on board
     */
    public int getSuppliesOnBoard() {
        return suppliesOnBoard;
    }

    /**
     * Sets the number of aid supply units currently on board.
     *
     * @param suppliesOnBoard the number of supply units on board
     * @throws IllegalArgumentException if {@code suppliesOnBoard} is negative
     */
    public void setSuppliesOnBoard(int suppliesOnBoard) {
        if (suppliesOnBoard >= 0) {
            this.suppliesOnBoard = suppliesOnBoard;
        } else {
            throw new IllegalArgumentException("Invalid value for supplies on board. Must not be negative.");
        }
    }

    /**
     * Indicates whether this ship has a helipad.
     *
     * @return {@code true} if the ship has a helipad; {@code false} otherwise
     */
    public boolean isHasHelipad() {
        return hasHelipad;
    }

    /**
     * Sets whether this ship has a helipad.
     *
     * @param hasHelipad {@code true} if the ship has a helipad; {@code false} otherwise
     */
    public void setHasHelipad(boolean hasHelipad) {
        this.hasHelipad = hasHelipad;
    }

}
