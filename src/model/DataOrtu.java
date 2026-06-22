package model;

public class DataOrtu {
    private String nama;
    private String pendidikan;
    private String pekerjaan;
    private String penghasilan;

    public DataOrtu() {
    }

    public DataOrtu(String nama, String pendidikan, String pekerjaan, String penghasilan) {
        this.nama = nama;
        this.pendidikan = pendidikan;
        this.pekerjaan = pekerjaan;
        this.penghasilan = penghasilan;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getPendidikan() {
        return pendidikan;
    }

    public void setPendidikan(String pendidikan) {
        this.pendidikan = pendidikan;
    }

    public String getPekerjaan() {
        return pekerjaan;
    }

    public void setPekerjaan(String pekerjaan) {
        this.pekerjaan = pekerjaan;
    }

    public String getPenghasilan() {
        return penghasilan;
    }

    public void setPenghasilan(String penghasilan) {
        this.penghasilan = penghasilan;
    }

}
