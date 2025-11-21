package com.qlbl.dao;

import com.qlbl.model.NguoiDung;
import Database.Connect;
import com.qlbl.util.PasswordUtil; // Cần lớp này để Hash

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class NguoiDungDAO {
    private final String SELECT_USER_SQL = 
    "SELECT id, ten, email, sdt, chuc_vu, TRIM(mat_khau) AS mat_khau " +
    "FROM nguoidung WHERE email = ?";

    public NguoiDung login(String email, String plainPassword) {
    NguoiDung user = null;

    try (Connection conn = Connect.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(SELECT_USER_SQL)) {

        pstmt.setString(1, email);

        try (ResultSet rs = pstmt.executeQuery()) {
            if (rs.next()) {

                // Lấy dữ liệu từ DB
                int id = rs.getInt("id");
                String ten = rs.getString("ten");
                String retrievedEmail = rs.getString("email");
                String retrievedSdt = rs.getString("sdt");
                String chucVu = rs.getString("chuc_vu");
                String hashedPasswordFromDB = rs.getString("mat_khau");

                // Hash mật khẩu user nhập
                String enteredPasswordHash = PasswordUtil.hashPassword(plainPassword);

                // So sánh hash
                if (hashedPasswordFromDB != null && hashedPasswordFromDB.equals(enteredPasswordHash)) {
                    user = new NguoiDung(id, ten, retrievedEmail, retrievedSdt, chucVu, hashedPasswordFromDB);
                }
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }

    return user;
}
    public boolean updatePassword(int userId, String newHashedPassword) {
    String sql = "UPDATE nguoidung SET mat_khau = ? WHERE id = ?";

    try (Connection conn = Connect.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, newHashedPassword);
        stmt.setInt(2, userId);

        return stmt.executeUpdate() > 0; // true = cập nhật thành công

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}
}