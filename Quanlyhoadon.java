package com.mycompany.quanlygym.view;

import com.mycompany.quanlygym.view.HoaDonFrame;
import java.awt.EventQueue;
import javax.swing.UIManager;

/**
 * Diem khoi chay module Quan ly Hoa don va Thanh toan.
 */
public class Quanlyhoadon {

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }

        EventQueue.invokeLater(() -> {
            HoaDonFrame frame = new HoaDonFrame();
            frame.setVisible(true);
        });
    }
}
