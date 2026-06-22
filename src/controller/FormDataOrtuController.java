package controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import lib.Navigator;
import model.DataOrtu;
import model.Pendaftaran;

public class FormDataOrtuController {
    @FXML
    private TextField txtNama, txtPendidikan, txtPekerjaan, txtPenghasilan;

    @FXML
    private Label lblError;

    @FXML
    private Button btnNext;

    @FXML
    private void initialize() {
        btnNext.setOnAction(e -> handleNext());
    }

    private void handleNext() {
        lblError.setText("");

        if (!validate()) {
            return;
        }

        DataOrtu dataOrtu = new DataOrtu();

        dataOrtu.setNama(txtNama.getText().trim());
        dataOrtu.setPekerjaan(txtPekerjaan.getText().trim());
        dataOrtu.setPendidikan(txtPendidikan.getText().trim());
        dataOrtu.setPenghasilan(txtPenghasilan.getText().trim());

        Pendaftaran.getInstance().setDataOrtu(dataOrtu);

        Navigator.switchScene(btnNext, "/view/form_asal_sekolah.fxml");

    }

    private boolean validate() {
        if (txtNama.getText().trim().isEmpty()) {
            lblError.setText("Field wajib diisi");
            return false;
        }
        if (txtPendidikan.getText().trim().isEmpty()) {
            lblError.setText("Field wajib diisi");
            return false;
        }
        if (txtPekerjaan.getText().trim().isEmpty()) {
            lblError.setText("Field wajib diisi");
            return false;
        }
        if (txtPenghasilan.getText().trim().isEmpty()) {
            lblError.setText("Field wajib diisi");
            return false;
        }

        return true;
    }
}
