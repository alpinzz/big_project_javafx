package controller;

import dao.LoginCalonSiswaDAO;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import lib.Navigator;
import util.Session;

public class LoginCalonSiswaController {
    @FXML
    private TextField txtNoPendaftaran, txtNisn;

    @FXML
    private Button btnLogin;

    @FXML
    private void initialize() {
        btnLogin.setOnAction(e -> handleLogin());
    }

    public void handleLogin() {
        if (!validate()) {
            return;
        }

        LoginCalonSiswaDAO dao = new LoginCalonSiswaDAO();

        int calonSiswaId = dao.login(txtNoPendaftaran.getText().trim(),
                txtNisn.getText().trim());

        if (calonSiswaId > 0) {
            Session.setCalonSiswa(calonSiswaId);

            try {
                Navigator.switchScene(btnLogin, "/view/dashboard_calon_siswa.fxml");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private boolean validate() {
        if (txtNoPendaftaran.getText().trim().isEmpty()) {
            txtNoPendaftaran.requestFocus();
            return false;
        }
        if (txtNisn.getText().trim().isEmpty()) {
            txtNisn.requestFocus();
            return false;
        }

        return true;
    }
}
