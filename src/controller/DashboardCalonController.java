package controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.layout.Pane;
import lib.Navigator;
import util.Session;

public class DashboardCalonController {

    @FXML
    private Pane contentPane;

    @FXML
    private Button btnLogout;

    @FXML
    public void initialize() {
        loadPage("/view/data_calon_siswa.fxml");

        btnLogout.setOnAction(e -> handleLogout());

    }

    @FXML
    public void showDataSiswa() {
        loadPage("/view/data_calon_siswa.fxml");
    }

    @FXML
    public void showDataOrtu() {
        loadPage("/view/data_ortu.fxml");
    }

    @FXML
    public void showDataAsalSekolah() {
        loadPage("/view/data_asal_sekolah.fxml");
    }

    private void loadPage(String fxml) {
        try {
            Node page = FXMLLoader.load(getClass().getResource(fxml));

            contentPane.getChildren().clear();
            contentPane.getChildren().add(page);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void handleLogout() {
        Session.clear();

        Navigator.switchScene(btnLogout, "/view/menu.fxml");
    }

}