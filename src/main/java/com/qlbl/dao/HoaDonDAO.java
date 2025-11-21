package com.qlbl.dao;

import Database.Connect;
import com.qlbl.model.HoaDon;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class HoaDonDAO {
    // Thêm các hàm CRUD khác sau
    public List<HoaDon> getInvoiceHistoryByCustomerId(int makh) {
        List<HoaDon> list = new ArrayList<>();

        String sql = "SELECT mahd, manv, makh, tgian_tao, tong_tien, tong_thanh_toan, trang_thai "
                   + "FROM hoadon WHERE makh = ? ORDER BY tgian_tao DESC";

        try (Connection conn = Connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, makh);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    HoaDon hd = new HoaDon(
                            rs.getInt("mahd"),
                            rs.getInt("manv"),
                            rs.getInt("makh"),
                            rs.getTimestamp("tgian_tao"),
                            rs.getFloat("tong_tien"),
                            rs.getFloat("tong_thanh_toan"),
                            rs.getString("trang_thai")
                    );
                    list.add(hd);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
    // Hàm INSERT và trả về khóa tự động (mahd)
    public int insertHoaDon(Connection conn, HoaDon hd) throws SQLException {
        String INSERT_SQL = "INSERT INTO hoadon (manv, makh, tgian_tao, tong_tien, tong_thanh_toan, trang_thai) VALUES (?, ?, GETDATE(), ?, ?, ?)";
        int mahd = -1; // Mặc định trả về -1 nếu thất bại

        try (PreparedStatement pstmt = conn.prepareStatement(INSERT_SQL, Statement.RETURN_GENERATED_KEYS)) {
            // LƯU Ý: hd.getManv(), hd.getTongTien(), ... cần tồn tại trong Model
            pstmt.setInt(1, hd.getManv()); 
            pstmt.setInt(2, hd.getMakh());
            pstmt.setFloat(3, hd.getTongTien());
            pstmt.setFloat(4, hd.getTongThanhToan());
            pstmt.setString(5, hd.getTrangThai());
            
            int affectedRows = pstmt.executeUpdate();

            if (affectedRows > 0) {
                // Lấy ID tự động (mahd) vừa được tạo ra
                try (ResultSet rs = pstmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        mahd = rs.getInt(1); // Lấy giá trị cột đầu tiên (mahd)
                    }
                }
            }
        }
        return mahd;
    }
    
       public HoaDon getInvoiceById(int mahd) {
        String sql = "SELECT * FROM hoadon WHERE mahd = ?";
        HoaDon hd = null;

        try (Connection conn = Connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, mahd);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    hd = new HoaDon(
                            rs.getInt("mahd"),
                            rs.getInt("manv"),
                            rs.getInt("makh"),
                            rs.getTimestamp("tgian_tao"),
                            rs.getFloat("tong_tien"),
                            rs.getFloat("tong_thanh_toan"),
                            rs.getString("trang_thai")
                    );
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return hd;
    }

    // ===========================
    // 4. Lấy tất cả hóa đơn
    // ===========================
    public List<HoaDon> getAllInvoices() {
        List<HoaDon> list = new ArrayList<>();

        String sql = "SELECT * FROM hoadon ORDER BY tgian_tao DESC";

        try (Connection conn = Connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new HoaDon(
                        rs.getInt("mahd"),
                        rs.getInt("manv"),
                        rs.getInt("makh"),
                        rs.getTimestamp("tgian_tao"),
                        rs.getFloat("tong_tien"),
                        rs.getFloat("tong_thanh_toan"),
                        rs.getString("trang_thai")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
}
