package controller;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import lib.Navigator;
import model.CalonSiswa;
import model.Pendaftaran;

public class CalonSiswaController {

    @FXML
    private TextField txtNama, txtNis, txtNik, txtNisn, txtAlamat, txtAgama;

    public boolean validate() {
        if (txtNama.getText().trim().isEmpty()) {
            txtNama.setStyle("-fx-border-color: red;");
            return false;
        }

        if (txtNis.getText().trim().isEmpty()) {
            txtNis.requestFocus();
            return false;
        }

        if (txtNik.getText().trim().isEmpty()) {
            txtNik.requestFocus();
            return false;
        }

        if (txtNisn.getText().trim().isEmpty()) {
            txtNisn.requestFocus();
            return false;
        }

        if (txtAlamat.getText().trim().isEmpty()) {
            txtAlamat.requestFocus();
            return false;
        }

        if (txtAgama.getText().trim().isEmpty()) {
            txtAgama.requestFocus();
            return false;
        }

        return true;
    }

    @FXML
    public void btnNext() {
        if (!validate()) {
            return;
        }

        CalonSiswa siswa = new CalonSiswa();

        siswa.setNama(txtNama.getText().trim());
        siswa.setNis(txtNis.getText().trim());
        siswa.setNik(txtNik.getText().trim());
        siswa.setNisn(txtNisn.getText().trim());
        siswa.setAlamat(txtAlamat.getText().trim());
        siswa.setAgama(txtAgama.getText().trim());

        Pendaftaran.getInstance().setCalonSiswa(siswa);

        try {
            Navigator.switchScene(txtNama, "/view/form_data_ortu.fxml");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
