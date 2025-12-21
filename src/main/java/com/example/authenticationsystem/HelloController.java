package com.example.authenticationsystem;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class HelloController {
    @FXML
    private Label welcomeText;

    @FXML
    private Button logoutButton;

    private String userNom;
    private String userPrenom;
    private String userEmail;

    public void setLoggedInUser(String nom, String prenom, String email) {
        this.userNom = nom;
        this.userPrenom = prenom;
        this.userEmail = email;
        welcomeText.setText("Bienvenue " + prenom + " " + nom + " !");
    }

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }

    @FXML
    protected void onLogoutButtonClick(ActionEvent event) {
        DBUtils.changeScene(event, "/com/example/authenticationsystem/sign-up.fxml", "HPS - Connexion");
    }
}