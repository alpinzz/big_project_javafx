package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import database.DBConnection;
import model.Absensi;

public class AbsensiDAO {

    public List<Absensi> getAll() {
        List<Absensi> list = new ArrayList<>();

        try {
            Connection conn = DBConnection.connect();

            String sql = "SELECT * FROM absensi";

            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new Absensi(
                        rs.getInt("id"),
                        rs.getString("nama"),
                        rs.getString("status"),
                        rs.getString("tanggal")));
            }
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public boolean delete(int id) {
        try {
            Connection conn = DBConnection.connect();
            String sql = "DELETE FROM absensi WHERE id = ?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, id);
            ps.executeUpdate();

            conn.close();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public String getNamaSiswa(int idSiswa) {
        String nama = null;

        try {
            Connection conn = DBConnection.connect();
            String sql = "SELECT nama FROM siswa WHERE user_id = ?";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, idSiswa);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                nama = rs.getString("nama");
            }

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return nama;
    }

    public boolean simpanAbsensi(int idSiswa, String nama, String status) {
        try {
            Connection conn = DBConnection.connect();
            String sql = "INSERT INTO absensi(user_id, nama, status, tanggal) VALUES(?,?,?,CURDATE())";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, idSiswa);
            ps.setString(2, nama);
            ps.setString(3, status);

            ps.executeUpdate();

            conn.close();

            return true;
        } catch (Exception e) {
            e.printStackTrace();

            return false;
        }
    }
}
