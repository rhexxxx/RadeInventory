package Database;

import java.sql.Connection;
import java.sql.DriverManager;

public class Koneksi {
    private static String url = "jdbc:mysql://localhost:3306/Rade";
    private static String user = "root";
    private static String pass = "";

    public static Connection koneksi(){
        try {
            Connection conn = DriverManager.getConnection(url, user, pass);
            return conn;
        } catch (Exception e) {
            System.out.println("Error Koneksi " + e.getMessage());
        }
        return null;
    }
}
