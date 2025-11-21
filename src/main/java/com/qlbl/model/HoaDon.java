package com.qlbl.model;

import java.sql.Timestamp;

public class HoaDon {
    private int mahd;
    private int manv; 
    private int makh; 
    private Timestamp tgianTao;
    private float tongTien;
    private float tongThanhToan;
    private String trangThai;

    // Constructor đầy đủ
    public HoaDon(int mahd, int manv, int makh, Timestamp tgianTao,
                  float tongTien, float tongThanhToan, String trangThai) {
        this.mahd = mahd;
        this.manv = manv;
        this.makh = makh;
        this.tgianTao = tgianTao;
        this.tongTien = tongTien;
        this.tongThanhToan = tongThanhToan;
        this.trangThai = trangThai;
    }

    // Constructor cho INSERT (không cần mã hóa đơn)
    public HoaDon(int manv, int makh, float tongTien, float tongThanhToan, String trangThai) {
        this.manv = manv;
        this.makh = makh;
        this.tongTien = tongTien;
        this.tongThanhToan = tongThanhToan;
        this.trangThai = trangThai;
    }

    // GETTERS
    public int getMahd() { return mahd; }
    public int getManv() { return manv; }
    public int getMakh() { return makh; }
    public Timestamp getTgianTao() { return tgianTao; }
    public float getTongTien() { return tongTien; }
    public float getTongThanhToan() { return tongThanhToan; }
    public String getTrangThai() { return trangThai; }

    // SETTERS
    public void setMahd(int mahd) { this.mahd = mahd; }
    public void setManv(int manv) { this.manv = manv; }
    public void setMakh(int makh) { this.makh = makh; }
    public void setTgianTao(Timestamp tgianTao) { this.tgianTao = tgianTao; }
    public void setTongTien(float tongTien) { this.tongTien = tongTien; }
    public void setTongThanhToan(float tongThanhToan) { this.tongThanhToan = tongThanhToan; }
    public void setTrangThai(String trangThai) { this.trangThai = trangThai; }
}
