package controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import database.DBConnection;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import lib.Navigator;
import util.Session;

public class LoginController {

    @FXML
    private TextField txtUsername;

    @FXML
    private PasswordField txtPassword;

    @FXML
    private MenuButton menuRole;

    @FXML
    private MenuItem admin, siswa;

    @FXML
    public void initialize() {
        admin.setOnAction(e -> menuRole.setText("Admin"));
        siswa.setOnAction(e -> menuRole.setText("Siswa"));
    }

    public void handleLogin() {
        String username = txtUsername.getText();
        String password = txtPassword.getText();
        String roleSelected = menuRole.getText().toLowerCase();

        if (username.isEmpty() || password.isEmpty()) {
            showAlert("Login Gagal", "Username dan password wajib diisi");
            return;
        }

        if (roleSelected.equals("pilih role")) {
            showAlert("Login Gagal", "Silahkan pilih role");
            return;
        }

        try {

            Connection conn = DBConnection.connect();
            String sql = "SELECT * FROM users WHERE username=? AND password=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                String roleDatabase = rs.getString("role");

                if (!roleDatabase.equalsIgnoreCase(roleSelected)) {
                    showAlert("Login Gagal", "Role yang dipilih tidak sesuai");
                    return;
                }

                int idUser = rs.getInt("id");
                Session.setIdSiswa(idUser);
                // String role = rs.getString("role");

                if (roleDatabase.equalsIgnoreCase("admin")) {
                    Navigator.switchScene(txtUsername, "/view/dashboard_admin.fxml");
                } else {
                    Navigator.switchScene(txtUsername, "/view/dashboard_siswa.fxml");
                }
            } else {
                showAlert("Login Gagal", "Username atau password salah");
                // return;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
