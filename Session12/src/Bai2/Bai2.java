package Bai2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.PreparedStatement;

public class Bai2 {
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
        int patientId = 1;
        double temperature = 37.5;
        int heartRate = 0;
        String sql = "UPDATE patient_vitals SET temperature = ?, heart_rate = ? WHERE patient_id = ?";

        try (Connection conn = openConnect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            if (conn == null) {
                return;
            }

            pstmt.setDouble(1, temperature);
            pstmt.setInt(2, heartRate);
            pstmt.setInt(3, patientId);

            int rowsAffected = pstmt.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Cập nhật thành công bệnh nhân ID: " + patientId);
            } else {
                System.out.println("Không tìm thấy bệnh nhân có ID: " + patientId);
            }

        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
    }
}
