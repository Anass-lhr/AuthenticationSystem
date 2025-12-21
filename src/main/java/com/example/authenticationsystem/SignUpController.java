package com.example.authenticationsystem;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert;

import java.net.URL;
import java.util.ResourceBundle;

public class SignUpController implements Initializable {

    @FXML
    private Button button_connect;

    @FXML
    private TextField textField_email;

    @FXML
    private PasswordField tf_password;

    @FXML
    private Button button_create;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        button_connect.setOnAction(event -> {
            String email = textField_email.getText().trim();
            String password = tf_password.getText().trim();

            if (email.isEmpty() || password.isEmpty()) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Erreur");
                alert.setContentText("Veuillez remplir tous les champs.");
                alert.showAndWait();
                return;
            }

            DBUtils.LoginUser(event, email, password);
        });

        button_create.setOnAction(event -> {
            DBUtils.changeScene(event, "/com/example/authenticationsystem/login.fxml", "HPS - Créer un compte");
        });
    }
}