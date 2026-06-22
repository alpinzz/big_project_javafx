package controller;

import dao.AbsensiDAO;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import util.Session;

public class AbsensiController {

    @FXML
    private TextField txtNama;

    @FXML
    private ComboBox<String> cmbStatus;

    private AbsensiDAO dao = new AbsensiDAO();

    @FXML
    public void initialize() {

        cmbStatus.getItems().addAll(
                "Hadir",
                "Izin",
                "Sakit",
                "Alpha");

        loadData();

    }

    @FXML
    public void simpan() {

        String status = cmbStatus.getValue();

        if (status == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Silahkan pilih status kehadiran");
            alert.showAndWait();
            return;
        }

        int idUser = Session.getIdSiswa();
        String nama = txtNama.getText();

        if (dao.simpanAbsensi(idUser, nama, status)) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setContentText("Absensi berhasil");
            alert.showAndWait();
            cmbStatus.setValue(null);
        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Absensi gagal");
            alert.showAndWait();
        }
    }

    private void loadData() {
        int idUser = Session.getIdSiswa();

        String nama = dao.getNamaSiswa(idUser);
        txtNama.setText(nama);
        txtNama.setEditable(false);
    }

}