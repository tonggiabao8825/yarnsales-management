package com.qlbl.model;

public class NhanVien {
    private int manv;
    private int id;
    private String ten;
    private String email;
    private String sdt;
    private String chucVu;
    private float luong;

    // Constructors
    public NhanVien() {
    }

    // Constructor đầy đủ (dùng khi lấy data từ DB)
    public NhanVien(int manv, int id, String ten, String email, String sdt, String chucVu, float luong) {
        this.manv = manv;
        this.id = id;
        this.ten = ten;
        this.email = email;
        this.sdt = sdt;
        this.chucVu = chucVu;
        this.luong = luong;
    }
    
    // Getters and Setters

    public int getManv() {
        return manv;
    }

    public void setManv(int manv) {
        this.manv = manv;
    }

    public float getLuong() {
        return luong;
    }

    public void setLuong(float luong) {
        this.luong = luong;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTen() {
        return ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSdt() {
        return sdt;
    }

    public void setSdt(String sdt) {
        this.sdt = sdt;
    }

    public String getChucVu() {
        return chucVu;
    }

    public void setChucVu(String chucVu) {
        this.chucVu = chucVu;
    }
    
}