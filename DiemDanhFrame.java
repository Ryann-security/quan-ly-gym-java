package com.mycompany.quanlygym.view;

import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagLayout;
import java.awt.RenderingHints;
import java.text.SimpleDateFormat;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingUtilities;
import javax.swing.SwingWorker;
import javax.swing.UIManager;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

public class DiemDanhFrame extends javax.swing.JFrame {

    private final DiemDanhDAO dao = new DiemDanhDAO();
    private final SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");

    private DefaultTableModel tableModel;
    private int currentPage = 1;
    private final int pageSize = 5;
    private int totalRecords = 0;

    private static final Color BORDER_COLOR = new Color(226, 232, 240);
    private static final Color INPUT_BORDER = new Color(203, 213, 225);
    private static final Color TEXT_MUTED = new Color(100, 116, 139);

    public DiemDanhFrame() {
        this("Trần Thị Bình", "Admin");
    }

    public DiemDanhFrame(String tenNhanVien, String vaiTro) {
        initComponents();
        lblUserInfo.setText("<html>Nhân viên: <b>" + tenNhanVien + "</b> | " + vaiTro + "</html>");
        setupCustomUI();
        // Tai du lieu sau khi cua so da hien thi de khong bi treo/an giao dien neu SQL chua bat
        SwingUtilities.invokeLater(this::loadTableDataAsync);
    }

