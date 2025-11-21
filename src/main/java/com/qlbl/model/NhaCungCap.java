package com.qlbl.model;

public class NhaCungCap {
    private int mancc;  // Khớp với tên cột trong DB
    private String tenNCC;
    private String sdt;  // Khớp với tên cột trong DB
    private String diaChi;

    // Constructor đầy đủ
    public NhaCungCap(int mancc, String tenNCC, String sdt, String diaChi) {
        this.mancc = mancc;
        this.tenNCC = tenNCC;
        this.sdt = sdt;
        this.diaChi = diaChi;
    }

    // Constructor cho insert (không cần mã vì auto increment)
    public NhaCungCap(String tenNCC, String sdt, String diaChi) {
        this.tenNCC = tenNCC;
        this.sdt = sdt;
        this.diaChi = diaChi;
    }

    // Getters
    public int getMancc() {
        return mancc;
    }
    
    // Giữ method cũ cho compatibility
    public int getMaNCC() {
        return mancc;
    }

    public String getTenNCC() {
        return tenNCC;
    }

    public String getSdt() {
        return sdt;
    }
    
    // Giữ method cũ cho compatibility
    public String getSoDienThoai() {
        return sdt;
    }

    public String getDiaChi() {
        return diaChi;
    }

    // Setters
    public void setMancc(int mancc) {
        this.mancc = mancc;
    }
    
    public void setMaNCC(int maNCC) {
        this.mancc = maNCC;
    }

    public void setTenNCC(String tenNCC) {
        this.tenNCC = tenNCC;
    }

    public void setSdt(String sdt) {
        this.sdt = sdt;
    }
    
    public void setSoDienThoai(String soDienThoai) {
        this.sdt = soDienThoai;
    }

    public void setDiaChi(String diaChi) {
        this.diaChi = diaChi;
    }

    @Override
    public String toString() {
        return tenNCC; // Để hiển thị trong ComboBox
    }
}
