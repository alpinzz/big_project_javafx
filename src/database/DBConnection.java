package database;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    private static String url = "jdbc:mysql://localhost:3306/big_project";
    private static String user = "root";
    private static String password = "";

    public static Connection connect() {
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(url, user, password);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return connection;

    }

}
