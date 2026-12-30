package com.mycompany.quanlygym.view;

import java.math.BigDecimal;
import java.sql.Timestamp;

/**
 * Model anh xa bang dbo.HoaDon (kem ten hoi vien va nhan vien lap).
 */
public class HoaDon {

    private int maHoaDon;
    private int maHoiVien;
    private String tenHoiVien;
    private int maNhanVien;
    private String tenNhanVien;
    private Timestamp ngayLap;
    private BigDecimal tongTien;
    private String trangThai;
    private String ghiChu;

    public HoaDon() {
    }

    public HoaDon(int maHoaDon, int maHoiVien, String tenHoiVien,
                  int maNhanVien, String tenNhanVien, Timestamp ngayLap,
                  BigDecimal tongTien, String trangThai, String ghiChu) {
        this.maHoaDon = maHoaDon;
        this.maHoiVien = maHoiVien;
        this.tenHoiVien = tenHoiVien;
        this.maNhanVien = maNhanVien;
        this.tenNhanVien = tenNhanVien;
        this.ngayLap = ngayLap;
        this.tongTien = tongTien == null ? BigDecimal.ZERO : tongTien;
        this.trangThai = trangThai;
        this.ghiChu = ghiChu == null ? "" : ghiChu;
    }

    public int getMaHoaDon() {
        return maHoaDon;
    }

    public void setMaHoaDon(int maHoaDon) {
        this.maHoaDon = maHoaDon;
    }

    public String getMaHoaDonHienThi() {
        if (maHoaDon < 1000) {
            return String.format("HD%03d", maHoaDon);
        }
        return "HD" + maHoaDon;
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

    public int getMaNhanVien() {
        return maNhanVien;
    }

    public void setMaNhanVien(int maNhanVien) {
        this.maNhanVien = maNhanVien;
    }

    public String getTenNhanVien() {
        return tenNhanVien;
    }

    public void setTenNhanVien(String tenNhanVien) {
        this.tenNhanVien = tenNhanVien;
    }

    public Timestamp getNgayLap() {
        return ngayLap;
    }

    public void setNgayLap(Timestamp ngayLap) {
        this.ngayLap = ngayLap;
    }

    public BigDecimal getTongTien() {
        return tongTien == null ? BigDecimal.ZERO : tongTien;
    }

    public void setTongTien(BigDecimal tongTien) {
        this.tongTien = tongTien == null ? BigDecimal.ZERO : tongTien;
    }

    public String getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }

    public String getGhiChu() {
        return ghiChu == null ? "" : ghiChu;
    }

    public void setGhiChu(String ghiChu) {
        this.ghiChu = ghiChu == null ? "" : ghiChu;
    }
}
