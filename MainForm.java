/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.quanlygym.view;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import com.mycompany.quanlygym.connection.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author Acer
 */

public class MainForm extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(MainForm.class.getName());
    private int maTaiKhoan;
    private String vaiTro;

public MainForm(int maTaiKhoan, String vaiTro) {
    initComponents();
    this.maTaiKhoan = maTaiKhoan;
    this.vaiTro = vaiTro;
    loadTongHoiVien();
    loadTongNhanVien();
    loadTongGoiTap();
    loadTongDoanhThu();
    loadThongKeHoiVien();
    loadHoiVienMoi();

    setSize(1366, 768);
    setLocationRelativeTo(null);
}
private void loadTongHoiVien() {
    String sql = "SELECT COUNT(*) AS TongHoiVien FROM HoiVien";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        if (rs.next()) {
            lblSoHoiVien.setText(
                String.valueOf(rs.getInt("TongHoiVien"))
            );
        }

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this,
                "Lỗi tải tổng hội viên: " + e.getMessage());
    }
}
private void loadTongNhanVien() {
    String sql = "SELECT COUNT(*) AS TongNhanVien FROM NhanVien";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        if (rs.next()) {
            lblSoNhanVien.setText(
                String.valueOf(rs.getInt("TongNhanVien"))
            );
        }

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this,
                "Lỗi tải tổng nhân viên: " + e.getMessage());
    }
}
private void loadTongGoiTap() {
    String sql = "SELECT COUNT(*) AS TongGoiTap FROM GoiTap";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        if (rs.next()) {
            lblSoGoiTap.setText(
                String.valueOf(rs.getInt("TongGoiTap"))
            );
        }

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this,
                "Lỗi tải tổng gói tập: " + e.getMessage());
    }
}
private void loadTongDoanhThu() {
    String sql = "SELECT COALESCE(SUM(TongTien), 0) AS TongDoanhThu "
               + "FROM HoaDon "
               + "WHERE TrangThai = N'Đã thanh toán'";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        if (rs.next()) {
            double doanhThu = rs.getDouble("TongDoanhThu");

            java.text.DecimalFormat df =
                    new java.text.DecimalFormat("#,##0");

            lblSoDoanhThu.setText(df.format(doanhThu) + " đ");
        }

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this,
                "Lỗi tải tổng doanh thu: " + e.getMessage());
    }
}
private void loadThongKeHoiVien() {
    String sql = "SELECT TrangThai, COUNT(*) AS SoLuong "
               + "FROM HoiVien "
               + "GROUP BY TrangThai";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        int hoatDong = 0;
        int ngungHoatDong = 0;

        while (rs.next()) {
            String trangThai = rs.getString("TrangThai");
            int soLuong = rs.getInt("SoLuong");

            if ("Hoạt động".equals(trangThai)) {
                hoatDong = soLuong;
            } else if ("Ngừng hoạt động".equals(trangThai)) {
                ngungHoatDong = soLuong;
            }
        }

        lblHoiVienHoatDong.setText("Hoạt động: " + hoatDong);
        lblHoiVienNgungHoatDong.setText("Ngừng hoạt động: " + ngungHoatDong);

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this,
                "Lỗi thống kê hội viên: " + e.getMessage());
    }
}
private void loadHoiVienMoi() {
    String sql = "SELECT TOP 5 MaHoiVien, HoTen, NgayDangKy "
               + "FROM HoiVien "
               + "ORDER BY NgayDangKy DESC, MaHoiVien DESC";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        javax.swing.table.DefaultTableModel model =
                (javax.swing.table.DefaultTableModel) tblHoiVienMoi.getModel();

        model.setRowCount(0);

        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getInt("MaHoiVien"),
                rs.getString("HoTen"),
                rs.getDate("NgayDangKy")
            });
        }

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this,
                "Lỗi tải hội viên mới: " + e.getMessage());
    }
}



    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlSidebar = new javax.swing.JPanel();
        lblTieuDeGym = new javax.swing.JLabel();
        btnDangNhapDangXuat = new javax.swing.JButton();
        btnQuanLyTaiKhoan = new javax.swing.JButton();
        btnQuanLyHoiVien = new javax.swing.JButton();
        btnQuanLyNhanVien = new javax.swing.JButton();
        btnQuanLyGoiTap = new javax.swing.JButton();
        btnDangKyGiaHanGoiTap = new javax.swing.JButton();
        btnQuanLyLichTap = new javax.swing.JButton();
        btnThongKeDoanhThuHoiVien = new javax.swing.JButton();
        btnHoaDonThanhToan = new javax.swing.JButton();
        btnQuanLyDiemDanh = new javax.swing.JButton();
        pnlMainContent = new javax.swing.JPanel();
        lblTieuDeDashboard = new javax.swing.JLabel();
        lblLoiChao = new javax.swing.JLabel();
        pnlTheHoiVien = new javax.swing.JPanel();
        lblTieuDeHoiVien = new javax.swing.JLabel();
        lblSoHoiVien = new javax.swing.JLabel();
        pnlTheNhanVien = new javax.swing.JPanel();
        lblTieuDeNhanVien = new javax.swing.JLabel();
        lblSoNhanVien = new javax.swing.JLabel();
        pnlTheGoiTap = new javax.swing.JPanel();
        lblTieuDeGoiTap = new javax.swing.JLabel();
        lblSoGoiTap = new javax.swing.JLabel();
        pnlTheDoanhThu = new javax.swing.JPanel();
        lblTieuDeDoanhThu = new javax.swing.JLabel();
        lblSoDoanhThu = new javax.swing.JLabel();
        pnlThongKeTrangThaiHoiVien = new javax.swing.JPanel();
        lblTieuDeThongKeHoiVien = new javax.swing.JLabel();
        lblHoiVienHoatDong = new javax.swing.JLabel();
        lblHoiVienNgungHoatDong = new javax.swing.JLabel();
        pnlHoiVienMoi = new javax.swing.JPanel();
        lblTieuDeHoiVienMoi = new javax.swing.JLabel();
        scrHoiVienMoi = new javax.swing.JScrollPane();
        tblHoiVienMoi = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Quản Lý Phòng Gym");
        setMinimumSize(new java.awt.Dimension(1100, 650));
        setName("MainForm"); // NOI18N

        pnlSidebar.setBackground(new java.awt.Color(20, 35, 60));
        pnlSidebar.setPreferredSize(new java.awt.Dimension(250, 768));

        lblTieuDeGym.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblTieuDeGym.setForeground(new java.awt.Color(255, 255, 255));
        lblTieuDeGym.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTieuDeGym.setText("QUẢN LÝ PHÒNG GYM");

        btnDangNhapDangXuat.setBackground(new java.awt.Color(0, 51, 255));
        btnDangNhapDangXuat.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnDangNhapDangXuat.setForeground(new java.awt.Color(255, 255, 255));
        btnDangNhapDangXuat.setText("Đăng xuất");
        btnDangNhapDangXuat.addActionListener(this::btnDangNhapDangXuatActionPerformed);

        btnQuanLyTaiKhoan.setBackground(new java.awt.Color(0, 51, 255));
        btnQuanLyTaiKhoan.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnQuanLyTaiKhoan.setForeground(new java.awt.Color(255, 255, 255));
        btnQuanLyTaiKhoan.setText("Quản lý tài khoản phân quyền");
        btnQuanLyTaiKhoan.addActionListener(this::btnQuanLyTaiKhoanActionPerformed);

        btnQuanLyHoiVien.setBackground(new java.awt.Color(0, 51, 255));
        btnQuanLyHoiVien.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnQuanLyHoiVien.setForeground(new java.awt.Color(255, 255, 255));
        btnQuanLyHoiVien.setText("Quản lý hội viên");
        btnQuanLyHoiVien.addActionListener(this::btnQuanLyHoiVienActionPerformed);

        btnQuanLyNhanVien.setBackground(new java.awt.Color(0, 51, 255));
        btnQuanLyNhanVien.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnQuanLyNhanVien.setForeground(new java.awt.Color(255, 255, 255));
        btnQuanLyNhanVien.setText("Quản lý nhân viên và huấn luyện viên");
        btnQuanLyNhanVien.addActionListener(this::btnQuanLyNhanVienActionPerformed);

        btnQuanLyGoiTap.setBackground(new java.awt.Color(0, 51, 255));
        btnQuanLyGoiTap.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnQuanLyGoiTap.setForeground(new java.awt.Color(255, 255, 255));
        btnQuanLyGoiTap.setText("Quản lý gói tập");
        btnQuanLyGoiTap.addActionListener(this::btnQuanLyGoiTapActionPerformed);

        btnDangKyGiaHanGoiTap.setBackground(new java.awt.Color(0, 51, 255));
        btnDangKyGiaHanGoiTap.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnDangKyGiaHanGoiTap.setForeground(new java.awt.Color(255, 255, 255));
        btnDangKyGiaHanGoiTap.setText("Đăng ký và gia hạn gói tập");
        btnDangKyGiaHanGoiTap.addActionListener(this::btnDangKyGiaHanGoiTapActionPerformed);

        btnQuanLyLichTap.setBackground(new java.awt.Color(0, 51, 255));
        btnQuanLyLichTap.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnQuanLyLichTap.setForeground(new java.awt.Color(255, 255, 255));
        btnQuanLyLichTap.setText("Quản lý lịch tập");
        btnQuanLyLichTap.addActionListener(this::btnQuanLyLichTapActionPerformed);

        btnThongKeDoanhThuHoiVien.setBackground(new java.awt.Color(0, 51, 255));
        btnThongKeDoanhThuHoiVien.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnThongKeDoanhThuHoiVien.setForeground(new java.awt.Color(255, 255, 255));
        btnThongKeDoanhThuHoiVien.setText("Thống kê doanh thu và hội viên");

        btnHoaDonThanhToan.setBackground(new java.awt.Color(0, 51, 255));
        btnHoaDonThanhToan.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnHoaDonThanhToan.setForeground(new java.awt.Color(255, 255, 255));
        btnHoaDonThanhToan.setText("Hóa đơn và thanh toán");
        btnHoaDonThanhToan.addActionListener(this::btnHoaDonThanhToanActionPerformed);

        btnQuanLyDiemDanh.setBackground(new java.awt.Color(0, 51, 255));
        btnQuanLyDiemDanh.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnQuanLyDiemDanh.setForeground(new java.awt.Color(255, 255, 255));
        btnQuanLyDiemDanh.setText("Quản lý điểm danh");
        btnQuanLyDiemDanh.setToolTipText("");
        btnQuanLyDiemDanh.addActionListener(this::btnQuanLyDiemDanhActionPerformed);

        javax.swing.GroupLayout pnlSidebarLayout = new javax.swing.GroupLayout(pnlSidebar);
        pnlSidebar.setLayout(pnlSidebarLayout);
        pnlSidebarLayout.setHorizontalGroup(
            pnlSidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlSidebarLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(pnlSidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTieuDeGym)
                    .addGroup(pnlSidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(btnThongKeDoanhThuHoiVien, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                        .addComponent(btnHoaDonThanhToan, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnQuanLyDiemDanh, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnQuanLyLichTap, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnDangKyGiaHanGoiTap, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnQuanLyGoiTap, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnQuanLyNhanVien, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                        .addComponent(btnQuanLyHoiVien, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnQuanLyTaiKhoan, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                        .addComponent(btnDangNhapDangXuat, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap(18, Short.MAX_VALUE))
        );
        pnlSidebarLayout.setVerticalGroup(
            pnlSidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlSidebarLayout.createSequentialGroup()
                .addGap(42, 42, 42)
                .addComponent(lblTieuDeGym)
                .addGap(63, 63, 63)
                .addComponent(btnDangNhapDangXuat)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnQuanLyTaiKhoan)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnQuanLyHoiVien)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnQuanLyNhanVien)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnQuanLyGoiTap)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnDangKyGiaHanGoiTap)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnQuanLyLichTap)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnQuanLyDiemDanh)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnHoaDonThanhToan)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnThongKeDoanhThuHoiVien)
                .addContainerGap(215, Short.MAX_VALUE))
        );

        pnlMainContent.setBackground(new java.awt.Color(153, 153, 153));
        pnlMainContent.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N

        lblTieuDeDashboard.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblTieuDeDashboard.setText("TỔNG QUAN PHÒNG GYM");

        lblLoiChao.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblLoiChao.setText("Chào mừng bạn đến với hệ thống quản lý phòng Gym");

        pnlTheHoiVien.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102)));
        pnlTheHoiVien.setForeground(new java.awt.Color(255, 255, 255));
        pnlTheHoiVien.setToolTipText("");
        pnlTheHoiVien.setPreferredSize(new java.awt.Dimension(240, 130));
        pnlTheHoiVien.setRequestFocusEnabled(false);

        lblTieuDeHoiVien.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblTieuDeHoiVien.setText("TỔNG HỘI VIÊN");

        lblSoHoiVien.setFont(new java.awt.Font("Segoe UI", 1, 28)); // NOI18N
        lblSoHoiVien.setForeground(new java.awt.Color(51, 102, 255));
        lblSoHoiVien.setText("0");

        javax.swing.GroupLayout pnlTheHoiVienLayout = new javax.swing.GroupLayout(pnlTheHoiVien);
        pnlTheHoiVien.setLayout(pnlTheHoiVienLayout);
        pnlTheHoiVienLayout.setHorizontalGroup(
            pnlTheHoiVienLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTheHoiVienLayout.createSequentialGroup()
                .addGroup(pnlTheHoiVienLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlTheHoiVienLayout.createSequentialGroup()
                        .addGap(65, 65, 65)
                        .addComponent(lblTieuDeHoiVien))
                    .addGroup(pnlTheHoiVienLayout.createSequentialGroup()
                        .addGap(108, 108, 108)
                        .addComponent(lblSoHoiVien)))
                .addContainerGap(68, Short.MAX_VALUE))
        );
        pnlTheHoiVienLayout.setVerticalGroup(
            pnlTheHoiVienLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTheHoiVienLayout.createSequentialGroup()
                .addComponent(lblTieuDeHoiVien)
                .addGap(32, 32, 32)
                .addComponent(lblSoHoiVien)
                .addGap(0, 38, Short.MAX_VALUE))
        );

        pnlTheNhanVien.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102)));
        pnlTheNhanVien.setForeground(new java.awt.Color(255, 255, 255));
        pnlTheNhanVien.setToolTipText("");
        pnlTheNhanVien.setPreferredSize(new java.awt.Dimension(240, 130));
        pnlTheNhanVien.setRequestFocusEnabled(false);

        lblTieuDeNhanVien.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblTieuDeNhanVien.setText("TỔNG NHÂN VIÊN");

        lblSoNhanVien.setFont(new java.awt.Font("Segoe UI", 1, 28)); // NOI18N
        lblSoNhanVien.setForeground(new java.awt.Color(51, 102, 255));
        lblSoNhanVien.setText("0");

        javax.swing.GroupLayout pnlTheNhanVienLayout = new javax.swing.GroupLayout(pnlTheNhanVien);
        pnlTheNhanVien.setLayout(pnlTheNhanVienLayout);
        pnlTheNhanVienLayout.setHorizontalGroup(
            pnlTheNhanVienLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTheNhanVienLayout.createSequentialGroup()
                .addGap(108, 108, 108)
                .addComponent(lblSoNhanVien)
                .addContainerGap(114, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlTheNhanVienLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblTieuDeNhanVien)
                .addGap(57, 57, 57))
        );
        pnlTheNhanVienLayout.setVerticalGroup(
            pnlTheNhanVienLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTheNhanVienLayout.createSequentialGroup()
                .addComponent(lblTieuDeNhanVien)
                .addGap(32, 32, 32)
                .addComponent(lblSoNhanVien)
                .addGap(0, 38, Short.MAX_VALUE))
        );

        pnlTheGoiTap.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102)));
        pnlTheGoiTap.setForeground(new java.awt.Color(255, 255, 255));
        pnlTheGoiTap.setToolTipText("");
        pnlTheGoiTap.setPreferredSize(new java.awt.Dimension(240, 130));
        pnlTheGoiTap.setRequestFocusEnabled(false);

        lblTieuDeGoiTap.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblTieuDeGoiTap.setText("TỔNG GÓI TẬP");

        lblSoGoiTap.setFont(new java.awt.Font("Segoe UI", 1, 28)); // NOI18N
        lblSoGoiTap.setForeground(new java.awt.Color(51, 102, 255));
        lblSoGoiTap.setText("0");

        javax.swing.GroupLayout pnlTheGoiTapLayout = new javax.swing.GroupLayout(pnlTheGoiTap);
        pnlTheGoiTap.setLayout(pnlTheGoiTapLayout);
        pnlTheGoiTapLayout.setHorizontalGroup(
            pnlTheGoiTapLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTheGoiTapLayout.createSequentialGroup()
                .addGroup(pnlTheGoiTapLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlTheGoiTapLayout.createSequentialGroup()
                        .addGap(65, 65, 65)
                        .addComponent(lblTieuDeGoiTap))
                    .addGroup(pnlTheGoiTapLayout.createSequentialGroup()
                        .addGap(108, 108, 108)
                        .addComponent(lblSoGoiTap)))
                .addContainerGap(73, Short.MAX_VALUE))
        );
        pnlTheGoiTapLayout.setVerticalGroup(
            pnlTheGoiTapLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTheGoiTapLayout.createSequentialGroup()
                .addComponent(lblTieuDeGoiTap)
                .addGap(32, 32, 32)
                .addComponent(lblSoGoiTap)
                .addGap(0, 38, Short.MAX_VALUE))
        );

        pnlTheDoanhThu.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102)));
        pnlTheDoanhThu.setForeground(new java.awt.Color(255, 255, 255));
        pnlTheDoanhThu.setToolTipText("");
        pnlTheDoanhThu.setPreferredSize(new java.awt.Dimension(240, 130));
        pnlTheDoanhThu.setRequestFocusEnabled(false);

        lblTieuDeDoanhThu.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblTieuDeDoanhThu.setText("TỔNG DOANH THU");

        lblSoDoanhThu.setFont(new java.awt.Font("Segoe UI", 1, 28)); // NOI18N
        lblSoDoanhThu.setForeground(new java.awt.Color(51, 102, 255));
        lblSoDoanhThu.setText("0");

        javax.swing.GroupLayout pnlTheDoanhThuLayout = new javax.swing.GroupLayout(pnlTheDoanhThu);
        pnlTheDoanhThu.setLayout(pnlTheDoanhThuLayout);
        pnlTheDoanhThuLayout.setHorizontalGroup(
            pnlTheDoanhThuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTheDoanhThuLayout.createSequentialGroup()
                .addGroup(pnlTheDoanhThuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlTheDoanhThuLayout.createSequentialGroup()
                        .addGap(108, 108, 108)
                        .addComponent(lblSoDoanhThu))
                    .addGroup(pnlTheDoanhThuLayout.createSequentialGroup()
                        .addGap(54, 54, 54)
                        .addComponent(lblTieuDeDoanhThu)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlTheDoanhThuLayout.setVerticalGroup(
            pnlTheDoanhThuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTheDoanhThuLayout.createSequentialGroup()
                .addComponent(lblTieuDeDoanhThu)
                .addGap(32, 32, 32)
                .addComponent(lblSoDoanhThu)
                .addGap(0, 38, Short.MAX_VALUE))
        );

        pnlThongKeTrangThaiHoiVien.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102)));
        pnlThongKeTrangThaiHoiVien.setPreferredSize(new java.awt.Dimension(440, 220));

        lblTieuDeThongKeHoiVien.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblTieuDeThongKeHoiVien.setText("THỐNG KÊ HỘI VIÊN THEO TRẠNG THÁI");

        lblHoiVienHoatDong.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblHoiVienHoatDong.setText("Hoạt động: 0");

        lblHoiVienNgungHoatDong.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblHoiVienNgungHoatDong.setText("Ngừng hoạt động: 0");

        javax.swing.GroupLayout pnlThongKeTrangThaiHoiVienLayout = new javax.swing.GroupLayout(pnlThongKeTrangThaiHoiVien);
        pnlThongKeTrangThaiHoiVien.setLayout(pnlThongKeTrangThaiHoiVienLayout);
        pnlThongKeTrangThaiHoiVienLayout.setHorizontalGroup(
            pnlThongKeTrangThaiHoiVienLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlThongKeTrangThaiHoiVienLayout.createSequentialGroup()
                .addGroup(pnlThongKeTrangThaiHoiVienLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlThongKeTrangThaiHoiVienLayout.createSequentialGroup()
                        .addGap(79, 79, 79)
                        .addComponent(lblTieuDeThongKeHoiVien))
                    .addGroup(pnlThongKeTrangThaiHoiVienLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(lblHoiVienHoatDong))
                    .addGroup(pnlThongKeTrangThaiHoiVienLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(lblHoiVienNgungHoatDong)))
                .addContainerGap(93, Short.MAX_VALUE))
        );
        pnlThongKeTrangThaiHoiVienLayout.setVerticalGroup(
            pnlThongKeTrangThaiHoiVienLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlThongKeTrangThaiHoiVienLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblTieuDeThongKeHoiVien)
                .addGap(30, 30, 30)
                .addComponent(lblHoiVienHoatDong)
                .addGap(27, 27, 27)
                .addComponent(lblHoiVienNgungHoatDong)
                .addContainerGap(95, Short.MAX_VALUE))
        );

        pnlHoiVienMoi.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102)));
        pnlHoiVienMoi.setPreferredSize(new java.awt.Dimension(440, 220));

        lblTieuDeHoiVienMoi.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblTieuDeHoiVienMoi.setText("HỘI VIÊN MỚI ĐĂNG KÝ");

        tblHoiVienMoi.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Mã hội viên", "Họ tên", "Ngày đăng ký"
            }
        ));
        scrHoiVienMoi.setViewportView(tblHoiVienMoi);

        javax.swing.GroupLayout pnlHoiVienMoiLayout = new javax.swing.GroupLayout(pnlHoiVienMoi);
        pnlHoiVienMoi.setLayout(pnlHoiVienMoiLayout);
        pnlHoiVienMoiLayout.setHorizontalGroup(
            pnlHoiVienMoiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlHoiVienMoiLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblTieuDeHoiVienMoi)
                .addGap(135, 135, 135))
            .addGroup(pnlHoiVienMoiLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(scrHoiVienMoi, javax.swing.GroupLayout.PREFERRED_SIZE, 407, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(16, Short.MAX_VALUE))
        );
        pnlHoiVienMoiLayout.setVerticalGroup(
            pnlHoiVienMoiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlHoiVienMoiLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblTieuDeHoiVienMoi)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(scrHoiVienMoi, javax.swing.GroupLayout.PREFERRED_SIZE, 311, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(17, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout pnlMainContentLayout = new javax.swing.GroupLayout(pnlMainContent);
        pnlMainContent.setLayout(pnlMainContentLayout);
        pnlMainContentLayout.setHorizontalGroup(
            pnlMainContentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlMainContentLayout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addGroup(pnlMainContentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblLoiChao)
                    .addComponent(lblTieuDeDashboard)
                    .addGroup(pnlMainContentLayout.createSequentialGroup()
                        .addComponent(pnlTheHoiVien, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(pnlTheGoiTap, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(pnlTheNhanVien, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlMainContentLayout.createSequentialGroup()
                        .addGroup(pnlMainContentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(pnlTheDoanhThu, javax.swing.GroupLayout.DEFAULT_SIZE, 440, Short.MAX_VALUE)
                            .addComponent(pnlThongKeTrangThaiHoiVien, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(pnlHoiVienMoi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(35, Short.MAX_VALUE))
        );
        pnlMainContentLayout.setVerticalGroup(
            pnlMainContentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlMainContentLayout.createSequentialGroup()
                .addGap(39, 39, 39)
                .addComponent(lblTieuDeDashboard)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblLoiChao)
                .addGap(26, 26, 26)
                .addGroup(pnlMainContentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlTheHoiVien, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pnlTheGoiTap, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pnlTheNhanVien, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnlMainContentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlMainContentLayout.createSequentialGroup()
                        .addComponent(pnlTheDoanhThu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(pnlThongKeTrangThaiHoiVien, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(pnlHoiVienMoi, javax.swing.GroupLayout.PREFERRED_SIZE, 362, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlSidebar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnlMainContent, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlSidebar, javax.swing.GroupLayout.DEFAULT_SIZE, 725, Short.MAX_VALUE)
            .addComponent(pnlMainContent, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnDangNhapDangXuatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDangNhapDangXuatActionPerformed
        int luaChon = JOptionPane.showConfirmDialog(
        this,
        "Bạn có chắc chắn muốn đăng xuất?",
        "Xác nhận đăng xuất",
        JOptionPane.YES_NO_OPTION
);

if (luaChon == JOptionPane.YES_OPTION) {
    this.dispose();
    new LoginForm().setVisible(true);
}
    }//GEN-LAST:event_btnDangNhapDangXuatActionPerformed

    private void btnQuanLyTaiKhoanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnQuanLyTaiKhoanActionPerformed
            if (!kiemTraQuyen()) {
            return;
        }                                                 
    QuanLyTaiKhoanForm form = new QuanLyTaiKhoanForm();
    form.setVisible(true);
    }//GEN-LAST:event_btnQuanLyTaiKhoanActionPerformed

    private void btnQuanLyNhanVienActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnQuanLyNhanVienActionPerformed
        if (!kiemTraQuyen()) {
        return;
    }
    QuanLyNhanVienForm form = new QuanLyNhanVienForm();
    form.setVisible(true);
    }//GEN-LAST:event_btnQuanLyNhanVienActionPerformed

    private void btnQuanLyHoiVienActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnQuanLyHoiVienActionPerformed
    QuanLyHoiVienForm form = new QuanLyHoiVienForm();
    form.setVisible(true);
    }//GEN-LAST:event_btnQuanLyHoiVienActionPerformed

    private void btnQuanLyGoiTapActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnQuanLyGoiTapActionPerformed
     QuanLyGoiTapForm form = new QuanLyGoiTapForm ();
     form.setLocationRelativeTo(this);
     form.setVisible (true);
    }//GEN-LAST:event_btnQuanLyGoiTapActionPerformed

    private void btnDangKyGiaHanGoiTapActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDangKyGiaHanGoiTapActionPerformed
     DangKyVaGiaHanGoiTapForm form = new DangKyVaGiaHanGoiTapForm ();
     form.setLocationRelativeTo(this);
     form.setVisible (true);// TODO add your handling code here:
    }//GEN-LAST:event_btnDangKyGiaHanGoiTapActionPerformed

    private void btnQuanLyLichTapActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnQuanLyLichTapActionPerformed
    QuanLyLichTapForm form = new QuanLyLichTapForm ();
     form.setLocationRelativeTo(this);
     form.setVisible (true);
    }//GEN-LAST:event_btnQuanLyLichTapActionPerformed

    private void btnQuanLyDiemDanhActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnQuanLyDiemDanhActionPerformed
     DiemDanhFrame frm = new DiemDanhFrame();
     frm.setLocationRelativeTo(this);
     frm.setVisible (true);
     this.setVisible(false); 
    }//GEN-LAST:event_btnQuanLyDiemDanhActionPerformed

    private void btnHoaDonThanhToanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHoaDonThanhToanActionPerformed
    HoaDonFrame frm = new HoaDonFrame ();
    frm.setLocationRelativeTo(this);
    frm.setVisible(true);
    }//GEN-LAST:event_btnHoaDonThanhToanActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new LoginForm().setVisible(true));
    }
 

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDangKyGiaHanGoiTap;
    private javax.swing.JButton btnDangNhapDangXuat;
    private javax.swing.JButton btnHoaDonThanhToan;
    private javax.swing.JButton btnQuanLyDiemDanh;
    private javax.swing.JButton btnQuanLyGoiTap;
    private javax.swing.JButton btnQuanLyHoiVien;
    private javax.swing.JButton btnQuanLyLichTap;
    private javax.swing.JButton btnQuanLyNhanVien;
    private javax.swing.JButton btnQuanLyTaiKhoan;
    private javax.swing.JButton btnThongKeDoanhThuHoiVien;
    private javax.swing.JLabel lblHoiVienHoatDong;
    private javax.swing.JLabel lblHoiVienNgungHoatDong;
    private javax.swing.JLabel lblLoiChao;
    private javax.swing.JLabel lblSoDoanhThu;
    private javax.swing.JLabel lblSoGoiTap;
    private javax.swing.JLabel lblSoHoiVien;
    private javax.swing.JLabel lblSoNhanVien;
    private javax.swing.JLabel lblTieuDeDashboard;
    private javax.swing.JLabel lblTieuDeDoanhThu;
    private javax.swing.JLabel lblTieuDeGoiTap;
    private javax.swing.JLabel lblTieuDeGym;
    private javax.swing.JLabel lblTieuDeHoiVien;
    private javax.swing.JLabel lblTieuDeHoiVienMoi;
    private javax.swing.JLabel lblTieuDeNhanVien;
    private javax.swing.JLabel lblTieuDeThongKeHoiVien;
    private javax.swing.JPanel pnlHoiVienMoi;
    private javax.swing.JPanel pnlMainContent;
    private javax.swing.JPanel pnlSidebar;
    private javax.swing.JPanel pnlTheDoanhThu;
    private javax.swing.JPanel pnlTheGoiTap;
    private javax.swing.JPanel pnlTheHoiVien;
    private javax.swing.JPanel pnlTheNhanVien;
    private javax.swing.JPanel pnlThongKeTrangThaiHoiVien;
    private javax.swing.JScrollPane scrHoiVienMoi;
    private javax.swing.JTable tblHoiVienMoi;
    // End of variables declaration//GEN-END:variables

   
    private boolean kiemTraQuyen() {
    String role = vaiTro == null ? "" : vaiTro.trim();

    if (role.equalsIgnoreCase("Admin")
            || role.equalsIgnoreCase("Quản trị viên")
            || role.equalsIgnoreCase("Quản lý")) {
        return true;
    }

    JOptionPane.showMessageDialog(this,
            "Bạn cần quyền hạn cao hơn để xem chức năng này.");

    return false;
}
    }

