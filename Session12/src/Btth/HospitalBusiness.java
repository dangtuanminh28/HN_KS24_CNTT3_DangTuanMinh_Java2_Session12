//package Btth;
//
//import java.sql.Connection;
//import java.sql.PreparedStatement;
//import java.sql.SQLException;
//
//public class HospitalBusiness {
//    public void updateMedicineStock(int id, int addedQuantity) {
//        try(Connection con = DataConnect.openConnect) {
//            PreparedStatement prepared = con.prepareStatement(
//                    "UPDATE medicines SET stock = stock + ? WHERE id = ?"
//            );
//            prepared.setInt(1, addedQuantity);
//            prepared.setInt(2, id);
//            int row = prepared.executeUpdate();
//            if (row > 0) {
//                System.out.println("Cập nhật thành công");
//            } else {
//                System.err.println("Thất bại");
//            }
//        } catch (SQLException e) {
//            System.err.println("Lỗi: " + e.getMessage());
//        }
//
//    }
//}
