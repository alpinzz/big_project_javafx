package controller;

import java.net.URL;
import java.util.ResourceBundle;

import dao.JadwalDAO;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import lib.Navigator;
import model.JadwalPelajaran;

public class TambahJadwalController implements Initializable {
    @FXML
    private TextField txtMapel, txtGuru, txtJamMulai, txtJamSelesai;

    @FXML
    private ComboBox<String> cmbHari;

    @FXML
    private Button btnSimpan, btnKembali;

    private JadwalDAO dao = new JadwalDAO();

    private int id = 0;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        cmbHari.getItems().addAll("Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu");

        btnSimpan.setOnAction(e -> simpanData());
        btnKembali.setOnAction(e -> handleKembali());
    }

    private void simpanData() {
        if (txtMapel.getText().isEmpty() || txtGuru.getText().isEmpty() || cmbHari.getValue() == null
                || txtJamMulai.getText().isEmpty() || txtJamSelesai.getText().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setContentText("Pastikan semua field terisi");
            alert.showAndWait();
            return;
        }

        JadwalPelajaran jadwal;
        if (id != 0) {
            jadwal = new JadwalPelajaran(id, txtMapel.getText(), txtGuru.getText(), cmbHari.getValue(),
                    txtJamMulai.getText(), txtJamSelesai.getText());

            if (dao.update(jadwal)) {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Berhasil");
                alert.setContentText("Data jadwal berhasil diperbarui");
                alert.showAndWait();

                Navigator.switchScene(btnSimpan, "/view/view_jadwal_pelajaran.fxml");

            }

        } else {
            jadwal = new JadwalPelajaran(txtMapel.getText(), txtGuru.getText(), cmbHari.getValue(),
                    txtJamMulai.getText(), txtJamSelesai.getText());

            if (dao.insert(jadwal)) {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Berhasil");
                alert.setContentText("Data Jadwal Pelajaran Berhasil Ditambahkan");
                alert.showAndWait();
                clearForm();
            } else {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setContentText("Data Jadwal Pelajaran Gagal Ditambahkan");
                alert.showAndWait();
            }

        }
    }

    private void clearForm() {
        txtMapel.clear();
        txtGuru.clear();
        txtJamMulai.clear();
        txtJamSelesai.clear();
        cmbHari.getSelectionModel().clearSelection();
    }

    public void editData(JadwalPelajaran jadwal) {
        id = jadwal.getId();

        txtMapel.setText(jadwal.getMataPelajaran());
        txtGuru.setText(jadwal.getGuru());
        cmbHari.setValue(jadwal.getHari());
        txtJamMulai.setText(jadwal.getJamMulai());
        txtJamSelesai.setText(jadwal.getJamSelesai());

        btnSimpan.setText("Update");
    }

    public void handleKembali() {
        Navigator.switchScene(btnKembali, "/view/view_jadwal_pelajaran.fxml");
    }
}
