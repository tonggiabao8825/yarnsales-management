package com.qlbl.dao;

import com.qlbl.model.KhachHang;
import Database.Connect; 
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class KhachHangDAO {
    //sql command 
    private final String SELECT_ALL_CUSTOMER_SQL =
            "SELECT kh.makh, kh.ten, kh.dia_chi, kh.sdt FROM khachhang kh";
    // SQL: Tìm KH theo Mã KH (hoặc SĐT)
    public List<KhachHang> getAllCustomer(){
        List<KhachHang> list = new ArrayList<>();
        try{
            Connection conn = Connect.getConnection();
            PreparedStatement ps = conn.prepareStatement(SELECT_ALL_CUSTOMER_SQL);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                list.add(new KhachHang(
                    rs.getInt("makh"),
                    rs.getString("ten"),
                    rs.getString("dia_chi"),
                    rs.getString("sdt")

                ));
            }
        }catch (Exception r){
            r.printStackTrace();;
        }return list;
    }
    private final String SELECT_BY_ID_OR_PHONE = 
        "SELECT makh, ten, dia_chi, sdt FROM khachhang WHERE makh = ? OR sdt = ?";
    private final String INSERT_SQL = 
        "INSERT INTO khachhang (ten, dia_chi, sdt) VALUES (?, ?, ?)";
    public KhachHang getCustomerByCode(String code) {
        KhachHang kh = null;
        try (Connection conn = Connect.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(SELECT_BY_ID_OR_PHONE)) {

            // Cố gắng parse Mã Khách hàng thành số (ID)
            int makh = -1;
            try {
                makh = Integer.parseInt(code);
            } catch (NumberFormatException ignored) {
                // Nếu không phải số, thì đó là SĐT.
            }
            
            // Set tham số cho cả makh và sdt
            pstmt.setInt(1, makh);      // Tham số cho WHERE makh = ?
            pstmt.setString(2, code);   // Tham số cho WHERE sdt = ?

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    kh = new KhachHang(
                        rs.getInt("makh"),
                        rs.getString("ten"),
                        rs.getString("dia_chi"),
                        rs.getString("sdt")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return kh;
    }
    public int insertCustomer(KhachHang kh) {
    int makh = -1;

    try (Connection conn = Connect.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(INSERT_SQL, Statement.RETURN_GENERATED_KEYS)) {

        pstmt.setString(1, kh.getTen());
        pstmt.setString(2, kh.getDiaChi());
        pstmt.setString(3, kh.getSdt());

        int affectedRows = pstmt.executeUpdate();

        if (affectedRows > 0) {
            try (ResultSet rs = pstmt.getGeneratedKeys()) {
                if (rs.next()) {
                    makh = rs.getInt(1);
                }
            }
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return makh;
}

    private final String UPDATE_SQL = 
        "UPDATE khachhang SET ten = ?, diaChi = ?, sdt = ? WHERE makh = ?";
    
    public boolean updateCustomer(KhachHang kh) {
        try (Connection conn = Connect.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(UPDATE_SQL)) {
            
            pstmt.setString(1, kh.getTen());
            pstmt.setString(2, kh.getDiaChi());
            pstmt.setString(3, kh.getSdt());
            pstmt.setInt(4, kh.getMakh());
            
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    private final String DELETE_SQL = "DELETE FROM khachhang WHERE makh = ?";
    
    public boolean deleteCustomer(int makh) {
        try (Connection conn = Connect.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(DELETE_SQL)) {
            
            pstmt.setInt(1, makh);
            
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}