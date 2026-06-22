package model;

public class JadwalPelajaran {
    private int id;
    private String mataPelajaran;
    private String guru;
    private String hari;
    private String jamMulai;
    private String jamSelesai;

    public JadwalPelajaran(int id, String mataPelajaran, String guru, String hari, String jamMulai, String jamSelesai) {
        this.id = id;
        this.mataPelajaran = mataPelajaran;
        this.guru = guru;
        this.hari = hari;
        this.jamMulai = jamMulai;
        this.jamSelesai = jamSelesai;
    }

    public JadwalPelajaran(String mataPelajaran, String guru, String hari, String jamMulai, String jamSelesai) {
        this.mataPelajaran = mataPelajaran;
        this.guru = guru;
        this.hari = hari;
        this.jamMulai = jamMulai;
        this.jamSelesai = jamSelesai;
    }

    public int getId() {
        return id;
    }

    public String getMataPelajaran() {
        return mataPelajaran;
    }

    public void setMataPelajaran(String mataPelajaran) {
        this.mataPelajaran = mataPelajaran;
    }

    public String getGuru() {
        return guru;
    }

    public void setGuru(String guru) {
        this.guru = guru;
    }

    public String getHari() {
        return hari;
    }

    public void setHari(String hari) {
        this.hari = hari;
    }

    public String getJamMulai() {
        return jamMulai;
    }

    public void setJamMulai(String jamMulai) {
        this.jamMulai = jamMulai;
    }

    public String getJamSelesai() {
        return jamSelesai;
    }

    public void setJamSelesai(String jamSelesai) {
        this.jamSelesai = jamSelesai;
    }

}
