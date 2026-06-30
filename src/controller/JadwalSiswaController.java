package controller;

import dao.JadwalDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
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
    private TextField txtCariMapel;

    @FXML
    private Button btnKembali;

    private ObservableList<JadwalPelajaran> data = FXCollections.observableArrayList();
    private FilteredList<JadwalPelajaran> filterMapel;

    private JadwalDAO dao = new JadwalDAO();

    @FXML
    public void initialize() {
        colMapel.setCellValueFactory(new PropertyValueFactory<>("mataPelajaran"));
        colGuru.setCellValueFactory(new PropertyValueFactory<>("guru"));
        colHari.setCellValueFactory(new PropertyValueFactory<>("hari"));
        colJamMulai.setCellValueFactory(new PropertyValueFactory<>("jamMulai"));
        colJamSelesai.setCellValueFactory(new PropertyValueFactory<>("jamSelesai"));
        btnKembali.setOnAction(e -> handleKembali());

        filterMapel = new FilteredList<>(data, p -> true);

        SortedList<JadwalPelajaran> sortedData = new SortedList<>(filterMapel);
        sortedData.comparatorProperty().bind(tableJadwal.comparatorProperty());

        tableJadwal.setItems(sortedData);
        txtCariMapel.textProperty().addListener((obs, oldValue, newValue) -> cariData(newValue));

        loadData();
    }

    private void loadData() {

        data.clear();
        data.addAll(dao.getAll());
    }

    private void cariData(String keyword) {
        filterMapel.setPredicate(jadwal -> {
            if (keyword == null || keyword.trim().isEmpty()) {
                return true;
            }

            final String search = keyword.toLowerCase();

            return jadwal.getMataPelajaran().toLowerCase().contains(search);
        });
    }

    private void handleKembali() {
        Navigator.switchScene(btnKembali, "/view/menu.fxml");
    }
}
