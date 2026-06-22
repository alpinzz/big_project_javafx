package controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import lib.Navigator;

public class MenuSpmbController {

    @FXML
    private Button btnOpenFormSiswa, btnOpenLoginCalonSiswa, btnKembali;

    @FXML
    private void initialize() {
        btnOpenFormSiswa.setOnAction(e -> openFormSiswa());
        btnOpenLoginCalonSiswa.setOnAction(e -> openLoginCalonSiswa());
        btnKembali.setOnAction(e -> handleKembali());
    }

    private void openFormSiswa() {
        Navigator.switchScene(btnOpenFormSiswa, "/view/form_siswa.fxml");
    }

    private void openLoginCalonSiswa() {
        Navigator.switchScene(btnOpenLoginCalonSiswa, "/view/logincalonsiswa.fxml");
    }

    private void handleKembali() {
        Navigator.switchScene(btnKembali, "/view/menu.fxml");
    }

}
