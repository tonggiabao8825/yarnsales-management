package com.qlbl.model;

public class SanPham {
    
    // Thuộc tính ánh xạ bảng SQL
    private int msp;
    private String tenSp;
    private String moTa;
    private float gia;
    private int soLuongTon;
    
    // Thuộc tính bổ sung cho việc quản lý (nếu có, ví dụ: mã danh mục)
    // private int categoryId;

    // 1. CONSTRUCTOR ĐẦY ĐỦ (Dùng khi lấy dữ liệu từ DB ra)
    public SanPham(int msp, String tenSp, String moTa, float gia, int soLuongTon) {
        this.msp = msp;
        this.tenSp = tenSp;
        this.moTa = moTa;
        this.gia = gia;
        this.soLuongTon = soLuongTon;
    }

    // 2. CONSTRUCTOR CHO INSERT (Không cần msp vì nó TỰ ĐỘNG TĂNG)
    public SanPham(String tenSp, String moTa, float gia, int soLuongTon) {
        this.tenSp = tenSp;
        this.moTa = moTa;
        this.gia = gia;
        this.soLuongTon = soLuongTon;
    }

    // **********************************************
    // GETTERS (Cần thiết cho DAO và Form lập Hóa Đơn)
    // **********************************************
    
    public int getMsp() {
        return msp;
    }

    public String getTenSp() {
        return tenSp;
    }

    public String getMoTa() {
        return moTa;
    }

    public float getGia() {
        return gia;
    }

    public int getSoLuongTon() {
        return soLuongTon;
    }
    
    // **********************************************
    // SETTERS (Cần thiết cho CRUD và UPDATE TỒN KHO)
    // **********************************************

    public void setMsp(int msp) {
        this.msp = msp;
    }

    public void setTenSp(String tenSp) {
        this.tenSp = tenSp;
    }

    public void setMoTa(String moTa) {
        this.moTa = moTa;
    }

    public void setGia(float gia) {
        this.gia = gia;
    }

    public void setSoLuongTon(int soLuongTon) {
        this.soLuongTon = soLuongTon;
    }
}