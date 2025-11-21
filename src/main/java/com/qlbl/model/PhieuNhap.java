package com.qlbl.model;

import java.sql.Timestamp;

// Model cho bảng phieucungcap (header only)
public class PhieuNhap {
    private int maphieu;
    private int manv;  // mã nhân viên
    private int mancc;
    private Timestamp ngayLap;
    private String trangThai;

    // Constructor đầy đủ
    public PhieuNhap(int maphieu, int manv, int mancc, Timestamp ngayLap, String trangThai) {
        this.maphieu = maphieu;
        this.manv = manv;
        this.mancc = mancc;
        this.ngayLap = ngayLap;
        this.trangThai = trangThai;
    }

    // Constructor cho insert (không cần mã phiếu vì auto increment)
    public PhieuNhap(int manv, int mancc, String trangThai) {
        this.manv = manv;
        this.mancc = mancc;
        this.trangThai = trangThai;
    }

    // Getters
    public int getMaphieu() {
        return maphieu;
    }
    
    public int getMaPhieuNhap() {
        return maphieu;
    }

    public int getManv() {
        return manv;
    }

    public int getMancc() {
        return mancc;
    }
    
    public int getMaNCC() {
        return mancc;
    }

    public Timestamp getNgayLap() {
        return ngayLap;
    }
    
    public Timestamp getThoiGian() {
        return ngayLap;
    }

    public String getTrangThai() {
        return trangThai;
    }

    // Setters
    public void setMaphieu(int maphieu) {
        this.maphieu = maphieu;
    }
    
    public void setMaPhieuNhap(int maPhieuNhap) {
        this.maphieu = maPhieuNhap;
    }

    public void setManv(int manv) {
        this.manv = manv;
    }

    public void setMancc(int mancc) {
        this.mancc = mancc;
    }
    
    public void setMaNCC(int maNCC) {
        this.mancc = maNCC;
    }

    public void setNgayLap(Timestamp ngayLap) {
        this.ngayLap = ngayLap;
    }
    
    public void setThoiGian(Timestamp thoiGian) {
        this.ngayLap = thoiGian;
    }

    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }
}
