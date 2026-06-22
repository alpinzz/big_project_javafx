package controller;

import dao.JadwalDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import lib.Navigator;
import model.JadwalPelajaran;

public class JadwalSiswaController {
    @FXML
    private TableView<JadwalPelajaran> tableJadwal;

    @FXML
    private TableColumn<JadwalPelajaran, String> colMapel;

    @FXML
    private TableColumn<JadwalPelajaran, String> colGuru;

    @FXML
    private TableColumn<JadwalPelajaran, String> colHari;

    @FXML
    private TableColumn<JadwalPelajaran, String> colJamMulai;

    @FXML
    private TableColumn<JadwalPelajaran, String> colJamSelesai;

    @FXML
    private Button btnKembali;

    private JadwalDAO dao = new JadwalDAO();

    @FXML
    public void initialize() {
        colMapel.setCellValueFactory(new PropertyValueFactory<>("mataPelajaran"));
        colGuru.setCellValueFactory(new PropertyValueFactory<>("guru"));
        colHari.setCellValueFactory(new PropertyValueFactory<>("hari"));
        colJamMulai.setCellValueFactory(new PropertyValueFactory<>("jamMulai"));
        colJamSelesai.setCellValueFactory(new PropertyValueFactory<>("jamSelesai"));
        btnKembali.setOnAction(e -> handleKembali());

        loadData();
    }

    private void loadData() {
        ObservableList<JadwalPelajaran> data = FXCollections.observableArrayList(dao.getAll());

        tableJadwal.setItems(data);
    }

    private void handleKembali() {
        Navigator.switchScene(btnKembali, "/view/menu.fxml");
    }
}
