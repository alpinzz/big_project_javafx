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

public class DataOrtuController {
    @FXML
    private TextField txtNama, txtPendidikan, txtPekerjaan, txtPenghasilan;

    @FXML
    private Button btnEdit;

    private int idOrtu;

    private void loadData(int idCalonSiswa) {
        try {
            Connection conn = DBConnection.connect();
            String sql = "SELECT * FROM ortu WHERE id_calon_siswa = ?";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, idCalonSiswa);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                this.idOrtu = rs.getInt("id");

                txtNama.setText(rs.getString("nama"));
                txtPendidikan.setText(rs.getString("pendidikan"));
                txtPekerjaan.setText(rs.getString("Pekerjaan"));
                txtPenghasilan.setText(rs.getString("penghasilan"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void updateData() {
        try {
            Connection conn = DBConnection.connect();
            String sql = "UPDATE ortu set nama = ?, pendidikan = ?, pekerjaan = ?, penghasilan = ? WHERE id = ?";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, txtNama.getText());
            ps.setString(2, txtPendidikan.getText());
            ps.setString(3, txtPekerjaan.getText());
            ps.setString(4, txtPenghasilan.getText());
            ps.setInt(5, idOrtu);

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
        int idCalonSiswa = Session.getIdCalonSiswa();
        loadData(idCalonSiswa);
        btnEdit.setOnAction(e -> updateData());
    }
}
