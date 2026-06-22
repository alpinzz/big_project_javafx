package model;

public class Absensi {
    private int id;
    private String nama;
    private String status;
    private String tanggal;

    public Absensi(int id, String nama, String status, String tanggal) {
        this.id = id;
        this.nama = nama;
        this.status = status;
        this.tanggal = tanggal;
    }

    public int getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }

    public String getStatus() {
        return status;
    }

    public String getTanggal() {
        return tanggal;
    }
}
