package controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import lib.Navigator;
import util.Session;

public class DashboardAdminController {
    @FXML
    private Button btnJadwal, btnAbsensi, btnRegister, btnLogout;

    @FXML
    private void initialize() {
        btnJadwal.setOnAction(e -> tambahJadwal());
        btnAbsensi.setOnAction(e -> openAbsensi());
        btnRegister.setOnAction(e -> openCalonSiswa());

        btnLogout.setOnAction(e -> handleLogout());
    }

    private void tambahJadwal() {
        Navigator.switchScene(btnJadwal, "/view/view_jadwal_pelajaran.fxml");
    }

    private void openAbsensi() {
        Navigator.switchScene(btnAbsensi, "/view/view_absensi.fxml");

    }

    private void openCalonSiswa() {
        Navigator.switchScene(btnRegister, "/view/view_calon_siswa.fxml");

    }

    private void handleLogout() {
        Session.clearIdSiswa();

        Navigator.switchScene(btnLogout, "/view/login.fxml");
    }
}
