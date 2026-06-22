package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import database.DBConnection;
import model.JadwalPelajaran;

public class JadwalDAO {
    public List<JadwalPelajaran> getAll() {
        List<JadwalPelajaran> list = new ArrayList<>();

        String sql = "SELECT * FROM jadwal_pelajaran";

        try (Connection conn = DBConnection.connect();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new JadwalPelajaran(rs.getInt("id"),
                        rs.getString("mata_pelajaran"),
                        rs.getString("guru"),
                        rs.getString("hari"),
                        rs.getString("jam_mulai"),
                        rs.getString("jam_selesai")));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public boolean insert(JadwalPelajaran jadwal) {
        String sql = "INSERT INTO jadwal_pelajaran(mata_pelajaran, guru, hari, jam_mulai, jam_selesai) VALUES(?,?,?,?,?)";

        try (Connection conn = DBConnection.connect();
                PreparedStatement ps = conn.prepareStatement(sql);) {

            ps.setString(1, jadwal.getMataPelajaran());
            ps.setString(2, jadwal.getGuru());
            ps.setString(3, jadwal.getHari());
            ps.setString(4, jadwal.getJamMulai());
            ps.setString(5, jadwal.getJamSelesai());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean update(JadwalPelajaran jadwal) {

        String sql = "UPDATE jadwal_pelajaran SET mata_pelajaran=?, guru=?, hari=?, jam_mulai=?, jam_selesai=? WHERE id=?";

        try (
                Connection conn = DBConnection.connect();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, jadwal.getMataPelajaran());
            ps.setString(2, jadwal.getGuru());
            ps.setString(3, jadwal.getHari());
            ps.setString(4, jadwal.getJamMulai());
            ps.setString(5, jadwal.getJamSelesai());
            ps.setInt(6, jadwal.getId());

            int result = ps.executeUpdate();

            return result > 0;

        } catch (Exception e) {

            e.printStackTrace();
            return false;

        }
    }

    public boolean hapus(int id) {
        String sql = "DELETE FROM jadwal_pelajaran WHERE id = ?";

        try (Connection conn = DBConnection.connect();
                PreparedStatement ps = conn.prepareStatement(sql);) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

}
