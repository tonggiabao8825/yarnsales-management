/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.qlbl.dao;

import Database.Connect;
import com.qlbl.model.SanPham;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Admin
 */
public class SanPhamDAO {
    public void updateStock(Connection conn, int msp, int soLuongThayDoi) throws SQLException {
    // soLuongThayDoi sẽ là số âm khi bán hàng (trừ tồn kho)
    String UPDATE_STOCK_SQL = "UPDATE sanpham SET so_luong_ton = so_luong_ton + ? WHERE msp = ?";
    
    try (PreparedStatement pstmt = conn.prepareStatement(UPDATE_STOCK_SQL)) {
        pstmt.setInt(1, soLuongThayDoi); 
        pstmt.setInt(2, msp);
        pstmt.executeUpdate();
    }
}
    private Connect cn = new Connect();

    public List<SanPham> getAllProducts() {
        List<SanPham> list = new ArrayList<>();

        String sql = "SELECT msp, ten_sp, mo_ta, gia, so_luong_ton FROM sanpham";

        try (Connection conn = Connect.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                SanPham sp = new SanPham(
                    rs.getInt("msp"),
                    rs.getString("ten_sp"),
                    rs.getString("mo_ta"),
                    rs.getFloat("gia"),
                    rs.getInt("so_luong_ton")
);

                list.add(sp);
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        return list;
    }
    
    public SanPham getProductById(int msp) {
    String sql = "SELECT msp, ten_sp, mo_ta, gia, so_luong_ton  FROM sanpham WHERE msp = ?";
              

    try (Connection conn = Connect.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setInt(1, msp);

        try (ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) {
                return new SanPham(
                    rs.getInt("msp"),
                    rs.getString("ten_sp"),
                    rs.getString("mo_ta"),
                    rs.getFloat("gia"),
                    rs.getInt("so_luong_ton")
                );
            }
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return null;
}
    
    // Insert new product
    public boolean insertProduct(SanPham sp) {
        String sql = "INSERT INTO sanpham (ten_sp, mo_ta, gia, so_luong_ton) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = Connect.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, sp.getTenSp());
            pstmt.setString(2, sp.getMoTa());
            pstmt.setFloat(3, sp.getGia());
            pstmt.setInt(4, sp.getSoLuongTon());
            
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean updateProduct(SanPham sp) {
        String sql = "UPDATE sanpham SET ten_sp = ?, mo_ta = ?, gia = ?, so_luong_ton = ? WHERE msp = ?";
        
        try (Connection conn = Connect.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, sp.getTenSp());
            pstmt.setString(2, sp.getMoTa());
            pstmt.setFloat(3, sp.getGia());
            pstmt.setInt(4, sp.getSoLuongTon());
            pstmt.setInt(5, sp.getMsp());
            
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean deleteProduct(int msp) {
        String sql = "DELETE FROM sanpham WHERE msp = ?";
        
        try (Connection conn = Connect.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, msp);
            
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
}
