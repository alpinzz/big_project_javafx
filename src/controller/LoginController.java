package controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import database.DBConnection;
import javafx.fxml.FXML;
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

    public void handleLogin() {
        String username = txtUsername.getText();
        String password = txtPassword.getText();

        try {
            Connection conn = DBConnection.connect();
            String sql = "SELECT * FROM users WHERE username=? AND password=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                int idUser = rs.getInt("id");
                Session.setIdSiswa(idUser);
                String role = rs.getString("role");

                if ("admin".equals(role)) {
                    Navigator.switchScene(txtUsername, "/view/dashboard_admin.fxml");
                } else {
                    Navigator.switchScene(txtUsername, "/view/dashboard_siswa.fxml");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
