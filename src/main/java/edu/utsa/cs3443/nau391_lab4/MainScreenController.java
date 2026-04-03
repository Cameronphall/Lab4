package edu.utsa.cs3443.nau391_lab4;

import edu.utsa.cs3443.nau391_lab4.model.AidShip;
import edu.utsa.cs3443.nau391_lab4.model.AidShipManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;

import java.io.IOException;

/**
 * Controller for the main-screen.fxml view.
 *
 * Handles all user interactions from the UI and communicates with the
 * AidShipManager to perform operations such as listing, finding,
 * and deleting ships.
 *
 * @author Cameron Hall
 */
public class MainScreenController {

    @FXML
    private ToggleGroup actionGroup;

    @FXML
    private RadioButton deleteRadioButton;

    @FXML
    private RadioButton findRadioButton;

    @FXML
    private TextArea outputArea;

    @FXML
    private TextField registrationInput;

    private AidShipManager manager;

    /**
     * Initializes the controller and creates the AidShipManager instance.
     * This method is automatically called after the FXML is loaded.
     */
    @FXML
    public void initialize() {
        manager = new AidShipManager();
    }

    /**
     * Handles the Go button action.
     *
     * Determines whether the user selected "Find" or "Delete" and
     * performs the corresponding operation using the entered
     * registration number.
     *
     * @param event the button click event
     */
    @FXML
    void handleGo(ActionEvent event) {
        String registrationNumber = registrationInput.getText().trim();

        if (registrationNumber.isEmpty()) {
            outputArea.setText("Please enter a registration number.");
            return;
        }

        try {
            manager.loadAidShips();

            if (findRadioButton.isSelected()) {
                AidShip ship = manager.findAidShip(registrationNumber);
                if (ship != null) {
                    outputArea.setText(
                            ship.displayShip()
                    );
                } else {
                    outputArea.setText("Ship not found.");
                }

            } else if (deleteRadioButton.isSelected()) {
                AidShip ship = manager.findAidShip(registrationNumber);

                if (ship != null) {
                    boolean deleted = manager.deleteAidShip(ship);

                    if (deleted) {
                        outputArea.setText("Ship deleted successfully.");
                    } else {
                        outputArea.setText("Unable to delete ship.");
                    }
                } else {
                    outputArea.setText("Ship not found.");
                }
            }

        } catch (IOException e) {
            outputArea.setText("Error loading or updating ship data.");
        }
    }

    /**
     * Handles the List Ships button action.
     *
     * Loads all ships from the data file and displays them
     * in the output area.
     *
     * @param event the button click event
     */
    @FXML
    void handleListShips(ActionEvent event) {
        try {
            manager.loadAidShips();
            outputArea.setText(manager.toString());
        } catch (IOException e) {
            outputArea.setText("Error loading ship data.");
        }
    }
}