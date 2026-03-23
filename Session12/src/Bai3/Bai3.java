package Bai3;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.CallableStatement;

public class Bai3 {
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
        String sql = "{ call GET_SURGERY_FEE(?, ?) }";
        int inputSurgeryId = 10;

        try (Connection conn = openConnect();
             CallableStatement cstmt = conn.prepareCall(sql)) {

            if (conn == null) {
                return;
            }

            cstmt.setInt(1, inputSurgeryId);
            cstmt.registerOutParameter(2, java.sql.Types.DECIMAL);
            cstmt.execute();

            double fee = cstmt.getDouble(2);

            System.out.println("Kết quả: ");
            System.out.println("Mã phẫu thuật: " + inputSurgeryId);
            System.out.println("Tổng: " + fee + " VNĐ");

        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
    }
}
