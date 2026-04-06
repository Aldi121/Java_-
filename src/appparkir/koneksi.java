package appparkir;

import java.sql.Connection;
import java.sql.DriverManager;

public class koneksi {

    public static Connection getKoneksi() throws Exception {
        String url = "jdbc:mysql://localhost:3306/parkir";
        String user = "root";
        String pass = "";

        return DriverManager.getConnection(url, user, pass);
    }
}
