package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.UUID;

import database.DBConnection;
import model.AsalSekolah;
import model.CalonSiswa;
import model.DataOrtu;

public class PendaftaranDAO {
    public String simpanPendaftaran(CalonSiswa siswa, DataOrtu ortu, AsalSekolah asalSekolah) {
        Connection conn = null;

        try {
            conn = DBConnection.connect();

            conn.setAutoCommit(false);

            String noPendaftaran = "PPDB" + UUID.randomUUID().toString().substring(0,
                    8).toUpperCase();

            String sqlCalonSiswa = "INSERT INTO calon_siswa(no_pendaftaran, nama, nis, nik, nisn, alamat, agama) VALUES (?,?,?,?,?,?,?)";

            PreparedStatement psCalonSiswa = conn.prepareStatement(sqlCalonSiswa,
                    Statement.RETURN_GENERATED_KEYS);

            psCalonSiswa.setString(1, noPendaftaran);
            psCalonSiswa.setString(2, siswa.getNama());
            psCalonSiswa.setString(3, siswa.getNis());
            psCalonSiswa.setString(4, siswa.getNik());
            psCalonSiswa.setString(5, siswa.getNisn());
            psCalonSiswa.setString(6, siswa.getAlamat());
            psCalonSiswa.setString(7, siswa.getAgama());

            psCalonSiswa.executeUpdate();

            ResultSet rs = psCalonSiswa.getGeneratedKeys();

            int calonSiswaId = 0;

            if (rs.next()) {
                calonSiswaId = rs.getInt(1);
            }

            String sqlOrtu = "INSERT INTO ortu(id_calon_siswa, nama, pendidikan, pekerjaan, penghasilan) VALUES(?,?,?,?,?)";

            PreparedStatement psOrtu = conn.prepareStatement(sqlOrtu);

            psOrtu.setInt(1, calonSiswaId);
            psOrtu.setString(2, ortu.getNama());
            psOrtu.setString(3, ortu.getPendidikan());
            psOrtu.setString(4, ortu.getPekerjaan());
            psOrtu.setString(5, ortu.getPenghasilan());

            psOrtu.executeUpdate();

            String sqlSekolah = "INSERT INTO asal_sekolah(id_calon_siswa, asal_sekolah, alamat_sekolah, tahun_lulus, status) VALUES (?,?,?,?,?)";

            PreparedStatement psSekolah = conn.prepareStatement(sqlSekolah);

            psSekolah.setInt(1, calonSiswaId);
            psSekolah.setString(2, asalSekolah.getAsalSekolah());
            psSekolah.setString(3, asalSekolah.getAlamatSekolah());
            psSekolah.setString(4, asalSekolah.getTahunLulus());
            psSekolah.setString(5, asalSekolah.getStatus());

            psSekolah.executeUpdate();

            conn.commit();
            return noPendaftaran;

        } catch (Exception e) {
            try {
                if (conn != null) {
                    conn.rollback();
                }
            } catch (Exception err) {
                err.printStackTrace();
            }
            e.printStackTrace();

            return null;
        }
    }

}
