package model;

public class Pendaftaran {
    private static Pendaftaran instance = new Pendaftaran();

    private CalonSiswa calonSiswa;
    private DataOrtu dataOrtu;
    private AsalSekolah asalSekolah;

    private Pendaftaran() {
    }

    public static Pendaftaran getInstance() {
        return instance;
    }

    public CalonSiswa getCalonSiswa() {
        return calonSiswa;
    }

    public void setCalonSiswa(CalonSiswa calonSiswa) {
        this.calonSiswa = calonSiswa;
    }

    public DataOrtu getDataOrtu() {
        return dataOrtu;
    }

    public void setDataOrtu(DataOrtu dataOrtu) {
        this.dataOrtu = dataOrtu;
    }

    public AsalSekolah getAsalSekolah() {
        return asalSekolah;
    }

    public void setAsalSekolah(AsalSekolah asalSekolah) {
        this.asalSekolah = asalSekolah;
    }
}
