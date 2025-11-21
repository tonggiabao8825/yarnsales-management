package com.qlbl.dao;

import Database.Connect;
import com.qlbl.model.NhaCungCap;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class NhaCungCapDAO {
    
    // Lấy tất cả nhà cung cấp
    public List<NhaCungCap> getAllProviders() {
        List<NhaCungCap> list = new ArrayList<>();
        String sql = "SELECT * FROM nhacungcap";
        
        try (Connection conn = Connect.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                NhaCungCap ncc = new NhaCungCap(
                    rs.getInt("mancc"),
                    rs.getString("ten_ncc"),
                    rs.getString("sdt"),
                    rs.getString("dia_chi")
                );
                list.add(ncc);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    
    // Lấy nhà cung cấp theo mã
    public NhaCungCap getProviderById(int maNCC) {
        String sql = "SELECT * FROM nhacungcap WHERE mancc = ?";
        
        try (Connection conn = Connect.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, maNCC);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return new NhaCungCap(
                    rs.getInt("mancc"),
                    rs.getString("ten_ncc"),
                    rs.getString("sdt"),
                    rs.getString("dia_chi")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    // Thêm nhà cung cấp mới
    public boolean insertProvider(NhaCungCap ncc) {
        String sql = "INSERT INTO nhacungcap (ten_ncc, sdt, dia_chi) VALUES (?, ?, ?)";
        
        try (Connection conn = Connect.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, ncc.getTenNCC());
            pstmt.setString(2, ncc.getSdt());
            pstmt.setString(3, ncc.getDiaChi());
            
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Cập nhật nhà cung cấp
    public boolean updateProvider(NhaCungCap ncc) {
        String sql = "UPDATE nhacungcap SET ten_ncc = ?, sdt = ?, dia_chi = ? WHERE mancc = ?";
        
        try (Connection conn = Connect.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, ncc.getTenNCC());
            pstmt.setString(2, ncc.getSdt());
            pstmt.setString(3, ncc.getDiaChi());
            pstmt.setInt(4, ncc.getMancc());
            
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Xóa nhà cung cấp
    public boolean deleteProvider(int maNCC) {
        String sql = "DELETE FROM nhacungcap WHERE mancc = ?";
        
        try (Connection conn = Connect.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, maNCC);
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