    private void setupCustomUI() {
        setMinimumSize(new Dimension(960, 620));
        lblMaHV.setText("<html>Mã hội viên <font color='#ef4444'>(*)</font></html>");
        pnlHeader.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER_COLOR));

        // Vien va padding cho o nhap
        styleInput(txtMaDD);
        styleInput(txtMaHV);
        styleInput(txtMaLichTap);
        styleInput(txtGhiChu);
        styleInput(txtTimKiem);
        cboTrangThai.setBackground(Color.WHITE);

        // Dam bao nut hien dung mau nen tren Windows LookAndFeel
        styleSolidButton(btnAdd, new Color(22, 163, 74));
        styleSolidButton(btnUpdate, new Color(37, 99, 235));
        styleSolidButton(btnDelete, new Color(239, 68, 68));
        styleSolidButton(btnReset, new Color(100, 116, 139));
        styleOutlineButton(btnSearch, INPUT_BORDER);
        styleOutlineButton(btnPrev, BORDER_COLOR);
        styleOutlineButton(btnNext, BORDER_COLOR);

        // Cau hinh bang
        tableModel = (DefaultTableModel) tblDiemDanh.getModel();
        tblDiemDanh.setGridColor(BORDER_COLOR);
        tblDiemDanh.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblDiemDanh.setSelectionBackground(new Color(239, 246, 255));
        tblDiemDanh.setSelectionForeground(new Color(15, 23, 42));
        tblDiemDanh.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        tblDiemDanh.getTableHeader().setBackground(new Color(248, 250, 252));
        tblDiemDanh.getTableHeader().setForeground(new Color(15, 23, 42));
        tblDiemDanh.getTableHeader().setPreferredSize(new Dimension(0, 38));
        tblDiemDanh.getTableHeader().setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel lbl = (JLabel) super.getTableCellRendererComponent(
                        table, value, false, false, row, column);
                lbl.setBackground(new Color(248, 250, 252));
                lbl.setForeground(new Color(15, 23, 42));
                lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
                lbl.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER_COLOR),
                        new EmptyBorder(0, 10, 0, 10)
                ));
                lbl.setOpaque(true);
                return lbl;
            }
        });
        tblDiemDanh.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel lbl = (JLabel) super.getTableCellRendererComponent(
                        table, value, isSelected, false, row, column);
                lbl.setBorder(new EmptyBorder(0, 10, 0, 10));
                return lbl;
            }
        });
        scrTable.setBorder(new LineBorder(BORDER_COLOR, 1));
        scrTable.getViewport().setBackground(Color.WHITE);

        // Do rong cot phu hop thiet ke
        int[] widths = {65, 65, 190, 95, 145, 115, 220};
        for (int i = 0; i < widths.length; i++) {
            tblDiemDanh.getColumnModel().getColumn(i).setPreferredWidth(widths[i]);
        }

        // Badge mau bo tron cho cot Trang thai (index 5)
        tblDiemDanh.getColumnModel().getColumn(5).setCellRenderer(new StatusBadgeRenderer());

        // Click dong do du lieu len form
        tblDiemDanh.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tblDiemDanh.getSelectedRow() != -1) {
                int r = tblDiemDanh.getSelectedRow();
                txtMaDD.setText(String.valueOf(tableModel.getValueAt(r, 0)));
                txtMaHV.setText(String.valueOf(tableModel.getValueAt(r, 1)));
                Object ml = tableModel.getValueAt(r, 3);
                txtMaLichTap.setText(ml == null ? "" : String.valueOf(ml));
                cboTrangThai.setSelectedItem(String.valueOf(tableModel.getValueAt(r, 5)));
                Object gc = tableModel.getValueAt(r, 6);
                txtGhiChu.setText(gc == null ? "" : String.valueOf(gc));
            }
        });
    }

    private void styleInput(JTextField tf) {
        tf.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(INPUT_BORDER, 1, true),
                new EmptyBorder(4, 10, 4, 10)
        ));
    }

    private void styleSolidButton(JButton btn, Color bg) {
        btn.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setOpaque(true);
        btn.setContentAreaFilled(true);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setBorder(new EmptyBorder(6, 12, 6, 12));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    private void styleOutlineButton(JButton btn, Color borderColor) {
        btn.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        btn.setBackground(Color.WHITE);
        btn.setOpaque(true);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(borderColor, 1, true),
                new EmptyBorder(4, 10, 4, 10)
        ));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }


    private void loadTableDataAsync() {
        String kw = txtTimKiem.getText();
        lblPageInfo.setText("Đang tải dữ liệu từ SQL Server...");

        new SwingWorker<Void, Void>() {
            private List<DiemDanh> rows;
            private int count;
            private int targetPage;
            private int maxPage;
            private Exception error;

            @Override
            protected Void doInBackground() {
                try {
                    count = dao.countAll(kw);
                    maxPage = Math.max(1, (int) Math.ceil((double) count / pageSize));
                    targetPage = Math.min(currentPage, maxPage);
                    rows = dao.getPage(kw, targetPage, pageSize);
                } catch (Exception ex) {
                    error = ex;
                }
                return null;
            }

            @Override
            protected void done() {
                if (error != null) {
                    lblPageInfo.setText("Chưa kết nối SQL Server — kiểm tra DBConnection.java và chạy QuanLyGym.sql");
                    btnPrev.setEnabled(false);
                    btnNext.setEnabled(false);
                    JOptionPane.showMessageDialog(
                            DiemDanhFrame.this,
                            "Không kết nối được SQL Server:\n" + error.getMessage()
                            + "\n\nKiểm tra:\n1. Đã chạy QuanLyGym.sql trong SSMS"
                            + "\n2. Đúng USER/PASSWORD trong DBConnection.java"
                            + "\n3. Đã bật TCP/IP cổng 1433",
                            "Chưa kết nối database",
                            JOptionPane.WARNING_MESSAGE
                    );
                    return;
                }

                totalRecords = count;
                currentPage = targetPage;
                tableModel.setRowCount(0);
                for (DiemDanh dd : rows) {
                    tableModel.addRow(new Object[]{
                        dd.getMaDiemDanh(),
                        dd.getMaHoiVien(),
                        dd.getTenHoiVien(),
                        dd.getMaLichTap() == null ? "" : dd.getMaLichTap(),
                        dd.getThoiGianDiemDanh() == null ? "" : sdf.format(dd.getThoiGianDiemDanh()),
                        dd.getTrangThai(),
                        dd.getGhiChu()
                    });
                }

                int start = totalRecords == 0 ? 0 : (currentPage - 1) * pageSize + 1;
                int end = Math.min(currentPage * pageSize, totalRecords);
                lblPageInfo.setText(String.format("Hiển thị %d-%d trên %d kết quả | Trang %d / %d",
                        start, end, totalRecords, currentPage, maxPage));
                btnPrev.setEnabled(currentPage > 1);
                btnNext.setEnabled(currentPage < maxPage);
            }
        }.execute();
    }

    private DiemDanh readForm(boolean requireId) {
        DiemDanh dd = new DiemDanh();
        if (requireId) {
            if (txtMaDD.getText().trim().isEmpty()) {
                throw new IllegalArgumentException("Vui lòng chọn một bản ghi trên bảng.");
            }
            dd.setMaDiemDanh(Integer.parseInt(txtMaDD.getText().trim()));
        }
        String maHVStr = txtMaHV.getText().trim();
        if (maHVStr.isEmpty()) {
            throw new IllegalArgumentException("Vui lòng nhập Mã hội viên (*).");
        }
        dd.setMaHoiVien(Integer.parseInt(maHVStr));

        String maLichStr = txtMaLichTap.getText().trim();
        dd.setMaLichTap(maLichStr.isEmpty() ? null : Integer.parseInt(maLichStr));
        dd.setTrangThai(String.valueOf(cboTrangThai.getSelectedItem()));
        dd.setGhiChu(txtGhiChu.getText().trim());
        return dd;
    }

    private void clearForm() {
        txtMaDD.setText("");
        txtMaHV.setText("");
        txtMaLichTap.setText("");
        cboTrangThai.setSelectedIndex(0);
        txtGhiChu.setText("");
        tblDiemDanh.clearSelection();
    }
    private javax.swing.JFrame parentForm;

