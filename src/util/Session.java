package util;

public class Session {
    private static int idCalonSiswa;
    private static int idSiswa;

    public static int getIdCalonSiswa() {
        return idCalonSiswa;
    }

    public static void setCalonSiswa(int idCalonSiswa) {
        Session.idCalonSiswa = idCalonSiswa;
    }

    public static void clear() {
        idCalonSiswa = 0;
    }

    public static void setIdSiswa(int id) {
        idSiswa = id;
    }

    public static int getIdSiswa() {
        return idSiswa;
    }

    public static void clearIdSiswa() {
        idSiswa = 0;
    }
}
