package com.qlbl.service;

import com.qlbl.model.HoaDon;
import com.qlbl.model.ChiTietHoaDon;
import Database.Connect; // Sử dụng lớp kết nối của em
// Cần tạo các DAO tương ứng
import com.qlbl.dao.HoaDonDAO; 
import com.qlbl.dao.ChiTietHoaDonDAO; 
import com.qlbl.dao.SanPhamDAO; 

import java.sql.Connection;
import java.util.List;

public class OrderService {
    
    // Khai báo các DAO cần thiết (phụ thuộc vào Người 2/chính em)
    private HoaDonDAO hoaDonDAO = new HoaDonDAO();
    private ChiTietHoaDonDAO chiTietHoaDonDAO = new ChiTietHoaDonDAO();
    private SanPhamDAO sanPhamDAO = new SanPhamDAO(); // Cần để trừ tồn kho

    // Hàm thực hiện toàn bộ Transaction
    public boolean createNewOrder(HoaDon hoaDon, List<ChiTietHoaDon> chiTietList) {
        Connection conn = null;
        boolean success = false;
        
        try {
            conn = Connect.getConnection(); // Lấy kết nối
            conn.setAutoCommit(false); // BẮT ĐẦU TRANSACTION!

            // 1. INSERT Hoa Don và lấy ID vừa tạo
            int mahd = hoaDonDAO.insertHoaDon(conn, hoaDon);
            
            if (mahd > 0) {
                // 2. Duyệt qua danh sách chi tiết và INSERT từng mục
                for (ChiTietHoaDon cthd : chiTietList) {
                    cthd.setMahd(mahd); // Gán ID HĐ vừa tạo
                    
                    // 2a. INSERT Chi Tiết Hóa Đơn
                    chiTietHoaDonDAO.insertChiTiet(conn, cthd);
                    
                    // 2b. CẬP NHẬT TRỪ TỒN KHO (Logic quan trọng)
                    sanPhamDAO.updateStock(conn, cthd.getMsp(), -cthd.getSoLuong()); 
                }
                
                conn.commit(); // THÀNH CÔNG: Ghi nhận tất cả các thao tác
                success = true;
            } else {
                conn.rollback(); // THẤT BẠI: Hủy tất cả
            }
            
        } catch (Exception e) {
            try {
                if (conn != null) conn.rollback(); // LỖI: Hủy tất cả
            } catch (Exception rollbackEx) {
                rollbackEx.printStackTrace();
            }
            e.printStackTrace();
        } finally {
            try {
                if (conn != null) conn.setAutoCommit(true);
                if (conn != null) conn.close(); // Đóng kết nối
            } catch (Exception closeEx) {
                closeEx.printStackTrace();
            }
        }
        return success;
    }
}