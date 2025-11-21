package com.qlbl.model;

public class ChiTietPhieuCungCap {
    private int maphieu;
    private int msp;
    private int soLuong;
    private float giaNhap;
    private float tongTien;

    // Constructor đầy đủ
    public ChiTietPhieuCungCap(int maphieu, int msp, int soLuong, float giaNhap, float tongTien) {
        this.maphieu = maphieu;
        this.msp = msp;
        this.soLuong = soLuong;
        this.giaNhap = giaNhap;
        this.tongTien = tongTien;
    }

    // Constructor cho insert (không cần maphieu nếu chưa có)
    public ChiTietPhieuCungCap(int msp, int soLuong, float giaNhap, float tongTien) {
        this.msp = msp;
        this.soLuong = soLuong;
        this.giaNhap = giaNhap;
        this.tongTien = tongTien;
    }

    // Getters
    public int getMaphieu() {
        return maphieu;
    }

    public int getMsp() {
        return msp;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public float getGiaNhap() {
        return giaNhap;
    }

    public float getTongTien() {
        return tongTien;
    }

    // Setters
    public void setMaphieu(int maphieu) {
        this.maphieu = maphieu;
    }

    public void setMsp(int msp) {
        this.msp = msp;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public void setGiaNhap(float giaNhap) {
        this.giaNhap = giaNhap;
    }

    public void setTongTien(float tongTien) {
        this.tongTien = tongTien;
    }
}
