package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class JDBCUtil {
    // Cau hinh ket noi SQL Server
    // Ban sua lai USER va PASSWORD theo tai khoan SQL Server tren may ban (mac dinh thuong la sa)
    private static final String HOST = "localhost";
    private static final String PORT = "1433";
    private static final String DB_NAME = "QLSV";
    private static final String USER = "sa";
    private static final String PASSWORD = "MatKhau@123"; // Doi thanh mat khau sa cua ban

    public static Connection getConnection() {
        Connection c = null;
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            String url = "jdbc:sqlserver://" + HOST + ":" + PORT
                    + ";databaseName=" + DB_NAME
                    + ";encrypt=true;trustServerCertificate=true;";
            c = DriverManager.getConnection(url, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            System.err.println("Chua them thu vien mssql-jdbc (.jar) vao project!");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("Ket noi CSDL that bai! Kiem tra lai SQL Server, port 1433 va tai khoan sa.");
            e.printStackTrace();
        }
        return c;
    }

    public static void closeConnection(Connection c) {
        try {
            if (c != null && !c.isClosed()) {
                c.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
