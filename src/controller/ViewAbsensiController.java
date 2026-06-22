package controller;

import dao.AbsensiDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import lib.Navigator;
import model.Absensi;

public class ViewAbsensiController {
    @FXML
    private TableView<Absensi> tableAbsensi;

    @FXML
    private TableColumn<Absensi, String> colNama;

    @FXML
    private TableColumn<Absensi, String> colStatus;

    @FXML
    private TableColumn<Absensi, String> colTanggal;

    @FXML
    private Button btnKembali;

    private AbsensiDAO dao = new AbsensiDAO();

    @FXML
    public void initialize() {
        colNama.setCellValueFactory(new PropertyValueFactory<>("nama"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        colTanggal.setCellValueFactory(new PropertyValueFactory<>("tanggal"));

        loadData();
        btnKembali.setOnAction(e -> handleKembali());
    }

    private void loadData() {
        ObservableList<Absensi> data = FXCollections.observableArrayList(dao.getAll());
        tableAbsensi.setItems(data);
    }

    @FXML
    private void hapusAbsensi() {
        Absensi selected = tableAbsensi.getSelectionModel().getSelectedItem();

        if (selected == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setContentText("Pilih data absensi");
            alert.showAndWait();
            return;
        } else {
            dao.delete(selected.getId());
            loadData();
        }
    }

    private void handleKembali() {
        Navigator.switchScene(btnKembali, "/view/dashboard_admin.fxml");
    }
}
