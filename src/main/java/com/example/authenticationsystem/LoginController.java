package com.example.authenticationsystem;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;

public class LoginController implements Initializable {

    @FXML
    private TextField tf_username;

    @FXML
    private TextField tf_prenom;

    @FXML
    private TextField tf_email;

    @FXML
    private PasswordField tf_password;

    @FXML
    private Button button_save;

    @FXML
    private Button accueil_btn;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        button_save.setOnAction(event -> {
            String nom = tf_username.getText().trim();
            String prenom = tf_prenom.getText().trim();
            String email = tf_email.getText().trim();
            String password = tf_password.getText().trim();

            if (nom.isEmpty() || prenom.isEmpty() || email.isEmpty() || password.isEmpty()) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Erreur");
                alert.setContentText("Veuillez remplir tous les champs.");
                alert.showAndWait();
                return;
            }

            if (!email.contains("@")) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Erreur");
                alert.setContentText("Veuillez entrer un email valide.");
                alert.showAndWait();
                return;
            }

            if (password.length() < 6) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Erreur");
                alert.setContentText("Le mot de passe doit contenir au moins 6 caractères.");
                alert.showAndWait();
                return;
            }

            DBUtils.signUpUser(event, nom, prenom, email, password);
        });

        accueil_btn.setOnAction(event -> {
            DBUtils.changeScene(event, "/com/example/authenticationsystem/sign-up.fxml", "HPS - Connexion");
        });
    }
}