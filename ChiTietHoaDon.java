package com.mycompany.quanlygym.view;

import java.math.BigDecimal;

/**
 * Model anh xa bang dbo.ChiTietHoaDon.
 */
public class ChiTietHoaDon {

    private int maChiTiet;
    private int maHoaDon;
    private Integer maGoiTap;
    private String moTa;
    private int soLuong;
    private BigDecimal donGia;
    private BigDecimal thanhTien;

    public ChiTietHoaDon() {
    }

    public ChiTietHoaDon(int maChiTiet, int maHoaDon, Integer maGoiTap,
                         String moTa, int soLuong, BigDecimal donGia,
                         BigDecimal thanhTien) {
        this.maChiTiet = maChiTiet;
        this.maHoaDon = maHoaDon;
        this.maGoiTap = maGoiTap;
        this.moTa = moTa == null ? "" : moTa;
        this.soLuong = soLuong;
        this.donGia = donGia == null ? BigDecimal.ZERO : donGia;
        this.thanhTien = thanhTien == null ? BigDecimal.ZERO : thanhTien;
    }

    public int getMaChiTiet() {
        return maChiTiet;
    }

    public void setMaChiTiet(int maChiTiet) {
        this.maChiTiet = maChiTiet;
    }

    public String getMaChiTietHienThi() {
        if (maChiTiet < 1000) {
            return String.format("CT%03d", maChiTiet);
        }
        return "CT" + maChiTiet;
    }

    public int getMaHoaDon() {
        return maHoaDon;
    }

    public void setMaHoaDon(int maHoaDon) {
        this.maHoaDon = maHoaDon;
    }

    public Integer getMaGoiTap() {
        return maGoiTap;
    }

    public void setMaGoiTap(Integer maGoiTap) {
        this.maGoiTap = maGoiTap;
    }

    public String getMoTa() {
        return moTa == null ? "" : moTa;
    }

    public void setMoTa(String moTa) {
        this.moTa = moTa == null ? "" : moTa;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public BigDecimal getDonGia() {
        return donGia == null ? BigDecimal.ZERO : donGia;
    }

    public void setDonGia(BigDecimal donGia) {
        this.donGia = donGia == null ? BigDecimal.ZERO : donGia;
    }

    public BigDecimal getThanhTien() {
        return thanhTien == null ? BigDecimal.ZERO : thanhTien;
    }

    public void setThanhTien(BigDecimal thanhTien) {
        this.thanhTien = thanhTien == null ? BigDecimal.ZERO : thanhTien;
    }
}
