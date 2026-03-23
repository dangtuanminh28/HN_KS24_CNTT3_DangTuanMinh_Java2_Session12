package Bai4;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.PreparedStatement;

public class Bai4 {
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
        String sql = "INSERT INTO lab_results (patient_id, test_value) VALUES (?, ?)";

        long startTime = System.currentTimeMillis();

        try (Connection conn = openConnect()) {
            if (conn == null) {
                return;
            }

            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {

                for (int i = 1; i <= 1000; i++) {
                    // Nạp tham số
                    pstmt.setInt(1, i);
                    pstmt.setDouble(2, Math.random() * 100);

                    // Thực thi nạp dữ liệu
                    pstmt.executeUpdate();
                }
            }

            long endTime = System.currentTimeMillis();
            System.out.println("Kết quả: ");
            System.out.println("Tổng thời gian thực hiện: " + (endTime - startTime) + " ms");

        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
    }
}
