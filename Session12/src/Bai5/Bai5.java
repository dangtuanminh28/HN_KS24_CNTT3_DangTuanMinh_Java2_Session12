package Bai5;

import java.util.Scanner;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.CallableStatement;
import java.sql.Types;

public class Bai5 {
    private final static String DRIVER = "com.mysql.cj.jdbc.Driver";
    private final static String URL = "jdbc:mysql://localhost:3306/btth_data";
    private final static String USER = "root";
    private final static String PASSWORD = "cellfite90";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        while (true){
            System.out.println("""
                    Hệ thống quản lý Nội trú Rikkei-Hospital
                    1. Danh sách bệnh nhân
                    2. Thêm bệnh nhân mới
                    3. Cập nhật bệnh án
                    4. Xuất viện & Tính phí
                    5. Thoát chương trình
                    Vui lòng chọn chức năng (1-5): 
                    """);
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    showPatients();
                    break;
                case 2:
                    addPatient(sc);
                    break;
                case 3:
                    updatePatient(sc);
                    break;
                case 4:
                    dischargePatient(sc);
                    break;
                case 5:
                    System.out.println("Thoát chương trình");
                    break;
                default:
                    System.out.println("Lựa chọn ko hợp lệ");
            }
        }
    }

    private static void showPatients() {
        String sql = "SELECT id, name, age, department FROM patients";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("ID | Tên | Tuổi | Khoa Điều Trị");
            while (rs.next()) {
                System.out.printf("%d | %s | %d | %s\n",
                        rs.getInt("id"), rs.getString("name"), rs.getInt("age"), rs.getString("department"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void addPatient(Scanner sc) {
        System.out.print("Nhập tên bệnh nhân: ");
        String name = sc.nextLine();
        System.out.print("Nhập tuổi: ");
        int age = sc.nextInt(); sc.nextLine();
        System.out.print("Khoa điều trị: ");
        String dept = sc.nextLine();

        String sql = "INSERT INTO patients (name, age, department) VALUES (?, ?, ?)";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, name);
            pstmt.setInt(2, age);
            pstmt.setString(3, dept);
            pstmt.executeUpdate();
            System.out.println("Tiếp nhận thành công!");
        } catch (SQLException e) { e.printStackTrace(); }
    }

    private static void updatePatient(Scanner sc) {
        System.out.print("Nhập ID bệnh nhân cần cập nhật: ");
        int id = sc.nextInt(); sc.nextLine();
        System.out.print("Nhập Khoa điều trị mới: ");
        String newDept = sc.nextLine();

        String sql = "UPDATE patients SET department = ? WHERE id = ?";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, newDept);
            pstmt.setInt(2, id);
            int count = pstmt.executeUpdate();
            if (count > 0) {
                System.out.println("Cập nhật thành công!");
            } else {
                System.out.println("Không tìm thấy ID!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void dischargePatient(Scanner sc) {
        System.out.print("Nhập ID bệnh nhân xuất viện: ");
        int id = sc.nextInt();

        String sql = "{ call CALCULATE_DISCHARGE_FEE(?, ?) }";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             CallableStatement cstmt = conn.prepareCall(sql)) {

            cstmt.setInt(1, id);
            cstmt.registerOutParameter(2, Types.DECIMAL);
            cstmt.execute();

            double totalFee = cstmt.getDouble(2);
            System.out.println("Bệnh nhân ID " + id + " đã làm thủ tục xuất viện.");
            System.out.println("Tổng viện phí phải thanh toán: " + totalFee + "VNĐ");

        } catch (SQLException e) { e.printStackTrace(); }
    }
}
