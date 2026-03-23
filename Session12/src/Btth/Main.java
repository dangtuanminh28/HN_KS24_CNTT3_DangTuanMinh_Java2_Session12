package Btth;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Main {
    private final static String DRIVER = "com.mysql.cj.jdbc.Driver";
    private final static String URL = "jdbc:mysql://localhost:3306/btth_data";
    private final static String USER = "root";
    private final static String PASSWORD = "cellfite90";

    public static Connection openConnect() {
        Connection conn = null;
        try {
            Class.forName(DRIVER);
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Kết nối thành công");
        } catch (ClassNotFoundException e) {
            System.err.println("Lỗi: " + e.getMessage());
        } catch (SQLException e) {
            System.err.println("Lỗi: " + e.getMessage());
        }
        return conn;
    }

    public static void main(String[] args) {
        Connection myConn = openConnect();
        if (myConn != null) {
            try {
                System.out.println("Hệ thống đã sẵn sàng làm việc!");
                myConn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
