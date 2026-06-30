package controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import lib.Navigator;
import util.Session;

public class DashboardSiswaController {

    @FXML
    private Button btnOpenAbsensi, btnGantiPassword, btnLogout;

    @FXML
    private void initialize() {
        btnOpenAbsensi.setOnAction(e -> bukaAbsensi());
        btnLogout.setOnAction(e -> logout());
        btnGantiPassword.setOnAction(e -> bukaGantiPassword());
    }

    private void bukaAbsensi() {
        Navigator.switchScene(btnOpenAbsensi, "/view/absensi.fxml");
    }

    private void bukaGantiPassword() {
        Navigator.switchScene(btnGantiPassword, "/view/ganti_password.fxml");
    }

    private void logout() {
        try {
            Session.clearIdSiswa();

            Navigator.switchScene(btnLogout, "/view/login.fxml");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
