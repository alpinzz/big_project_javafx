package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import database.DBConnection;

public class LoginCalonSiswaDAO {

    public int login(String noPendaftaran,
            String nisn) {

        String sql = "SELECT * FROM calon_siswa WHERE no_pendaftaran=? AND nisn=?";

        try {
            Connection conn = DBConnection.connect();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, noPendaftaran);
            ps.setString(2, nisn);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt("id");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }
}
