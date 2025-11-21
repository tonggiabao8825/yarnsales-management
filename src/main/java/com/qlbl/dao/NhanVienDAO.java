package com.qlbl.dao;

import com.qlbl.model.NhanVien;
import Database.Connect;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class NhanVienDAO {

    // SQL JOIN để lấy dữ liệu từ cả hai bảng nguoidung và nhanvien
    private final String SELECT_ALL_EMPLOYEES_SQL =
        "SELECT nv.manv, nd.id, nd.ten, nd.email, nd.sdt, nd.chuc_vu, nv.luong " +
        "FROM nhanvien nv JOIN nguoidung nd ON nv.id = nd.id";

    /**
     * Lấy danh sách toàn bộ nhân viên (JOIN từ nhanvien và nguoidung).
     * @return Danh sách các đối tượng NhanVien.
     */
    public List<NhanVien> getAllEmployees() {
        List<NhanVien> list = new ArrayList<>();

        try (Connection conn = Connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_ALL_EMPLOYEES_SQL);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new NhanVien(
                    rs.getInt("manv"),
                    rs.getInt("id"),
                    rs.getString("ten"),
                    rs.getString("email"),
                    rs.getString("sdt"),
                    rs.getString("chuc_vu"),
                    rs.getFloat("luong")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    public boolean updateEmployee(NhanVien nv) {
    String sqlNguoiDung = "UPDATE nguoidung SET ten=?, email=?, chuc_vu=? WHERE id=?";
    String sqlNhanVien  = "UPDATE nhanvien SET luong=? WHERE manv=?";

    try (Connection conn = Connect.getConnection()) {
        conn.setAutoCommit(false);

        // Cập nhật bảng nguoidung
        try (PreparedStatement ps1 = conn.prepareStatement(sqlNguoiDung)) {
            ps1.setString(1, nv.getTen());
            ps1.setString(2, nv.getEmail());
            ps1.setString(3, nv.getChucVu());
            ps1.setInt(4, nv.getId());
            ps1.executeUpdate();
        }

        // Cập nhật bảng nhanvien
        try (PreparedStatement ps2 = conn.prepareStatement(sqlNhanVien)) {
            ps2.setFloat(1, nv.getLuong());
            ps2.setInt(2, nv.getManv());
            ps2.executeUpdate();
        }

        conn.commit();
        return true;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}

    public boolean deleteEmployee(int manv, int id) {
    String sqlNV = "DELETE FROM nhanvien WHERE manv=?";
    String sqlND = "DELETE FROM nguoidung WHERE id=?";

    try (Connection conn = Connect.getConnection()) {
        conn.setAutoCommit(false);

        // Xóa bảng nhanvien
        try (PreparedStatement ps1 = conn.prepareStatement(sqlNV)) {
            ps1.setInt(1, manv);
            ps1.executeUpdate();
        }

        // Xóa bảng nguoidung
        try (PreparedStatement ps2 = conn.prepareStatement(sqlND)) {
            ps2.setInt(1, id);
            ps2.executeUpdate();
        }

        conn.commit();
        return true;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}
    public int insertUser(String ten, String email, String matKhau, String chucVu, String sdt) {
    String hashedPassword = hashPassword(matKhau);

    String sql = "INSERT INTO nguoidung (ten, email, mat_khau, chuc_vu, sdt, dang_ky) " +
                 "VALUES (?, ?, ?, ?, ?, GETDATE())";

    try (Connection conn = Connect.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

        stmt.setString(1, ten);
        stmt.setString(2, email);
        stmt.setString(3, hashedPassword); // <--- Mã hóa tại đây
        stmt.setString(4, chucVu);
        stmt.setString(5, sdt);

        stmt.executeUpdate();

        ResultSet rs = stmt.getGeneratedKeys();
        if (rs.next()) {
            return rs.getInt(1);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
    return -1;
}

     public boolean insertNhanVien(int userId, float luong) {

        String sql = "INSERT INTO nhanvien (id, luong) VALUES (?, ?)";

        try (Connection conn = Connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setFloat(2, luong);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
     private String hashPassword(String password) {
    try {
        java.security.MessageDigest md = java.security.MessageDigest.getInstance("SHA-256");
        byte[] hash = md.digest(password.getBytes("UTF-8"));
        
        StringBuilder hexString = new StringBuilder();
        for (byte b : hash) {
            String hex = Integer.toHexString(0xff & b);
            if (hex.length() == 1) hexString.append('0');
            hexString.append(hex);
        }
        return hexString.toString();
    } catch (Exception ex) {
        throw new RuntimeException(ex);
    }
}

}

