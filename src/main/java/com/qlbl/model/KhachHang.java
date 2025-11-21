package com.qlbl.model;

public class KhachHang {
    private int makh;
    private String ten;
    private String diaChi;
    private String sdt;
    
    // Constructor Đầy đủ
    public KhachHang(int makh, String ten, String diaChi, String sdt) {
        this.makh = makh;
        this.ten = ten;
        this.diaChi = diaChi;
        this.sdt = sdt;
    }

    // Constructor cho INSERT (tạo mới)
    public KhachHang(String ten, String diaChi, String sdt) {
        this.ten = ten;
        this.diaChi = diaChi;
        this.sdt = sdt;
    }
    public String getSdt() {
        return sdt;
    }
    
    public String getTen() {
        return ten;
    }
    
    public String getDiaChi() {
        return diaChi;
    }

    public int getMakh() { return makh; }
    public void setMakh(int makh) {
        this.makh = makh;
    }
}
    