package controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import database.DBConnection;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import lib.Navigator;
import util.Session;

public class GantiPasswordController {
    @FXML
    private TextField txtPasswordLama;

    @FXML
    private PasswordField txtPasswordBaru, txtKonfirmasi;

    @FXML
    private Button btnSimpan;

    @FXML
    public void initialize() {
        btnSimpan.setOnAction(e -> gantiPassword());
    }

    private void gantiPassword() {
        int idSiswa = Session.getIdSiswa();

        String passwordLama = txtPasswordLama.getText();
        String passwordBaru = txtPasswordBaru.getText();
        String konfirmasi = txtKonfirmasi.getText();

        if (!passwordBaru.equals(konfirmasi)) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Konfirmasi password tidak sama");
            alert.show();
            return;
        }

        try (Connection conn = DBConnection.connect()) {
            String sql = "SELECT password FROM users WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, idSiswa);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String passwordDatabase = rs.getString("password");

                if (!passwordDatabase.equals(passwordLama)) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setContentText("Password lama salah");
                    alert.show();
                    return;
                }

                String updatePw = "UPDATE users SET password = ? WHERE id = ?";
                PreparedStatement psUpdate = conn.prepareStatement(updatePw);
                psUpdate.setString(1, passwordBaru);
                psUpdate.setInt(2, idSiswa);

                psUpdate.executeUpdate();

                Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
                alert.setContentText("Password berhasil diubah");
                alert.showAndWait();
                Navigator.switchScene(btnSimpan, "/view/dashboard_siswa.fxml");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

}
