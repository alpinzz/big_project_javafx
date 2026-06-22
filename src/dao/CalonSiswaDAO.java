package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import database.DBConnection;
import model.CalonSiswa;

public class CalonSiswaDAO {
    public List<CalonSiswa> getAll() {
        List<CalonSiswa> list = new ArrayList<>();
        String sql = "SELECT * FROM calon_siswa";

        try (Connection connn = DBConnection.connect();
                PreparedStatement ps = connn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                CalonSiswa siswa = new CalonSiswa();

                siswa.setId(rs.getInt("id"));
                siswa.setNoPendaftaran(rs.getString("no_pendaftaran"));
                siswa.setNama(rs.getString("nama"));
                siswa.setNis(rs.getString("nis"));
                siswa.setNik(rs.getString("nik"));
                siswa.setNisn(rs.getString("nisn"));
                siswa.setAlamat(rs.getString("alamat"));
                siswa.setAgama(rs.getString("agama"));

                list.add(siswa);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public CalonSiswa findById(int id) {
        String sql = "SELECT * FROM calon_siswa WHERE id = ?";

        try (Connection conn = DBConnection.connect();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                CalonSiswa siswa = new CalonSiswa();

                siswa.setNoPendaftaran(rs.getString("no_pendaftaran"));
                siswa.setNama(rs.getString("nama"));
                siswa.setNis(rs.getString("nis"));
                siswa.setNik(rs.getString("nik"));
                siswa.setNisn(rs.getString("nisn"));
                siswa.setAlamat(rs.getString("alamat"));
                siswa.setAgama(rs.getString("agama"));

                return siswa;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

}
