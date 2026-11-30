package iut.ordonnancement.controller;

import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.TextField;

public class ConfigurationViewController {

    @FXML
    private TextField processusField;

    @FXML
    private TextField ressourcesField;

    @FXML
    private TextField energieField;

    @FXML
    private TextField sortieField;

    @FXML
    private TextField metriquesField;

    @FXML
    private TextField configField;

    @FXML
    private CheckBox fifoCheck;

    @FXML
    private CheckBox rrCheck;

    @FXML
    private Spinner<Integer> quantumSpinner;

    @FXML
    private Label statusLabel;

    private Process processusPython;


}