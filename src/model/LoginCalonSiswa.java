package model;

public class LoginCalonSiswa {
    private String noPendaftaran;
    private String nisn;

    public LoginCalonSiswa() {
    }

    public LoginCalonSiswa(String noPendaftaran, String nisn) {
        this.noPendaftaran = noPendaftaran;
        this.nisn = nisn;
    }

    public String getNoPendaftaran() {
        return noPendaftaran;
    }

    public void setNoPendaftaran(String noPendaftaran) {
        this.noPendaftaran = noPendaftaran;
    }

    public String getNisn() {
        return nisn;
    }

    public void setNisn(String nisn) {
        this.nisn = nisn;
    }
}
