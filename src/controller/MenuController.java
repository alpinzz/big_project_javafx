package controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import lib.Navigator;

public class MenuController {

    @FXML
    private Button btnOpenLogin, btnMenuSpmb, btnOpenJadwal;

    @FXML
    public void initialize() {
        btnOpenLogin.setOnAction(e -> openLogin());
        btnMenuSpmb.setOnAction(e -> openMenuSpmb());
        btnOpenJadwal.setOnAction(e -> openJadwal());
    }

    public void openLogin() {
        Navigator.switchScene(btnOpenLogin, "/view/login.fxml");
    }

    public void openMenuSpmb() {
        Navigator.switchScene(btnMenuSpmb, "/view/menu_spmb.fxml");
    }

    public void openJadwal() {
        Navigator.switchScene(btnOpenJadwal, "/view/jadwal_pelajaran_siswa.fxml");
    }
}
