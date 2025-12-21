package com.example.authenticationsystem;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;
import org.mindrot.jbcrypt.BCrypt;

import java.io.IOException;
import java.sql.*;

public class DBUtils {


    public static void changeScene(ActionEvent event, String fxmlFile, String title) {
        Parent root = null;
        try {
            FXMLLoader loader = new FXMLLoader(DBUtils.class.getResource(fxmlFile));
            root = loader.load();

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setTitle(title);
            stage.setScene(new Scene(root, 600, 400));
            stage.setResizable(false);
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
            showAlert("Erreur", "Impossible de charger la page: " + e.getMessage(), Alert.AlertType.ERROR);
        }
    }


    public static void changeToHelloView(ActionEvent event, String nom, String prenom, String email) {
        try {
            FXMLLoader loader = new FXMLLoader(DBUtils.class.getResource("/com/example/authenticationsystem/hello-view.fxml"));
            Parent root = loader.load();

            HelloController controller = loader.getController();
            controller.setLoggedInUser(nom, prenom, email);

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setTitle("HPS - Bienvenue");
            stage.setScene(new Scene(root, 600, 400));
            stage.setResizable(false);
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
            showAlert("Erreur", "Impossible de charger la page: " + e.getMessage(), Alert.AlertType.ERROR);
        }
    }


    public static void signUpUser(ActionEvent event, String nom, String prenom, String email, String password) {
        Connection conn = null;
        PreparedStatement psInsert = null;
        PreparedStatement psCheckUserExists = null;
        ResultSet rs = null;

        try {
            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/hps_db", "root", "azer");

            psCheckUserExists = conn.prepareStatement("SELECT * FROM admin WHERE email = ?");
            psCheckUserExists.setString(1, email);
            rs = psCheckUserExists.executeQuery();

            if (rs.isBeforeFirst()) {
                System.out.println("L'utilisateur existe déjà!");
                showAlert("Erreur", "Cet email est déjà utilisé.", Alert.AlertType.ERROR);
            } else {
                String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt());

                psInsert = conn.prepareStatement("INSERT INTO admin(nom, prenom, email, mdp) VALUES (?, ?, ?, ?)");
                psInsert.setString(1, nom);
                psInsert.setString(2, prenom);
                psInsert.setString(3, email);
                psInsert.setString(4, hashedPassword);
                psInsert.executeUpdate();

                System.out.println("✅ Admin créé avec succès!");
                showAlert("Succès", "Compte créé avec succès! Vous pouvez maintenant vous connecter.", Alert.AlertType.INFORMATION);

                changeScene(event, "/com/example/authenticationsystem/sign-up.fxml", "HPS - Connexion");
            }

        } catch (SQLException e) {
            e.printStackTrace();
            showAlert("Erreur", "Erreur base de données: " + e.getMessage(), Alert.AlertType.ERROR);
        } finally {
            closeResources(conn, rs, psCheckUserExists, psInsert);
        }
    }

    public static void LoginUser(ActionEvent event, String email, String password) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/hps_db", "root", "azer");
            ps = conn.prepareStatement("SELECT idadmin, nom, prenom, mdp FROM admin WHERE email = ?");
            ps.setString(1, email);
            rs = ps.executeQuery();

            if (!rs.isBeforeFirst()) {
                System.out.println("❌ Utilisateur non trouvé!");
                showAlert("Erreur", "Email ou mot de passe incorrect.", Alert.AlertType.ERROR);
            } else {
                while (rs.next()) {
                    String retrievedHashedPassword = rs.getString("mdp");
                    String retrievedPrenom = rs.getString("prenom");
                    String retrievedNom = rs.getString("nom");

                    if (BCrypt.checkpw(password, retrievedHashedPassword)) {
                        System.out.println("✅ Connexion réussie pour: " + retrievedPrenom + " " + retrievedNom);

                        changeToHelloView(event, retrievedNom, retrievedPrenom, email);
                    } else {
                        System.out.println("❌ Mot de passe incorrect!");
                        showAlert("Erreur", "Email ou mot de passe incorrect.", Alert.AlertType.ERROR);
                    }
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
            showAlert("Erreur", "Erreur de connexion: " + e.getMessage(), Alert.AlertType.ERROR);
        } finally {
            closeResources(conn, rs, ps);
        }
    }


    private static void showAlert(String title, String message, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }


    private static void closeResources(Connection conn, ResultSet rs, PreparedStatement... statements) {
        try {
            if (rs != null) rs.close();
            for (PreparedStatement ps : statements) {
                if (ps != null) ps.close();
            }
            if (conn != null) conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}