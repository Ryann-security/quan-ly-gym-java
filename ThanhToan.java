package com.mycompany.quanlygym.view;

import java.math.BigDecimal;
import java.sql.Timestamp;

/**
 * Model anh xa bang dbo.ThanhToan.
 */
public class ThanhToan {

    private int maThanhToan;
    private int maHoaDon;
    private Timestamp ngayThanhToan;
    private BigDecimal soTien;
    private String phuongThuc;
    private String trangThai;

    public ThanhToan() {
    }

    public ThanhToan(int maThanhToan, int maHoaDon, Timestamp ngayThanhToan,
                     BigDecimal soTien, String phuongThuc, String trangThai) {
        this.maThanhToan = maThanhToan;
        this.maHoaDon = maHoaDon;
        this.ngayThanhToan = ngayThanhToan;
        this.soTien = soTien == null ? BigDecimal.ZERO : soTien;
        this.phuongThuc = phuongThuc == null ? "" : phuongThuc;
        this.trangThai = trangThai == null ? "" : trangThai;
    }

    public int getMaThanhToan() {
        return maThanhToan;
    }

    public void setMaThanhToan(int maThanhToan) {
        this.maThanhToan = maThanhToan;
    }

    public String getMaThanhToanHienThi() {
        if (maThanhToan < 1000) {
            return String.format("TT%03d", maThanhToan);
        }
        return "TT" + maThanhToan;
    }

    public int getMaHoaDon() {
        return maHoaDon;
    }

    public void setMaHoaDon(int maHoaDon) {
        this.maHoaDon = maHoaDon;
    }

    public Timestamp getNgayThanhToan() {
        return ngayThanhToan;
    }

    public void setNgayThanhToan(Timestamp ngayThanhToan) {
        this.ngayThanhToan = ngayThanhToan;
    }

    public BigDecimal getSoTien() {
        return soTien == null ? BigDecimal.ZERO : soTien;
    }

    public void setSoTien(BigDecimal soTien) {
        this.soTien = soTien == null ? BigDecimal.ZERO : soTien;
    }

    public String getPhuongThuc() {
        return phuongThuc == null ? "" : phuongThuc;
    }

    public void setPhuongThuc(String phuongThuc) {
        this.phuongThuc = phuongThuc == null ? "" : phuongThuc;
    }

    public String getTrangThai() {
        return trangThai == null ? "" : trangThai;
    }

    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai == null ? "" : trangThai;
    }
}
