package com.qlbl.model;

import java.util.Date;

public class Vanchuyen {
    
    // Thuộc tính ánh xạ bảng SQL
    private int madvc;
    private int mahd;
    private String tenDv;
    private float giaGiao;
    private String trangThai;
    private Date ngayGiao; // Sử dụng java.util.Date

    // 1. CONSTRUCTOR MẶC ĐỊNH (Cần thiết cho new Vanchuyen())
    public Vanchuyen() {
        // Constructor rỗng
    }

    // 2. CONSTRUCTOR ĐẦY ĐỦ (Dùng khi lấy dữ liệu từ DB ra)
    public Vanchuyen(int madvc, int mahd, String tenDv, float giaGiao, String trangThai, Date ngayGiao) {
        this.madvc = madvc;
        this.mahd = mahd;
        this.tenDv = tenDv;
        this.giaGiao = giaGiao;
        this.trangThai = trangThai;
        this.ngayGiao = ngayGiao;
    }

    // **********************************************
    // GETTERS
    // **********************************************
    
    public int getMadvc() {
        return madvc;
    }

    public int getMahd() {
        return mahd;
    }

    public String getTenDv() {
        return tenDv;
    }

    public float getGiaGiao() {
        return giaGiao;
    }

    public String getTrangThai() {
        return trangThai;
    }

    public Date getNgayGiao() {
        return ngayGiao;
    }

    // **********************************************
    // SETTERS
    // **********************************************
    
    public void setMadvc(int madvc) {
        this.madvc = madvc;
    }

    public void setMahd(int mahd) {
        this.mahd = mahd;
    }

    public void setTenDv(String tenDv) {
        this.tenDv = tenDv;
    }

    public void setGiaGiao(float giaGiao) {
        this.giaGiao = giaGiao;
    }

    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }

    public void setNgayGiao(Date ngayGiao) {
        this.ngayGiao = ngayGiao;
    }
}