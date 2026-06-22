package controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import database.DBConnection;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import util.Session;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class DataAsalSekolahController {
    @FXML
    private TextField txtAsalSekolah, txtAlamatSekolah, txtTahunLulus, txtStatus;

    @FXML
    private Button btnEdit;

    private int idAsalSekolah;

    public void loadData(int id) {
        try {
            Connection conn = DBConnection.connect();
            String sql = "SELECT * FROM asal_sekolah WHERE id_calon_siswa = ?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                this.idAsalSekolah = rs.getInt("id");

                txtAsalSekolah.setText(rs.getString("asal_sekolah"));
                txtAlamatSekolah.setText(rs.getString("alamat_sekolah"));
                txtTahunLulus.setText(rs.getString("tahun_lulus"));
                txtStatus.setText(rs.getString("status"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void updateData() {
        try {
            Connection conn = DBConnection.connect();
            String sql = "UPDATE asal_sekolah set asal_sekolah = ?, alamat_sekolah = ?, tahun_lulus = ?, status = ? WHERE id = ?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, txtAsalSekolah.getText());
            ps.setString(2, txtAlamatSekolah.getText());
            ps.setString(3, txtTahunLulus.getText());
            ps.setString(4, txtStatus.getText());
            ps.setInt(5, idAsalSekolah);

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
