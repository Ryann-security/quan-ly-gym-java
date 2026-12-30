/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quanlygym.view;


public class NhanVienItem {
    private final int maNhanVien;
    private final String hoTen;

    public NhanVienItem(int maNhanVien, String hoTen) {
        this.maNhanVien = maNhanVien;
        this.hoTen = hoTen;
    }

    public int getMaNhanVien() {
        return maNhanVien;
    }

    @Override
    public String toString() {
        return hoTen;
    }
}
