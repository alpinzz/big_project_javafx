package controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import lib.Navigator;
import model.JadwalPelajaran;

public class DetailJadwalController {
    @FXML
    private TextField txtMapel, txtGuru, txtHari, txtJamMulai, txtJamSelesai;

    @FXML
    private Button btnKembali;

    @FXML
    public void initialize() {
        btnKembali.setOnAction(e -> kembali());
    }

    public void setData(JadwalPelajaran jadwal) {
        txtMapel.setText(jadwal.getMataPelajaran());
        txtGuru.setText(jadwal.getGuru());
        txtHari.setText(jadwal.getHari());
        txtJamMulai.setText(jadwal.getJamMulai());
        txtJamSelesai.setText(jadwal.getJamSelesai());
    }

    private void kembali() {
        Navigator.switchScene(btnKembali, "/view/view_jadwal_pelajaran.fxml");
    }
}
