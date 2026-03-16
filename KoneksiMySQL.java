import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class KoneksiMySQL {
    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(
                "jdbc:mysql://localhost/db_rumahsakit",
                "root",
                ""
            );
        } catch (SQLException e) {
            System.out.println("Koneksi gagal");
            return null;
        }
    }
}
