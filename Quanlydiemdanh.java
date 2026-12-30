package com.mycompany.quanlygym.view;

import com.mycompany.quanlygym.view.DiemDanhFrame;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Quanlydiemdanh {

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }
        SwingUtilities.invokeLater(() -> {
            DiemDanhFrame frame = new DiemDanhFrame("Trần Thị Bình", "Admin");
            frame.setVisible(true);
        });
    }
}
