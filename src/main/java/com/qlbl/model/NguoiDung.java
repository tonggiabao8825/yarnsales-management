package com.qlbl.model;

import java.util.Date;

public class NguoiDung {
    private int id;
    private String ten;
    private String email;
    private String sdt;
    private String chucVu;
    private String matKhau;
    private Date dangKy;
    private Date dangNhap;
    
    // Constructor 
    public NguoiDung(int id, String ten, String email, String sdt, String chucVu, String matKhau, Date dangKy, Date dangNhap) {
        this.id = id;
        this.ten = ten;
        this.email = email;
        this.sdt = sdt;
        this.chucVu = chucVu;
        this.matKhau = matKhau;
        this.dangKy = null;
        this.dangNhap = null;
    }
    
    // Constructor cho Login (chỉ cần id, ten, chucVu, matKhau)
    public NguoiDung(int id, String ten, String chucVu, String matKhau) {
        this.id = id;
        this.ten = ten;
        this.chucVu = chucVu;
        this.matKhau = matKhau;
    }
    public NguoiDung(int id, String ten, String email, String sdt, String chucVu, String matKhau) {
    this.id = id;
    this.ten = ten;
    this.email = email;
    this.sdt = sdt;
    this.chucVu = chucVu;
    this.matKhau = matKhau;
}
    
    // Getters
    public int getId() { return id; }
    public String getTen() { return ten; }
    public String getEmail() { return email; }
    public String getMatKhau() { return matKhau; }
    public String getChucVu() { return chucVu; }
    public String getSdt() {
        return sdt;
    }
    public void setMatKhau(String matKhau) {
    this.matKhau = matKhau;
}
    // Setter cho dangNhap khi đăng nhập thành công
    public void setDangNhap(Date dangNhap) { this.dangNhap = dangNhap; }
    // ... (Thêm các getters/setters còn lại)
}