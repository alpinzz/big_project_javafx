package controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import database.DBConnection;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
import util.Session;

public class DataCalonSiswaController {
    @FXML
    private TextField txtNama, txtNis, txtNik, txtNisn, txtAlamat, txtAgama;

    @FXML
    private Button btnEdit;

    private int idCalonSiswa;

    private void loadData(int id) {
        try {
            Connection conn = DBConnection.connect();

            String sql = "SELECT * FROM calon_siswa WHERE id = ?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                this.idCalonSiswa = rs.getInt("id");

                txtNama.setText(rs.getString("nama"));
                txtNis.setText(rs.getString("nis"));
                txtNik.setText(rs.getString("nik"));
                txtNisn.setText(rs.getString("nisn"));
                txtAlamat.setText(rs.getString("alamat"));
                txtAgama.setText(rs.getString("agama"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void updateData() {
        try {
            Connection conn = DBConnection.connect();
            String sql = "UPDATE calon_siswa SET nama=?, nis=?, nik=?, nisn=?, alamat=?, agama=? WHERE id=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, txtNama.getText());
            ps.setString(2, txtNis.getText());
            ps.setString(3, txtNik.getText());
            ps.setString(4, txtNisn.getText());
            ps.setString(5, txtAlamat.getText());
            ps.setString(6, txtAgama.getText());
            ps.setInt(7, idCalonSiswa);

            int result = ps.executeUpdate();

            if (result > 0) {
                Alert alert = new Alert(AlertType.INFORMATION);
                alert.setContentText("Update data berhasil");
                alert.showAndWait();
            } else {
                Alert alert = new Alert(AlertType.ERROR);
                alert.setContentText("Update data gagal");
                alert.showAndWait();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void initialize() {
        int id = Session.getIdCalonSiswa();
        loadData(id);

        btnEdit.setOnAction(e -> updateData());
    }

}
