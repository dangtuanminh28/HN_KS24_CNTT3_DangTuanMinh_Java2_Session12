package Bai1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Bai1 {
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
            System.err.println(e.getMessage());
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
        return conn;
    }

    public static void main(String[] args) {
        String sql = "SELECT * FROM doctor WHERE doctor_code = ? AND password = ?";

        try (Connection conn = openConnect()) {
            if (conn != null) {
                try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                    pstmt.setString(1, "DOC001");
                    pstmt.setString(2, "123456");

                    try (ResultSet rs = pstmt.executeQuery()) {
                        if (rs.next()) {
                            System.out.println("Đăng nhập thành công");
                            System.out.println("Chào: " + rs.getString("name"));
                        } else {
                            System.out.println("Đăng nhập thất bại");
                        }
                    }
                }
            }
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
    }
}