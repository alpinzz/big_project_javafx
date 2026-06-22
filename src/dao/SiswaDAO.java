package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import database.DBConnection;

public class SiswaDAO {
    public boolean terimaSiswa(int idCalonSiswa, String username, String password) {
        Connection conn = DBConnection.connect();

        try {
            conn.setAutoCommit(false);
            String sql = "SELECT * FROM calon_siswa WHERE id = ?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, idCalonSiswa);

            ResultSet rs = ps.executeQuery();

            if (!rs.next()) {
                return false;
            }

            String nama = rs.getString("nama");
            String nis = rs.getString("nis");
            String nik = rs.getString("nik");
            String nisn = rs.getString("nisn");
            String alamat = rs.getString("alamat");
            String agama = rs.getString("agama");

            String insert = "INSERT INTO users(username, password, role) VALUES(?,?,?)";

            PreparedStatement psUser = conn.prepareStatement(insert, PreparedStatement.RETURN_GENERATED_KEYS);

            psUser.setString(1, username);
            psUser.setString(2, password);
            psUser.setString(3, "siswa");

            psUser.executeUpdate();
            ResultSet key = psUser.getGeneratedKeys();

            int idUser = 0;
            if (key.next()) {
                idUser = key.getInt(1);
            }

            String insertSiswa = "INSERT INTO siswa(user_id, nama, nis, nik, nisn, alamat, agama) VALUES(?,?,?,?,?,?,?)";
            PreparedStatement psSiswa = conn.prepareStatement(insertSiswa);

            psSiswa.setInt(1, idUser);
            psSiswa.setString(2, nama);
            psSiswa.setString(3, nis);
            psSiswa.setString(4, nik);
            psSiswa.setString(5, nisn);
            psSiswa.setString(6, alamat);
            psSiswa.setString(7, agama);

            psSiswa.executeUpdate();

            String delete = "DELETE FROM calon_siswa WHERE id = ?";

            PreparedStatement psDelete = conn.prepareStatement(delete);
            psDelete.setInt(1, idCalonSiswa);
            psDelete.executeUpdate();

            conn.commit();

            return true;
        } catch (Exception e) {
            e.printStackTrace();
            try {
                if (conn != null) {
                    conn.rollback();
                }
            } catch (Exception err) {
                err.printStackTrace();
            }
            return false;
        } finally {
            try {
                conn.close();
            } catch (Exception e) {

            }
        }

    }
}
