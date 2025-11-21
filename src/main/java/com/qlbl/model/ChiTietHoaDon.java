package com.qlbl.model;

public class ChiTietHoaDon {
    private int mahd;
    private int msp;
    private int soLuong;
    private float donGia;
    private float thanhTien;
    
    // Constructor cho SELECT
    public ChiTietHoaDon(int mahd, int msp, int soLuong, float donGia, float thanhTien) {
        this.mahd = mahd;
        this.msp = msp;
        this.soLuong = soLuong;
        this.donGia = donGia;
        this.thanhTien = thanhTien;
    }
    public int getSoLuong() {
        return soLuong;
    }
    
    public float getThanhTien() {
        return thanhTien;
    }
    // Constructor cho INSERT (tạo mới)
    public ChiTietHoaDon(int msp, int soLuong, float donGia, float thanhTien) {
        this.msp = msp;
        this.soLuong = soLuong;
        this.donGia = donGia;
        this.thanhTien = thanhTien;
    }

    // Getters and Setters (Em cần thêm đầy đủ)
    public int getMahd() { return mahd; }
    public int getMsp() { return msp; }
    // ...

    public float getDonGia() {
        return donGia;
    }

    public void setMahd(int mahd) {
        this.mahd = mahd;
    }
    
}