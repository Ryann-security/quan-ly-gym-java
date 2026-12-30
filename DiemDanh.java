package com.mycompany.quanlygym.view;

import java.sql.Timestamp;

public class DiemDanh {

    private int maDiemDanh;
    private int maHoiVien;
    private String tenHoiVien;
    private Integer maLichTap; // Co the null
    private Timestamp thoiGianDiemDanh;
    private String trangThai;
    private String ghiChu;

    public DiemDanh() {
    }

    public DiemDanh(int maDiemDanh, int maHoiVien, String tenHoiVien,
            Integer maLichTap, Timestamp thoiGianDiemDanh,
            String trangThai, String ghiChu) {
        this.maDiemDanh = maDiemDanh;
        this.maHoiVien = maHoiVien;
        this.tenHoiVien = tenHoiVien;
        this.maLichTap = maLichTap;
        this.thoiGianDiemDanh = thoiGianDiemDanh;
        this.trangThai = trangThai;
        this.ghiChu = ghiChu;
    }

    public int getMaDiemDanh() {
        return maDiemDanh;
    }

    public void setMaDiemDanh(int maDiemDanh) {
        this.maDiemDanh = maDiemDanh;
    }

    public int getMaHoiVien() {
        return maHoiVien;
    }

    public void setMaHoiVien(int maHoiVien) {
        this.maHoiVien = maHoiVien;
    }

    public String getTenHoiVien() {
        return tenHoiVien;
    }

    public void setTenHoiVien(String tenHoiVien) {
        this.tenHoiVien = tenHoiVien;
    }

    public Integer getMaLichTap() {
        return maLichTap;
    }

    public void setMaLichTap(Integer maLichTap) {
        this.maLichTap = maLichTap;
    }

    public Timestamp getThoiGianDiemDanh() {
        return thoiGianDiemDanh;
    }

    public void setThoiGianDiemDanh(Timestamp thoiGianDiemDanh) {
        this.thoiGianDiemDanh = thoiGianDiemDanh;
    }

    public String getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }

    public String getGhiChu() {
        return ghiChu;
    }

    public void setGhiChu(String ghiChu) {
        this.ghiChu = ghiChu;
    }
}
