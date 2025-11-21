package com.qlbl.dao;

import com.qlbl.model.ChiTietHoaDon;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ChiTietHoaDonDAO {
    
    // Sử dụng mahd đã được gán vào đối tượng ChiTietHoaDon
    private final String INSERT_SQL = 
        "INSERT INTO chitiethoadon (mahd, msp, so_luong, don_gia, thanh_tien) VALUES (?, ?, ?, ?, ?)";

    public void insertChiTiet(Connection conn, ChiTietHoaDon cthd) throws SQLException {
        try (PreparedStatement pstmt = conn.prepareStatement(INSERT_SQL)) {
            pstmt.setInt(1, cthd.getMahd());
            pstmt.setInt(2, cthd.getMsp());
            pstmt.setInt(3, cthd.getSoLuong());
            pstmt.setFloat(4, cthd.getDonGia());
            pstmt.setFloat(5, cthd.getThanhTien());           
            pstmt.executeUpdate();
        }
    }
}