package com.qlbl.dao;

import Database.Connect;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VanchuyenDAO {

    private final String SELECT_ALL_SQL =
        "SELECT vc.madvc, vc.mahd, kh.ten AS ten_kh, hd.tong_thanh_toan, vc.trang_thai " +
        "FROM vanchuyen vc " +
        "JOIN hoadon hd ON vc.mahd = hd.mahd " +
        "JOIN khachhang kh ON hd.makh = kh.makh";

    private final String UPDATE_SQL =
        "UPDATE vanchuyen SET trang_thai = ? WHERE madvc = ?";

    // Lấy danh sách vận chuyển
    public List<Object[]> getAllShipping() {
        List<Object[]> list = new ArrayList<>();
        try (Connection conn = Connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_ALL_SQL);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Object[]{
                        rs.getInt("madvc"),
                        rs.getInt("mahd"),
                        rs.getString("ten_kh"),
                        rs.getFloat("tong_thanh_toan"),
                        rs.getString("trang_thai")
                });
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // Cập nhật trạng thái VC
    public boolean updateStatus(int madvc, String status) {
        try (Connection conn = Connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(UPDATE_SQL)) {

            ps.setString(1, status);
            ps.setInt(2, madvc);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    public int createShipmentForInvoice(Connection conn, int mahd) {
    String sql = "INSERT INTO vanchuyen(mahd, trang_thai, gia_giao) VALUES (?, 'Cho xu ly', 0)";
    try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
        pstmt.setInt(1, mahd);
        return pstmt.executeUpdate();
    } catch (SQLException e) {
        System.out.println(">>> LỖI VC: " + e.getMessage());
        return 0;
    }
}
}
