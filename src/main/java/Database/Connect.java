package Database;

import java.sql.Connection;
import java.sql.DriverManager;

public class Connect {
    public static Connection getConnection() {
        String url = "jdbc:sqlserver://localhost:1433;databaseName=Yarndb;encrypt=false;";
        String user = "sa";
        String pass = "@Admin123";
        try {
            Connection conn = DriverManager.getConnection(url, user, pass);
            System.out.println("Ket noi thanh cong!");
            return conn;
        } catch (Exception e) {
            System.out.println("Loi:  " + e.getMessage());
            return null;
        }
    }

    // ✅ Thêm main() để test
    public static void main(String[] args) {
        getConnection();
    }
}