public DiemDanhFrame(javax.swing.JFrame parentForm) {
    this();
    this.parentForm = parentForm;
    setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

    addWindowListener(new java.awt.event.WindowAdapter() {
        @Override
        public void windowClosed(java.awt.event.WindowEvent e) {
            if (parentForm != null) {
                parentForm.setVisible(true);
                parentForm.toFront();
            }
        }
    });
}

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlRoot = new javax.swing.JPanel();
        pnlHeader = new javax.swing.JPanel();
        lblTitle = new javax.swing.JLabel();
        lblSubtitle = new javax.swing.JLabel();
        lblUserInfo = new javax.swing.JLabel();
        pnlFormCard = new javax.swing.JPanel();
        lblFormTitle = new javax.swing.JLabel();
        lblMaDD = new javax.swing.JLabel();
        txtMaDD = new javax.swing.JTextField();
        lblMaHV = new javax.swing.JLabel();
        txtMaHV = new javax.swing.JTextField();
        lblMaLichTap = new javax.swing.JLabel();
        txtMaLichTap = new javax.swing.JTextField();
        lblTrangThai = new javax.swing.JLabel();
        cboTrangThai = new javax.swing.JComboBox<>();
        lblGhiChu = new javax.swing.JLabel();
        txtGhiChu = new javax.swing.JTextField();
        pnlTableCard = new javax.swing.JPanel();
        btnAdd = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        btnReset = new javax.swing.JButton();
        lblSearch = new javax.swing.JLabel();
        txtTimKiem = new javax.swing.JTextField();
        btnSearch = new javax.swing.JButton();
        scrTable = new javax.swing.JScrollPane();
        tblDiemDanh = new javax.swing.JTable();
        lblPageInfo = new javax.swing.JLabel();
        btnPrev = new javax.swing.JButton();
        btnNext = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Quản lý điểm danh");
        setBackground(new java.awt.Color(243, 245, 249));

        pnlRoot.setBackground(new java.awt.Color(243, 245, 249));

        pnlHeader.setBackground(new java.awt.Color(243, 245, 249));

        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(15, 23, 42));
        lblTitle.setText("QUẢN LÝ ĐIỂM DANH");

        lblSubtitle.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblSubtitle.setForeground(new java.awt.Color(100, 116, 139));
        lblSubtitle.setText("Hệ thống quản lý điểm danh hội viên");

        lblUserInfo.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblUserInfo.setForeground(new java.awt.Color(51, 65, 85));
        lblUserInfo.setText("Nhân viên: Trần Thị Bình | Admin");

        javax.swing.GroupLayout pnlHeaderLayout = new javax.swing.GroupLayout(pnlHeader);
        pnlHeader.setLayout(pnlHeaderLayout);
        pnlHeaderLayout.setHorizontalGroup(
            pnlHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlHeaderLayout.createSequentialGroup()
                .addGroup(pnlHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitle)
                    .addComponent(lblSubtitle))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblUserInfo))
        );
        pnlHeaderLayout.setVerticalGroup(
            pnlHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlHeaderLayout.createSequentialGroup()
                .addComponent(lblTitle)
                .addGap(2, 2, 2)
                .addComponent(lblSubtitle)
                .addGap(0, 8, Short.MAX_VALUE))
            .addGroup(pnlHeaderLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(lblUserInfo)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pnlFormCard.setBackground(new java.awt.Color(255, 255, 255));
        pnlFormCard.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(226, 232, 240)));

        lblFormTitle.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        lblFormTitle.setForeground(new java.awt.Color(15, 23, 42));
        lblFormTitle.setText("Thông tin điểm danh");

        lblMaDD.setForeground(new java.awt.Color(71, 85, 105));
        lblMaDD.setText("Mã điểm danh");

        txtMaDD.setEditable(false);
        txtMaDD.setBackground(new java.awt.Color(241, 245, 249));
        txtMaDD.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N

        lblMaHV.setForeground(new java.awt.Color(71, 85, 105));
        lblMaHV.setText("Mã hội viên (*)");

        txtMaHV.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N

        lblMaLichTap.setForeground(new java.awt.Color(71, 85, 105));
        lblMaLichTap.setText("Mã lịch tập (tùy chọn)");

        txtMaLichTap.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N

        lblTrangThai.setForeground(new java.awt.Color(71, 85, 105));
        lblTrangThai.setText("Trạng thái");

        cboTrangThai.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cboTrangThai.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Có mặt", "Vắng mặt", "Đi muộn" }));

        lblGhiChu.setForeground(new java.awt.Color(71, 85, 105));
        lblGhiChu.setText("Ghi chú");

        txtGhiChu.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N

        javax.swing.GroupLayout pnlFormCardLayout = new javax.swing.GroupLayout(pnlFormCard);
        pnlFormCard.setLayout(pnlFormCardLayout);
        pnlFormCardLayout.setHorizontalGroup(
            pnlFormCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlFormCardLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(pnlFormCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtGhiChu)
                    .addGroup(pnlFormCardLayout.createSequentialGroup()
                        .addGroup(pnlFormCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblFormTitle)
                            .addComponent(lblGhiChu))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(pnlFormCardLayout.createSequentialGroup()
                        .addGroup(pnlFormCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblMaDD)
                            .addComponent(txtMaDD, javax.swing.GroupLayout.DEFAULT_SIZE, 189, Short.MAX_VALUE))
                        .addGap(18, 18, 18)
                        .addGroup(pnlFormCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblMaHV)
                            .addComponent(txtMaHV, javax.swing.GroupLayout.DEFAULT_SIZE, 219, Short.MAX_VALUE))
                        .addGap(18, 18, 18)
                        .addGroup(pnlFormCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblMaLichTap)
                            .addComponent(txtMaLichTap, javax.swing.GroupLayout.DEFAULT_SIZE, 219, Short.MAX_VALUE))
                        .addGap(18, 18, 18)
                        .addGroup(pnlFormCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblTrangThai)
                            .addComponent(cboTrangThai, 0, 219, Short.MAX_VALUE))))
                .addGap(20, 20, 20))
        );
        pnlFormCardLayout.setVerticalGroup(
            pnlFormCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlFormCardLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(lblFormTitle)
                .addGap(12, 12, 12)
                .addGroup(pnlFormCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblMaDD)
                    .addComponent(lblMaHV)
                    .addComponent(lblMaLichTap)
                    .addComponent(lblTrangThai))
                .addGap(6, 6, 6)
                .addGroup(pnlFormCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtMaDD, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtMaHV, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtMaLichTap, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cboTrangThai, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addComponent(lblGhiChu)
                .addGap(6, 6, 6)
                .addComponent(txtGhiChu, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(16, 16, 16))
        );

        pnlTableCard.setBackground(new java.awt.Color(255, 255, 255));
        pnlTableCard.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(226, 232, 240)));

        btnAdd.setBackground(new java.awt.Color(22, 163, 74));
        btnAdd.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnAdd.setForeground(new java.awt.Color(255, 255, 255));
        btnAdd.setText("Điểm danh");
        btnAdd.setBorderPainted(false);
        btnAdd.setFocusPainted(false);
        btnAdd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddActionPerformed(evt);
            }
        });

        btnUpdate.setBackground(new java.awt.Color(37, 99, 235));
        btnUpdate.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnUpdate.setForeground(new java.awt.Color(255, 255, 255));
        btnUpdate.setText("Cập nhật");
        btnUpdate.setBorderPainted(false);
        btnUpdate.setFocusPainted(false);
        btnUpdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUpdateActionPerformed(evt);
            }
        });

        btnDelete.setBackground(new java.awt.Color(239, 68, 68));
        btnDelete.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnDelete.setForeground(new java.awt.Color(255, 255, 255));
        btnDelete.setText("Xóa");
        btnDelete.setBorderPainted(false);
        btnDelete.setFocusPainted(false);
        btnDelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteActionPerformed(evt);
            }
        });

        btnReset.setBackground(new java.awt.Color(100, 116, 139));
        btnReset.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnReset.setForeground(new java.awt.Color(255, 255, 255));
        btnReset.setText("Làm mới");
        btnReset.setBorderPainted(false);
        btnReset.setFocusPainted(false);
        btnReset.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnResetActionPerformed(evt);
            }
        });

        lblSearch.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblSearch.setForeground(new java.awt.Color(51, 65, 85));
        lblSearch.setText("Tìm kiếm:");

        txtTimKiem.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtTimKiem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTimKiemActionPerformed(evt);
            }
        });

        btnSearch.setBackground(new java.awt.Color(255, 255, 255));
        btnSearch.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        btnSearch.setForeground(new java.awt.Color(15, 23, 42));
        btnSearch.setText("Tìm kiếm");
        btnSearch.setFocusPainted(false);
        btnSearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSearchActionPerformed(evt);
            }
        });

        tblDiemDanh.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        tblDiemDanh.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã ĐD", "Mã HV", "Tên hội viên", "Mã lịch tập", "Thời gian", "Trạng thái", "Ghi chú"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblDiemDanh.setRowHeight(40);
        tblDiemDanh.getTableHeader().setReorderingAllowed(false);
        scrTable.setViewportView(tblDiemDanh);

        lblPageInfo.setForeground(new java.awt.Color(100, 116, 139));
        lblPageInfo.setText("Hiển thị 0 kết quả | Trang 1 / 1");

        btnPrev.setBackground(new java.awt.Color(255, 255, 255));
        btnPrev.setText("<");
        btnPrev.setFocusPainted(false);
        btnPrev.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPrevActionPerformed(evt);
            }
        });

        btnNext.setBackground(new java.awt.Color(255, 255, 255));
        btnNext.setText(">");
        btnNext.setFocusPainted(false);
        btnNext.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNextActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlTableCardLayout = new javax.swing.GroupLayout(pnlTableCard);
        pnlTableCard.setLayout(pnlTableCardLayout);
        pnlTableCardLayout.setHorizontalGroup(
            pnlTableCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTableCardLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(pnlTableCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(scrTable)
                    .addGroup(pnlTableCardLayout.createSequentialGroup()
                        .addComponent(btnAdd, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btnUpdate, javax.swing.GroupLayout.PREFERRED_SIZE, 102, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btnReset, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblSearch)
                        .addGap(8, 8, 8)
                        .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btnSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlTableCardLayout.createSequentialGroup()
                        .addComponent(lblPageInfo)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnPrev, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(6, 6, 6)
                        .addComponent(btnNext, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(20, 20, 20))
        );
        pnlTableCardLayout.setVerticalGroup(
            pnlTableCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTableCardLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(pnlTableCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAdd, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnUpdate, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnReset, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblSearch)
                    .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(14, 14, 14)
                .addComponent(scrTable, javax.swing.GroupLayout.DEFAULT_SIZE, 272, Short.MAX_VALUE)
                .addGap(12, 12, 12)
                .addGroup(pnlTableCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblPageInfo)
                    .addComponent(btnPrev, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnNext, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(14, 14, 14))
        );

        javax.swing.GroupLayout pnlRootLayout = new javax.swing.GroupLayout(pnlRoot);
        pnlRoot.setLayout(pnlRootLayout);
        pnlRootLayout.setHorizontalGroup(
            pnlRootLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlRootLayout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(pnlRootLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlHeader, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(pnlFormCard, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(pnlTableCard, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(22, 22, 22))
        );
        pnlRootLayout.setVerticalGroup(
            pnlRootLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlRootLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(pnlHeader, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(pnlFormCard, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(pnlTableCard, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(18, 18, 18))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlRoot, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlRoot, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed
        try {
            DiemDanh dd = readForm(false);
            if (dao.insert(dd)) {
                JOptionPane.showMessageDialog(this, "Điểm danh thành công!");
                clearForm();
                currentPage = 1;
                loadTableDataAsync();
            }
        } catch (NumberFormatException nfe) {
            JOptionPane.showMessageDialog(this, "Mã hội viên / Mã lịch tập phải là số nguyên.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Lỗi điểm danh: " + ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnAddActionPerformed

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed
        try {
            DiemDanh dd = readForm(true);
            if (dao.update(dd)) {
                JOptionPane.showMessageDialog(this, "Cập nhật thành công!");
                loadTableDataAsync();
            }
        } catch (NumberFormatException nfe) {
            JOptionPane.showMessageDialog(this, "Mã hội viên / Mã lịch tập phải là số nguyên.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Lỗi cập nhật: " + ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnUpdateActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        if (txtMaDD.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn bản ghi cần xóa.");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this,
                "Bạn có chắc muốn xóa bản ghi điểm danh #" + txtMaDD.getText() + "?",
                "Xác nhận xóa", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                if (dao.delete(Integer.parseInt(txtMaDD.getText().trim()))) {
                    JOptionPane.showMessageDialog(this, "Đã xóa thành công!");
                    clearForm();
                    loadTableDataAsync();
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Lỗi xóa: " + ex.getMessage(),
                        "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void btnResetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResetActionPerformed
        clearForm();
    }//GEN-LAST:event_btnResetActionPerformed

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchActionPerformed
        currentPage = 1;
        loadTableDataAsync();
    }//GEN-LAST:event_btnSearchActionPerformed

    private void txtTimKiemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTimKiemActionPerformed
        currentPage = 1;
        loadTableDataAsync();
    }//GEN-LAST:event_txtTimKiemActionPerformed

    private void btnPrevActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPrevActionPerformed
        if (currentPage > 1) {
            currentPage--;
            loadTableDataAsync();
        }
    }//GEN-LAST:event_btnPrevActionPerformed

    private void btnNextActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNextActionPerformed
        int maxPage = Math.max(1, (int) Math.ceil((double) totalRecords / pageSize));
        if (currentPage < maxPage) {
            currentPage++;
            loadTableDataAsync();
        }
    }//GEN-LAST:event_btnNextActionPerformed

    // Renderer badge bo tron cho cot Trang thai
    private static class StatusBadgeRenderer extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            JPanel wrapper = new JPanel(new GridBagLayout());
            wrapper.setBackground(isSelected ? table.getSelectionBackground() : Color.WHITE);

            String status = value == null ? "" : value.toString();
            Color bg;
            Color fg;
            switch (status) {
                case "Có mặt" -> {
                    bg = new Color(220, 252, 231);
                    fg = new Color(21, 128, 61);
                }
                case "Đi muộn" -> {
                    bg = new Color(254, 249, 195);
                    fg = new Color(161, 98, 7);
                }
                case "Vắng mặt" -> {
                    bg = new Color(254, 226, 226);
                    fg = new Color(185, 28, 28);
                }
                default -> {
                    bg = new Color(241, 245, 249);
                    fg = TEXT_MUTED;
                }
            }

            JLabel badge = new JLabel(status) {
                @Override
                protected void paintComponent(Graphics g) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2.setColor(bg);
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 14, 14);
                    g2.dispose();
                    super.paintComponent(g);
                }
            };
            badge.setOpaque(false);
            badge.setForeground(fg);
            badge.setFont(new Font("Segoe UI", Font.BOLD, 11));
            badge.setBorder(new EmptyBorder(4, 12, 4, 12));
            wrapper.add(badge);
            return wrapper;
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }
        SwingUtilities.invokeLater(() -> {
            new DiemDanhFrame("Trần Thị Bình", "Admin").setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnNext;
    private javax.swing.JButton btnPrev;
    private javax.swing.JButton btnReset;
    private javax.swing.JButton btnSearch;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JComboBox<String> cboTrangThai;
    private javax.swing.JLabel lblFormTitle;
    private javax.swing.JLabel lblGhiChu;
    private javax.swing.JLabel lblMaDD;
    private javax.swing.JLabel lblMaHV;
    private javax.swing.JLabel lblMaLichTap;
    private javax.swing.JLabel lblPageInfo;
    private javax.swing.JLabel lblSearch;
    private javax.swing.JLabel lblSubtitle;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblTrangThai;
    private javax.swing.JLabel lblUserInfo;
    private javax.swing.JPanel pnlFormCard;
    private javax.swing.JPanel pnlHeader;
    private javax.swing.JPanel pnlRoot;
    private javax.swing.JPanel pnlTableCard;
    private javax.swing.JScrollPane scrTable;
    private javax.swing.JTable tblDiemDanh;
    private javax.swing.JTextField txtGhiChu;
    private javax.swing.JTextField txtMaDD;
    private javax.swing.JTextField txtMaHV;
    private javax.swing.JTextField txtMaLichTap;
    private javax.swing.JTextField txtTimKiem;
    // End of variables declaration//GEN-END:variables
}
