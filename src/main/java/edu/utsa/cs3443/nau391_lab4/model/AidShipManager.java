package edu.utsa.cs3443.nau391_lab4.model;
import java.io.*;
import java.util.ArrayList;



/**
 * The AidShipManager class is responsible for managing a collection of AidShip objects.
 * It provides functionality to load aid ships from a CSV file, search for ships,
 * update and delete ships, and save changes back to the file.
 *
 * This class serves as the central coordinator between persistent file storage
 * and in-memory AidShip objects. It ensures that all modifications to the fleet
 * are reflected in the CSV data file.
 *
 * The CSV file must follow this format:
 * name,registration number,tonnage,crew size,port,aid type,aid capacity,has helipad
 *
 * @author Cameron Hall
 */
public class AidShipManager {
    /** List of AidShip objects currently managed in memory */
    private ArrayList<AidShip> aidShips;
    /** Path to the CSV file used for persistent storage */
    private String dataFile;

    /**
     * Default constructor. Initializes an empty list of aid ships and
     * sets the default data file path.
     */
    public AidShipManager() {

        this.aidShips = new ArrayList<>();
        this.dataFile = "data/aid_ships.csv";
    }

    /**
     * Adds an AidShip to the managed list.
     *
     * @param ship the AidShip object to add
     */
    public void addAidShip(AidShip ship){
        aidShips.add(ship);
    }

    /**
     * Loads aid ships from the CSV file into memory.
     * Existing in-memory data is cleared before loading.
     *
     * @throws IOException if the file cannot be read
     */
    public void loadAidShips() throws IOException{
        aidShips.clear();
        String line;

        try(BufferedReader reader = new BufferedReader(new FileReader(dataFile))){
            reader.readLine();

            while((line = reader.readLine()) != null){
                AidShip ship = convertLineToAidShip(line);
                addAidShip(ship);
            }
        }
    }

    /**
     * Searches for an AidShip by its registration number.
     *
     * @param registrationNumber the registration number to search for
     * @return the AidShip if found, or null if not found
     */
    public AidShip findAidShip(String registrationNumber){
        if (registrationNumber == null){
            return null;
        }
        for (AidShip ship : aidShips){
            if (registrationNumber.equals(ship.getRegistrationNumber())){
                return ship;
            }
        }
        return null;
    }

    /**
     * Checks whether an AidShip exists in the list.
     *
     * @param registrationNumber the registration number to search for
     * @return true if the AidShip exists, false otherwise
     */
    public boolean isAidShipExists(String registrationNumber){
        return findAidShip(registrationNumber) != null;
    }

    /**
     * Updates an existing AidShip in the list and saves changes to the file.
     * The ship is identified by its registration number.
     *
     * @param ship the AidShip containing updated information
     * @return true if the ship was successfully updated, false otherwise
     * @throws IOException if the file cannot be written
     */
    public boolean updateAidShip(AidShip ship) throws  IOException{
        if(ship == null){
            System.out.println("Updated ship cannot be null.");
            return false;
        }

        for(int i = 0; i < aidShips.size(); i++) {
            if(aidShips.get(i).getRegistrationNumber()
                    .equals(ship.getRegistrationNumber())){
                aidShips.remove(i);
                aidShips.add(ship);
                saveDataToFile();
                return true;
            }
        }
        System.out.println("AidShip not found");
        return false;
    }

    /**
     * Deletes an AidShip from the list and saves changes to the file.
     *
     * @param ship the AidShip to delete
     * @return true if the ship was successfully deleted, false otherwise
     * @throws IOException if the file cannot be written
     */
    public boolean deleteAidShip(AidShip ship) throws IOException{
        if (ship == null){
            System.out.println("Cannot delete a null AidShip.");
            return false;
        }

        if(!aidShips.remove(ship)){
            System.out.println("AidShip not found.");
            return false;
        }
        saveDataToFile();
        return true;
    }

    /**
     * Saves all AidShip objects currently in memory to the CSV file.
     * This overwrites the existing file contents.
     *
     * @throws IOException if the file cannot be written
     */
    private void saveDataToFile() throws IOException{
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(dataFile))){
            writer.write("name,registration number,tonnage,crew size,port,aid type,aid capacity,has helipad\n");
            for(AidShip ship : aidShips){
                String shipLine = convertAidShipToLine(ship);
                writer.write(shipLine);
            }
        }
    }

    /**
     * Converts a CSV line into an AidShip object.
     *
     * @param line the CSV line containing AidShip data
     * @return an AidShip object created from the CSV data
     */
    private AidShip convertLineToAidShip(String line) {
        String[] tokens = line.split(",");

        String name = tokens[0].trim();
        String registrationNumber = tokens[1].trim();
        double tonnage = Double.parseDouble(tokens[2].trim());
        int crewSize = Integer.parseInt(tokens[3].trim());
        String currentPort = tokens[4].trim();
        String aidType = tokens[5].trim();
        int suppliesOnBoard = Integer.parseInt(tokens[6].trim());
        boolean hasHelipad = Boolean.parseBoolean(tokens[7].trim());


        AidShip ship = new AidShip(
                name,
                registrationNumber,
                tonnage, crewSize,
                currentPort,
                0,
                aidType,
                suppliesOnBoard,
                hasHelipad
        );
        return ship;
    }

    /**
     * Converts an AidShip object into a CSV-formatted string.
     *
     * @param ship the AidShip to convert
     * @return a CSV-formatted string representing the AidShip
     */
    private String convertAidShipToLine(AidShip ship){
        String shipLine = String.format("%s,%s,%f,%d,%s,%s,%d,%b\n",
                ship.getName(),
                ship.getRegistrationNumber(),
                ship.getTonnage(),
                ship.getCrewSize(),
                ship.getCurrentPort(),
                ship.getAidType(),
                ship.getSuppliesOnBoard(),
                ship.isHasHelipad()
        );
        return shipLine;
    }

    /**
     * Returns a string representation of all AidShip objects in the manager.
     *
     * @return formatted string containing all AidShips
     */
    @Override
    public String toString() {
        ArrayList<AidShip> ships = getAidShipList();
        StringBuilder sb = new StringBuilder();

        sb.append("AidShipCoordinator List has ")
                .append(ships.size())
                .append(" responders\n\n");

        // Header
        sb.append(String.format(
                "%-18s %-20s %-20s %-15s %-30s %-25s %-15s %-10s\n",
                "Name",
                "Reg Num",
                "Tonnage",
                "Crew",
                "Port",
                "Aid Type",
                "Supplies",
                "Helipad"
        ));

        sb.append("-------------------------------------------------------------------------------------------------------------------------------------------------------------\n");
        // Rows
        for (AidShip ship : ships) {
            sb.append(ship.toString()).append("\n");
        }

        return sb.toString();
    }

    /**
     * Returns the list of AidShips.
     *
     * @return ArrayList of AidShip objects
     */
    public ArrayList<AidShip> getAidShipList() {
        return aidShips;
    }

    /**
     * Sets the list of AidShips.
     *
     * @param aidShips new list of AidShips
     */
    public void setAidShipList(ArrayList<AidShip> aidShips) {
        this.aidShips = aidShips;
    }

    /**
     * Returns the current data file path.
     *
     * @return data file path
     */
    public String getDataFile() { return dataFile; }

    /**
     * Sets the data file path.
     *
     * @param dataFile new data file path
     * @throws IllegalArgumentException if the file path is null or blank
     */
    public void setDataFile(String dataFile) {
        if (dataFile == null || dataFile.isBlank()) {
            throw new IllegalArgumentException("dataFile cannot be null/blank");
        }
        this.dataFile = dataFile;
    }
}
