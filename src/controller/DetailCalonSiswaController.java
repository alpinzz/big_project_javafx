package controller;

import dao.SiswaDAO;
import javafx.fxml.FXML;

import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import lib.Navigator;
import model.CalonSiswa;
import util.Session;

public class DetailCalonSiswaController {
    @FXML
    private TextField txtNama, txtNis, txtNik, txtNisn, txtAgama, txtAlamat, txtUsername, txtPassword;

    @FXML
    private Button btnTerima, btnKembali;

    private CalonSiswa calonSiswa;

    @FXML
    public void initialize() {
        btnTerima.setOnAction(e -> terimaSiswa());
        btnKembali.setOnAction(e -> kembali());
    }

    public void setData(CalonSiswa siswa) {
        this.calonSiswa = siswa;

        txtNama.setText(siswa.getNama());
        txtNis.setText(siswa.getNis());
        txtNik.setText(siswa.getNik());
        txtNisn.setText(siswa.getNisn());
        txtAlamat.setText(siswa.getAlamat());
        txtAgama.setText(siswa.getAgama());
    }

    private void terimaSiswa() {
        String username = txtUsername.getText();
        String password = txtPassword.getText();

        if (username.isEmpty() || password.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setContentText("Username dan Password wajib diisi");
            alert.showAndWait();
            return;
        }

        SiswaDAO dao = new SiswaDAO();

        int idCalonSiswa = Session.getIdCalonSiswa();
        if (dao.terimaSiswa(idCalonSiswa, username, password)) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setContentText("Akun siswa berhasil dibuat");
            alert.showAndWait();

            Navigator.switchScene(btnTerima, "/view/dashboard_admin.fxml");
        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Akun siswa gagal dibuat");
            alert.showAndWait();
        }

    }

    private void kembali() {
        Navigator.switchScene(btnKembali, "/view/view_calon_siswa.fxml");
    }
}
