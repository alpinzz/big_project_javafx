package controller;

import dao.PendaftaranDAO;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import model.AsalSekolah;
import model.CalonSiswa;
import model.DataOrtu;
import model.Pendaftaran;

public class FormAsalSekolahController {
    @FXML
    private TextField txtAsalSekolah, txtAlamatSekolah, txtTahunLulus, txtStatus;

    @FXML
    private void handleDaftar() {
        if (!validate()) {
            return;
        }

        AsalSekolah asalSekolah = new AsalSekolah();

        asalSekolah.setAsalSekolah(txtAsalSekolah.getText().trim());
        asalSekolah.setAlamatSekolah(txtAlamatSekolah.getText().trim());
        asalSekolah.setTahunLulus(txtTahunLulus.getText().trim());
        asalSekolah.setStatus(txtStatus.getText().trim());

        Pendaftaran.getInstance().setAsalSekolah(asalSekolah);

        CalonSiswa siswa = Pendaftaran.getInstance().getCalonSiswa();
        DataOrtu ortu = Pendaftaran.getInstance().getDataOrtu();
        PendaftaranDAO dao = new PendaftaranDAO();

        String noPendaftaran = dao.simpanPendaftaran(siswa, ortu, asalSekolah);

        if (noPendaftaran != null) {

            String message = "Pendaftaran Berhasil\n\n" +
                    "No Pendaftaran: " + noPendaftaran + "\n" +
                    "Nama Lengkap: " + siswa.getNama() + "\n" +
                    "NISN: " + siswa.getNisn() + "\n" +
                    "Penting:\n" +
                    "Nomor Pendaftaran dan NISN digunakan untuk login ke Akun Calon Siswa.\n" +
                    "Simpan kedua data tersebut.";

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Pendaftaran Berhasil");
            alert.setHeaderText(null);

            TextArea text = new TextArea(message);
            text.setEditable(false);
            text.setWrapText(true);

            alert.getDialogPane().setContent(text);
            alert.showAndWait();
            clearForm();
        }

    }

    private boolean validate() {
        if (txtAsalSekolah.getText().isBlank()) {
            txtAsalSekolah.requestFocus();
            return false;
        }
        if (txtAlamatSekolah.getText().isBlank()) {
            txtAlamatSekolah.requestFocus();
            return false;
        }
        if (txtTahunLulus.getText().isBlank()) {
            txtTahunLulus.requestFocus();
            return false;
        }
        if (txtStatus.getText().isBlank()) {
            txtStatus.requestFocus();
            return false;
        }

        return true;
    }

    private void clearForm() {
        txtAsalSekolah.clear();
        txtAlamatSekolah.clear();
        txtTahunLulus.clear();
        txtStatus.clear();
    }

}
