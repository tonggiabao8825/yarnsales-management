package com.qlbl.dao;

import Database.Connect;
import com.qlbl.model.PhieuNhap;
import com.qlbl.model.ChiTietPhieuCungCap;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PhieuNhapDAO {
    
    // Lấy tất cả phiếu nhập với chi tiết
    public List<PhieuNhap> getAllPhieuNhap() {
        List<PhieuNhap> list = new ArrayList<>();
        String sql = "SELECT * FROM phieucungcap ORDER BY ngay_lap DESC";
        
        try (Connection conn = Connect.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                PhieuNhap pn = new PhieuNhap(
                    rs.getInt("maphieu"),
                    rs.getInt("manv"),
                    rs.getInt("mancc"),
                    rs.getTimestamp("ngay_lap"),
                    rs.getString("trang_thai")
                );
                list.add(pn);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    
    // Lấy chi tiết phiếu theo mã phiếu
    public List<ChiTietPhieuCungCap> getChiTietByMaPhieu(int maphieu) {
        List<ChiTietPhieuCungCap> list = new ArrayList<>();
        String sql = "SELECT * FROM chitietphieu WHERE maphieu = ?";
        
        try (Connection conn = Connect.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, maphieu);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                ChiTietPhieuCungCap ct = new ChiTietPhieuCungCap(
                    rs.getInt("maphieu"),
                    rs.getInt("msp"),
                    rs.getInt("so_luong"),
                    rs.getFloat("don_gia"),
                    rs.getFloat("thanh_tien")
                );
                list.add(ct);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    
    // Thêm phiếu nhập mới với chi tiết và cập nhật tồn kho
    public boolean insertPhieuNhapWithDetails(int manv, int mancc, List<ChiTietPhieuCungCap> chiTietList) {
        String sqlInsertPhieu = "INSERT INTO phieucungcap (manv, mancc, ngay_lap, trang_thai) " +
                               "VALUES (?, ?, GETDATE(), N'Đã nhập')";
        String sqlInsertChiTiet = "INSERT INTO chitietphieu (maphieu, msp, so_luong, don_gia, thanh_tien) " +
                                 "VALUES (?, ?, ?, ?, ?)";
        String sqlUpdateStock = "UPDATE sanpham SET so_luong_ton = so_luong_ton + ? WHERE msp = ?";
        
        Connection conn = null;
        try {
            conn = Connect.getConnection();
            conn.setAutoCommit(false); // Bắt đầu transaction
            
            // 1. Insert phiếu nhập và lấy maphieu
            int maphieu = 0;
            try (PreparedStatement pstmt = conn.prepareStatement(sqlInsertPhieu, Statement.RETURN_GENERATED_KEYS)) {
                pstmt.setInt(1, manv);
                pstmt.setInt(2, mancc);
                pstmt.executeUpdate();
                
                ResultSet rs = pstmt.getGeneratedKeys();
                if (rs.next()) {
                    maphieu = rs.getInt(1);
                }
            }
            
            // 2. Insert chi tiết và cập nhật tồn kho
            try (PreparedStatement pstmtChiTiet = conn.prepareStatement(sqlInsertChiTiet);
                 PreparedStatement pstmtStock = conn.prepareStatement(sqlUpdateStock)) {
                
                for (ChiTietPhieuCungCap ct : chiTietList) {
                    // Insert chi tiết
                    pstmtChiTiet.setInt(1, maphieu);
                    pstmtChiTiet.setInt(2, ct.getMsp());
                    pstmtChiTiet.setInt(3, ct.getSoLuong());
                    pstmtChiTiet.setFloat(4, ct.getGiaNhap());
                    pstmtChiTiet.setFloat(5, ct.getTongTien());
                    pstmtChiTiet.executeUpdate();
                    
                    // Cập nhật tồn kho
                    pstmtStock.setInt(1, ct.getSoLuong());
                    pstmtStock.setInt(2, ct.getMsp());
                    pstmtStock.executeUpdate();
                }
            }
            
            conn.commit(); // Commit transaction
            return true;
            
        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback(); // Rollback nếu có lỗi
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            e.printStackTrace();
            return false;
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }
    
    // Lấy mã phiếu nhập tiếp theo (tự tăng)
    public int getNextMaPhieuNhap() {
        String sql = "SELECT ISNULL(MAX(maphieu), 0) + 1 AS next_ma FROM phieucungcap";
        
        try (Connection conn = Connect.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            if (rs.next()) {
                return rs.getInt("next_ma");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 1;
    }
    
    // Lấy phiếu nhập theo mã
    public PhieuNhap getPhieuNhapById(int maPhieuNhap) {
        String sql = "SELECT * FROM phieucungcap WHERE maphieu = ?";
        
        try (Connection conn = Connect.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, maPhieuNhap);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return new PhieuNhap(
                    rs.getInt("maphieu"),
                    rs.getInt("manv"),
                    rs.getInt("mancc"),
                    rs.getTimestamp("ngay_lap"),
                    rs.getString("trang_thai")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
