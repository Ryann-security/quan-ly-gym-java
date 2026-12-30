package com.mycompany.quanlygym.view;

import com.mycompany.quanlygym.view.HoaDonDAO;
import com.mycompany.quanlygym.view.HoaDon;
import com.mycompany.quanlygym.view.ChiTietHoaDon;

import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.RenderingHints;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import javax.swing.AbstractButton;
import javax.swing.BorderFactory;
import javax.swing.ButtonModel;
import javax.swing.Icon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.border.AbstractBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableColumnModel;

/**
 * Man hinh Quan ly Hoa don va Thanh toan (Java Swing + NetBeans Form Editor).
 */
public class HoaDonFrame extends javax.swing.JFrame {

    private static final Color BG_PAGE = new Color(241, 245, 249);
    private static final Color BG_CARD = Color.WHITE;
    private static final Color BORDER_CARD = new Color(226, 232, 240);
    private static final Color BORDER_INPUT = new Color(203, 213, 225);
    private static final Color TEXT_DARK = new Color(15, 23, 42);
    private static final Color TEXT_BODY = new Color(51, 65, 85);
    private static final Color TEXT_MUTED = new Color(100, 116, 139);
    private static final Color ROW_SELECTED = new Color(239, 246, 255);
    private static final Color HEADER_BG = new Color(248, 250, 252);

    private static final Color BTN_GREEN = new Color(31, 160, 73);
    private static final Color BTN_GREEN_HOVER = new Color(24, 134, 60);
    private static final Color BTN_RED = new Color(220, 53, 69);
    private static final Color BTN_RED_HOVER = new Color(193, 41, 56);
    private static final Color BTN_GRAY = new Color(108, 117, 125);
    private static final Color BTN_GRAY_HOVER = new Color(90, 98, 104);

    private static final String SEARCH_PLACEHOLDER = "Tìm kiếm mã HĐ, hội viên...";
    private static final Locale VI_LOCALE = Locale.forLanguageTag("vi-VN");

    private final HoaDonDAO hoaDonDAO = new HoaDonDAO();
    private final List<HoaDon> danhSachGoc = new ArrayList<>();
    private final List<HoaDon> danhSachHienThi = new ArrayList<>();

    private final SimpleDateFormat dateTimeFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm");
    private final DecimalFormat moneyFormatter;
    private boolean showingPlaceholder = true;
    private boolean suppressingFilter = false;
    private boolean updatingTable = false;

    public HoaDonFrame() {
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(VI_LOCALE);
        symbols.setGroupingSeparator('.');
        symbols.setDecimalSeparator(',');
        moneyFormatter = new DecimalFormat("#,##0", symbols);

        initComponents();
        setupCustomUI();
        taiDanhSachHoaDon(null);
    }

    private void setupCustomUI() {
        getContentPane().setBackground(BG_PAGE);
        pnlRoot.setBackground(BG_PAGE);
        pnlRoot.setBorder(BorderFactory.createEmptyBorder(18, 22, 18, 22));

        pnlTop.setBackground(BG_PAGE);
        pnlHeader.setBackground(BG_PAGE);
        pnlHeader.setBorder(BorderFactory.createEmptyBorder(0, 2, 12, 2));

        lblTitle.setForeground(TEXT_DARK);
        lblBreadcrumb.setForeground(TEXT_MUTED);

        // Card bo goc trang + vien nhe
        applyCardStyle(pnlToolbar, 12, 16, 12, 16);
        applyCardStyle(pnlInvoicesCard, 14, 16, 14, 16);
        applyCardStyle(pnlBottomCard, 10, 16, 12, 16);

        pnlToolbarLeft.setOpaque(false);
        pnlFilterStatus.setOpaque(false);
        pnlPaymentMethod.setOpaque(false);
        pnlButtonsWrap.setOpaque(false);
        pnlButtons.setOpaque(false);
        pnlSearchWrap.setOpaque(false);
        pnlTabChiTiet.setBackground(BG_CARD);
        pnlTabChiTiet.setBorder(BorderFactory.createEmptyBorder(10, 2, 6, 2));
        pnlTabThanhToan.setBackground(BG_CARD);
        pnlTabThanhToan.setBorder(BorderFactory.createEmptyBorder(10, 2, 6, 2));
        pnlSummary.setBackground(BG_CARD);
        pnlSummary.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, BORDER_CARD),
                BorderFactory.createEmptyBorder(8, 6, 2, 6)
        ));

        lblLocTrangThai.setForeground(TEXT_BODY);
        lblPhuongThuc.setForeground(TEXT_BODY);
        lblTableTitle.setForeground(TEXT_DARK);
        lblChiTietTitle.setForeground(TEXT_DARK);
        lblThanhToanTitle.setForeground(TEXT_DARK);

        lblBtnSpacer.setText(" ");
        lblSearchSpacer.setText(" ");

        cboLocTrangThai.setBackground(Color.WHITE);
        cboLocTrangThai.setForeground(TEXT_DARK);
        cboPhuongThuc.setBackground(Color.WHITE);
        cboPhuongThuc.setForeground(TEXT_DARK);

        // Nut hanh dong bo goc + vector icon
        styleActionButton(btnThanhToan, BTN_GREEN, BTN_GREEN_HOVER, new CardIcon());
        styleActionButton(btnHuy, BTN_RED, BTN_RED_HOVER, new CancelIcon());
        styleActionButton(btnLamMoi, BTN_GRAY, BTN_GRAY_HOVER, new RefreshIcon());

        // O tim kiem co placeholder + icon kinh lup
        txtTimKiem.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtTimKiem.setBackground(Color.WHITE);
        txtTimKiem.setForeground(TEXT_MUTED);
        txtTimKiem.setText(SEARCH_PLACEHOLDER);
        txtTimKiem.setToolTipText("Nhập mã HĐ (VD: HD002), tên hội viên, nhân viên hoặc ghi chú");
        txtTimKiem.setBorder(BorderFactory.createCompoundBorder(
                new RoundedCardBorder(BORDER_INPUT, Color.WHITE, 8),
                new SearchIconPaddingBorder(6, 10, 6, 30)
        ));

        txtTimKiem.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (showingPlaceholder) {
                    showingPlaceholder = false;
                    txtTimKiem.setText("");
                    txtTimKiem.setForeground(TEXT_DARK);
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (txtTimKiem.getText().trim().isEmpty()) {
                    showingPlaceholder = true;
                    txtTimKiem.setText(SEARCH_PLACEHOLDER);
                    txtTimKiem.setForeground(TEXT_MUTED);
                }
            }
        });

        txtTimKiem.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                locVaHienThi();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                locVaHienThi();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                locVaHienThi();
            }
        });

        // Cau hinh bang
        styleTable(tblHoaDon, scrHoaDon);
        styleTable(tblChiTiet, scrChiTiet);
        styleTable(tblThanhToan, scrThanhToan);

        cauHinhCotHoaDon();
        cauHinhCotChiTiet();
        cauHinhCotThanhToan();

        tabDetails.setFont(new Font("Segoe UI", Font.BOLD, 13));
        tabDetails.setBackground(Color.WHITE);
        tabDetails.setForeground(TEXT_BODY);

        lblTongTien.setForeground(TEXT_DARK);
        lblDaThanhToan.setForeground(TEXT_DARK);
        lblConLai.setForeground(TEXT_DARK);
        lblSep1.setForeground(BORDER_INPUT);
        lblSep2.setForeground(BORDER_INPUT);

        tblHoaDon.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && !updatingTable) {
                HoaDon selected = getHoaDonDangChon();
                if (selected != null) {
                    taiChiTietHoaDon(selected);
                } else {
                    xoaChiTietHoaDon();
                }
            }
        });
    }

    private void applyCardStyle(JPanel panel, int top, int left, int bottom, int right) {
        panel.setBackground(BG_CARD);
        panel.setOpaque(true);
        panel.setBorder(BorderFactory.createCompoundBorder(
                new RoundedCardBorder(BORDER_CARD, BG_PAGE, 10),
                BorderFactory.createEmptyBorder(top, left, bottom, right)
        ));
    }

    private void styleTable(JTable table, JScrollPane scrollPane) {
        table.setRowHeight(34);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setForeground(TEXT_DARK);
        table.setBackground(Color.WHITE);
        table.setSelectionBackground(ROW_SELECTED);
        table.setSelectionForeground(TEXT_DARK);
        table.setShowHorizontalLines(true);
        table.setShowVerticalLines(false);
        table.setGridColor(BORDER_CARD);
        table.setIntercellSpacing(new Dimension(0, 1));
        table.setFillsViewportHeight(true);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setAutoCreateRowSorter(false);

        JTableHeader header = table.getTableHeader();
        header.setReorderingAllowed(false);
        header.setPreferredSize(new Dimension(header.getPreferredSize().width, 36));
        header.setBackground(HEADER_BG);
        header.setForeground(TEXT_BODY);

        scrollPane.setBorder(BorderFactory.createLineBorder(BORDER_CARD, 1));
        scrollPane.getViewport().setBackground(Color.WHITE);
    }

    private void cauHinhCotHoaDon() {
        int[] widths = {85, 175, 165, 140, 125, 145, 220};
        int[] aligns = {
            SwingConstants.LEFT,
            SwingConstants.LEFT,
            SwingConstants.LEFT,
            SwingConstants.LEFT,
            SwingConstants.RIGHT,
            SwingConstants.CENTER,
            SwingConstants.LEFT
        };
        applyColumnWidthsAndRenderers(tblHoaDon, widths, aligns, 5);
    }

    private void cauHinhCotChiTiet() {
        int[] widths = {95, 420, 110, 150, 150};
        int[] aligns = {
            SwingConstants.LEFT,
            SwingConstants.LEFT,
            SwingConstants.CENTER,
            SwingConstants.RIGHT,
            SwingConstants.RIGHT
        };
        applyColumnWidthsAndRenderers(tblChiTiet, widths, aligns, -1);
    }

    private void cauHinhCotThanhToan() {
        int[] widths = {95, 190, 160, 160, 160};
        int[] aligns = {
            SwingConstants.LEFT,
            SwingConstants.LEFT,
            SwingConstants.RIGHT,
            SwingConstants.CENTER,
            SwingConstants.CENTER
        };
        applyColumnWidthsAndRenderers(tblThanhToan, widths, aligns, 4);
    }

    private void applyColumnWidthsAndRenderers(JTable table, int[] widths, int[] aligns, int statusColIndex) {
        TableColumnModel cm = table.getColumnModel();
        for (int i = 0; i < widths.length && i < cm.getColumnCount(); i++) {
            cm.getColumn(i).setPreferredWidth(widths[i]);
            cm.getColumn(i).setHeaderRenderer(new HeaderCellRenderer(aligns[i]));
            if (i == statusColIndex) {
                cm.getColumn(i).setCellRenderer(new StatusBadgeRenderer());
            } else {
                cm.getColumn(i).setCellRenderer(new PaddedCellRenderer(aligns[i]));
            }
        }
    }

    private void taiDanhSachHoaDon(Integer maHoaDonCanChon) {
        String trangThaiLoc = (String) cboLocTrangThai.getSelectedItem();
        try {
            danhSachGoc.clear();
            danhSachGoc.addAll(hoaDonDAO.getDanhSachHoaDon(trangThaiLoc));
            apDungLocTuKhoa(maHoaDonCanChon);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                this,
                "Không thể tải danh sách hóa đơn từ SQL Server.\nChi tiết: " + ex.getMessage(),
                "Lỗi kết nối cơ sở dữ liệu",
                JOptionPane.ERROR_MESSAGE
        );
        }
    }

    private void locVaHienThi() {
        if (suppressingFilter) {
            return;
        }
        HoaDon current = getHoaDonDangChon();
        Integer keepId = current == null ? null : current.getMaHoaDon();
        apDungLocTuKhoa(keepId);
    }

    private void apDungLocTuKhoa(Integer maHoaDonCanChon) {
        String rawKeyword = showingPlaceholder ? "" : txtTimKiem.getText().trim();
        String kw = rawKeyword.toLowerCase(VI_LOCALE);
        String kwNoPrefix = kw.startsWith("hd") ? kw.substring(2).replaceFirst("^0+(?!$)", "") : kw;

        danhSachHienThi.clear();
        for (HoaDon hd : danhSachGoc) {
            if (kw.isEmpty() || khopTuKhoa(hd, kw, kwNoPrefix)) {
                danhSachHienThi.add(hd);
            }
        }

        updatingTable = true;
        try {
            DefaultTableModel model = (DefaultTableModel) tblHoaDon.getModel();
            model.setRowCount(0);
            int indexToSelect = -1;

            for (int i = 0; i < danhSachHienThi.size(); i++) {
                HoaDon hd = danhSachHienThi.get(i);
                model.addRow(new Object[]{
                    hd.getMaHoaDonHienThi(),
                    hd.getTenHoiVien(),
                    hd.getTenNhanVien(),
                    formatDateTime(hd.getNgayLap()),
                    formatTien(hd.getTongTien()),
                    hd.getTrangThai(),
                    hd.getGhiChu()
                });
                if (maHoaDonCanChon != null && hd.getMaHoaDon() == maHoaDonCanChon) {
                    indexToSelect = i;
                }
            }

            if (danhSachHienThi.isEmpty()) {
                xoaChiTietHoaDon();
            } else {
                if (indexToSelect < 0) {
                    indexToSelect = 0;
                }
                tblHoaDon.setRowSelectionInterval(indexToSelect, indexToSelect);
                tblHoaDon.scrollRectToVisible(tblHoaDon.getCellRect(indexToSelect, 0, true));
                taiChiTietHoaDon(danhSachHienThi.get(indexToSelect));
            }
        } finally {
            updatingTable = false;
        }
    }

    private boolean khopTuKhoa(HoaDon hd, String kw, String kwNoPrefix) {
        String maHienThi = hd.getMaHoaDonHienThi().toLowerCase(VI_LOCALE);
        String maSo = String.valueOf(hd.getMaHoaDon());
        String hoiVien = hd.getTenHoiVien() == null ? "" : hd.getTenHoiVien().toLowerCase(VI_LOCALE);
        String nhanVien = hd.getTenNhanVien() == null ? "" : hd.getTenNhanVien().toLowerCase(VI_LOCALE);
        String ghiChu = hd.getGhiChu().toLowerCase(VI_LOCALE);

        return maHienThi.contains(kw)
                || maSo.equals(kw)
                || (!kwNoPrefix.isEmpty() && kw.startsWith("hd") && maSo.equals(kwNoPrefix))
                || hoiVien.contains(kw)
                || nhanVien.contains(kw)
                || ghiChu.contains(kw);
    }

    private void taiChiTietHoaDon(HoaDon hd) {
        lblChiTietTitle.setText("Chi tiết của hóa đơn " + hd.getMaHoaDonHienThi());
        lblThanhToanTitle.setText("Lịch sử thanh toán của hóa đơn " + hd.getMaHoaDonHienThi());

        DefaultTableModel modelCT = (DefaultTableModel) tblChiTiet.getModel();
        DefaultTableModel modelTT = (DefaultTableModel) tblThanhToan.getModel();
        modelCT.setRowCount(0);
        modelTT.setRowCount(0);

        BigDecimal daThanhToan = BigDecimal.ZERO;
        try {
            List<ChiTietHoaDon> listCT = hoaDonDAO.getChiTietByHoaDon(hd.getMaHoaDon());
            for (ChiTietHoaDon ct : listCT) {
                modelCT.addRow(new Object[]{
                    ct.getMaChiTietHienThi(),
                    ct.getMoTa(),
                    ct.getSoLuong(),
                    formatTien(ct.getDonGia()),
                    formatTien(ct.getThanhTien())
                });
            }

            List<ThanhToan> listTT = hoaDonDAO.getThanhToanByHoaDon(hd.getMaHoaDon());
            for (ThanhToan tt : listTT) {
                modelTT.addRow(new Object[]{
                    tt.getMaThanhToanHienThi(),
                    formatDateTime(tt.getNgayThanhToan()),
                    formatTien(tt.getSoTien()),
                    tt.getPhuongThuc(),
                    tt.getTrangThai()
                });
                if (HoaDonDAO.TT_THANH_CONG.equals(tt.getTrangThai())) {
                    daThanhToan = daThanhToan.add(tt.getSoTien());
                }
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Không thể tải chi tiết hóa đơn " + hd.getMaHoaDonHienThi() + ".\nChi tiết: " + ex.getMessage(),
                    "Lỗi truy vấn",
                    JOptionPane.ERROR_MESSAGE
            );
        }

        BigDecimal tongTien = hd.getTongTien();
        BigDecimal conLai = tongTien.subtract(daThanhToan);
        if (conLai.compareTo(BigDecimal.ZERO) < 0) {
            conLai = BigDecimal.ZERO;
        }
        capNhatTongKet(tongTien, daThanhToan, conLai);
    }

    private void xoaChiTietHoaDon() {
        lblChiTietTitle.setText("Chi tiết hóa đơn (chưa chọn hóa đơn)");
        lblThanhToanTitle.setText("Lịch sử thanh toán (chưa chọn hóa đơn)");
        ((DefaultTableModel) tblChiTiet.getModel()).setRowCount(0);
        ((DefaultTableModel) tblThanhToan.getModel()).setRowCount(0);
        capNhatTongKet(BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO);
    }

    private void capNhatTongKet(BigDecimal tongTien, BigDecimal daThanhToan, BigDecimal conLai) {
        lblTongTien.setText("Tổng tiền: " + formatTien(tongTien));
        lblDaThanhToan.setText("Đã thanh toán: " + formatTien(daThanhToan));
        lblConLai.setText("Còn lại: " + formatTien(conLai));
    }

    private HoaDon getHoaDonDangChon() {
        int row = tblHoaDon.getSelectedRow();
        if (row < 0 || row >= danhSachHienThi.size()) {
            return null;
        }
        return danhSachHienThi.get(row);
    }

    private void xuLyThanhToan() {
        HoaDon hd = getHoaDonDangChon();
        if (hd == null) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một hóa đơn cần thanh toán.", "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (HoaDonDAO.TRANG_THAI_DA_HUY.equals(hd.getTrangThai())) {
            JOptionPane.showMessageDialog(this, "Hóa đơn " + hd.getMaHoaDonHienThi() + " đã bị hủy, không thể thanh toán.", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (HoaDonDAO.TRANG_THAI_DA_TT.equals(hd.getTrangThai())) {
            JOptionPane.showMessageDialog(this, "Hóa đơn " + hd.getMaHoaDonHienThi() + " đã được thanh toán đầy đủ.", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        BigDecimal daThanhToan;
        try {
            daThanhToan = hoaDonDAO.getTongDaThanhToan(hd.getMaHoaDon());
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Lỗi kiểm tra số tiền đã thanh toán: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        BigDecimal tongTien = hd.getTongTien();
        BigDecimal conLai = tongTien.subtract(daThanhToan);
        if (conLai.compareTo(BigDecimal.ZERO) <= 0) {
            int confirmZero = JOptionPane.showConfirmDialog(
                    this,
                   "Hóa đơn " + hd.getMaHoaDonHienThi() + " có số tiền còn lại bằng 0 đ.\n"
                        + "Xác nhận chuyển sang trạng thái 'Đã thanh toán'?",
                    "Xác nhận thanh toán",
                    JOptionPane.YES_NO_OPTION
            );
            if (confirmZero == JOptionPane.YES_OPTION) {
                try {
                    hoaDonDAO.thanhToanHoaDon(hd.getMaHoaDon(), BigDecimal.ZERO, (String) cboPhuongThuc.getSelectedItem());
                    taiDanhSachHoaDon(hd.getMaHoaDon());
                    JOptionPane.showMessageDialog(this, "Đã cập nhật trạng thái hóa đơn " + hd.getMaHoaDonHienThi() + " thành Đã thanh toán.");
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(this, "Không thể cập nhật hóa đơn: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
                }
            }
            return;
        }

        JComboBox<String> cboDialogPT = new JComboBox<>(new String[]{"Tiền mặt", "Chuyển khoản", "Thẻ"});
        cboDialogPT.setSelectedItem(cboPhuongThuc.getSelectedItem());
        JTextField txtSoTien = new JTextField(moneyFormatter.format(conLai), 16);

        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 6, 4, 6);
        gbc.anchor = GridBagConstraints.WEST;

        addFormRow(form, gbc, 0, "Mã hóa đơn:", new JLabel(hd.getMaHoaDonHienThi()));
        addFormRow(form, gbc, 1, "Hội viên:", new JLabel(hd.getTenHoiVien()));
        addFormRow(form, gbc, 2, "Tổng tiền:", new JLabel(formatTien(tongTien)));
        addFormRow(form, gbc, 3, "Đã thanh toán:", new JLabel(formatTien(daThanhToan)));

        JLabel lblConLaiVal = new JLabel(formatTien(conLai));
        lblConLaiVal.setFont(lblConLaiVal.getFont().deriveFont(Font.BOLD));
        lblConLaiVal.setForeground(new Color(185, 28, 28));
        addFormRow(form, gbc, 4, "Còn lại:", lblConLaiVal);
        addFormRow(form, gbc, 5, "Phương thức:", cboDialogPT);
        addFormRow(form, gbc, 6, "Số tiền thanh toán (đ):", txtSoTien);

        int option = JOptionPane.showConfirmDialog(
                this,
                form,
                "Thanh toán hóa đơn " + hd.getMaHoaDonHienThi(),
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );
        if (option != JOptionPane.OK_OPTION) {
            return;
        }

        BigDecimal soTien = parseTienVND(txtSoTien.getText());
        if (soTien == null || soTien.compareTo(BigDecimal.ZERO) <= 0) {
            JOptionPane.showMessageDialog(this, "Số tiền thanh toán không hợp lệ (ví dụ: 500000 hoặc 500.000).", "Dữ liệu không hợp lệ", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (soTien.compareTo(conLai) > 0) {
            JOptionPane.showMessageDialog(this, "Số tiền thanh toán không được lớn hơn số tiền còn lại (" + formatTien(conLai) + ").", "Dữ liệu không hợp lệ", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String phuongThuc = (String) cboDialogPT.getSelectedItem();
        cboPhuongThuc.setSelectedItem(phuongThuc);

        try {
            boolean daDu = hoaDonDAO.thanhToanHoaDon(hd.getMaHoaDon(), soTien, phuongThuc);
            taiDanhSachHoaDon(hd.getMaHoaDon());
            String msg = daDu
                   ? "Thanh toán thành công " + formatTien(soTien) + " (" + phuongThuc + ").\n"
                  + "Hóa đơn " + hd.getMaHoaDonHienThi() + " đã chuyển sang trạng thái 'Đã thanh toán'."
                    : "Đã ghi nhận thanh toán một phần " + formatTien(soTien) + " (" + phuongThuc + ") cho hóa đơn " + hd.getMaHoaDonHienThi() + ".";
            JOptionPane.showMessageDialog(this, msg, "Thành công", JOptionPane.INFORMATION_MESSAGE);
        } catch (SQLException ex) {
           JOptionPane.showMessageDialog(this,
        "Không thể thanh toán hóa đơn.\nChi tiết: " + ex.getMessage(),
        "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void xuLyHuyHoaDon() {
        HoaDon hd = getHoaDonDangChon();
        if (hd == null) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một hóa đơn cần hủy.", "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (HoaDonDAO.TRANG_THAI_DA_HUY.equals(hd.getTrangThai())) {
            JOptionPane.showMessageDialog(this, "Hóa đơn " + hd.getMaHoaDonHienThi() + " đã ở trạng thái Đã hủy.", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        if (HoaDonDAO.TRANG_THAI_DA_TT.equals(hd.getTrangThai())) {
            JOptionPane.showMessageDialog(this, "Hóa đơn đã thanh toán, không thể hủy trực tiếp.", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
            return;
        }

        JTextField txtLyDo = new JTextField(22);
        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 6, 4, 6);
        gbc.anchor = GridBagConstraints.WEST;
        addFormRow(form, gbc, 0, "Xác nhận hủy hóa đơn:", new JLabel(hd.getMaHoaDonHienThi() + " - " + hd.getTenHoiVien()));
        addFormRow(form, gbc, 1, "Lý do hủy (tùy chọn):", txtLyDo);

        int option = JOptionPane.showConfirmDialog(
                this,
                form,
                "Hủy hóa đơn " + hd.getMaHoaDonHienThi(),
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );
        if (option != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            hoaDonDAO.huyHoaDon(hd.getMaHoaDon(), txtLyDo.getText());
            taiDanhSachHoaDon(hd.getMaHoaDon());
            JOptionPane.showMessageDialog(this, "Đã hủy hóa đơn " + hd.getMaHoaDonHienThi() + ".", "Thành công", JOptionPane.INFORMATION_MESSAGE);
        } catch (SQLException ex) {
           JOptionPane.showMessageDialog(this,
                "Không thể hủy hóa đơn.\nChi tiết: " + ex.getMessage(),
                "Lỗi", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void addFormRow(JPanel panel, GridBagConstraints gbc, int row, String labelText, Component field) {
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.fill = GridBagConstraints.NONE;
        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Segoe UI", Font.BOLD, 12));
        label.setForeground(TEXT_BODY);
        panel.add(label, gbc);

        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(field, gbc);
    }

    private String formatTien(BigDecimal value) {
        if (value == null) {
            return "0 đ";
        }
        return moneyFormatter.format(value) + " đ";
    }

    private String formatDateTime(Timestamp ts) {
        return ts == null ? "" : dateTimeFormat.format(ts);
    }

    private BigDecimal parseTienVND(String raw) {
        if (raw == null) {
            return null;
        }
        String s = raw.trim()
                .replaceAll("(?i)vnd", "")
                .replace("đ", "")
                .replace("Đ", "")
                .replace(" ", "");
        if (s.isEmpty()) {
            return null;
        }
        try {
            if (s.matches("^\\d+$")) {
                return new BigDecimal(s);
            }
            if (s.matches("^\\d{1,3}(\\.\\d{3})+$")) {
                return new BigDecimal(s.replace(".", ""));
            }
            if (s.matches("^\\d{1,3}(,\\d{3})+$")) {
                return new BigDecimal(s.replace(",", ""));
            }
            if (s.matches("^\\d{1,3}(\\.\\d{3})+,\\d{1,2}$")) {
                return new BigDecimal(s.replace(".", "").replace(",", "."));
            }
            if (s.matches("^\\d+\\.\\d{1,2}$")) {
                return new BigDecimal(s);
            }
            if (s.matches("^\\d+,\\d{1,2}$")) {
                return new BigDecimal(s.replace(",", "."));
            }
        } catch (NumberFormatException ignored) {
            return null;
        }
        return null;
    }

    // ==================== CUSTOM UI HELPERS ====================

    private static void styleActionButton(JButton btn, Color normalBg, Color hoverBg, Icon icon) {
        btn.setUI(new BasicButtonUI() {
            @Override
            public void paint(Graphics g, JComponent c) {
                AbstractButton b = (AbstractButton) c;
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                ButtonModel m = b.getModel();
                Color fill;
                if (!b.isEnabled()) {
                    fill = new Color(148, 163, 184);
                } else if (m.isPressed()) {
                    fill = hoverBg.darker();
                } else if (m.isRollover()) {
                    fill = hoverBg;
                } else {
                    fill = normalBg;
                }
                g2.setColor(fill);
                g2.fillRoundRect(0, 0, c.getWidth(), c.getHeight(), 8, 8);
                g2.dispose();
                super.paint(g, c);
            }
        });
        btn.setForeground(Color.WHITE);
        btn.setBackground(normalBg);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setIcon(icon);
        btn.setIconTextGap(7);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setOpaque(false);
        btn.setRolloverEnabled(true);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder(7, 14, 7, 14));
        btn.setPreferredSize(null);
        Dimension natural = btn.getPreferredSize();
        btn.setPreferredSize(new Dimension(natural.width, 34));
    }

    private static class RoundedCardBorder extends AbstractBorder {

        private final Color borderColor;
        private final Color outerBg;
        private final int radius;

        RoundedCardBorder(Color borderColor, Color outerBg, int radius) {
            this.borderColor = borderColor;
            this.outerBg = outerBg;
            this.radius = radius;
        }

        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(outerBg);
            g2.fillRect(x, y, radius, radius);
            g2.fillRect(x + width - radius, y, radius, radius);
            g2.fillRect(x, y + height - radius, radius, radius);
            g2.fillRect(x + width - radius, y + height - radius, radius, radius);

            g2.setColor(c.getBackground());
            g2.fillRoundRect(x, y, width - 1, height - 1, radius, radius);

            g2.setColor(borderColor);
            g2.drawRoundRect(x, y, width - 1, height - 1, radius, radius);
            g2.dispose();
        }

        @Override
        public Insets getBorderInsets(Component c) {
            return new Insets(1, 1, 1, 1);
        }

        @Override
        public Insets getBorderInsets(Component c, Insets insets) {
            insets.set(1, 1, 1, 1);
            return insets;
        }
    }

    private static class SearchIconPaddingBorder extends AbstractBorder {

        private final int top;
        private final int left;
        private final int bottom;
        private final int right;

        SearchIconPaddingBorder(int top, int left, int bottom, int right) {
            this.top = top;
            this.left = left;
            this.bottom = bottom;
            this.right = right;
        }

        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(TEXT_MUTED);
            g2.setStroke(new BasicStroke(1.6f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            int cx = x + width - 18;
            int cy = y + height / 2 - 1;
            g2.drawOval(cx - 5, cy - 5, 9, 9);
            g2.drawLine(cx + 2, cy + 2, cx + 6, cy + 6);
            g2.dispose();
        }

        @Override
        public Insets getBorderInsets(Component c) {
            return new Insets(top, left, bottom, right);
        }

        @Override
        public Insets getBorderInsets(Component c, Insets insets) {
            insets.set(top, left, bottom, right);
            return insets;
        }
    }

    private static class HeaderCellRenderer extends DefaultTableCellRenderer {

        private final int align;

        HeaderCellRenderer(int align) {
            this.align = align;
            setHorizontalAlignment(align);
        }

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            JLabel lbl = (JLabel) super.getTableCellRendererComponent(table, value, false, false, row, column);
            lbl.setFont(new Font("Segoe UI", Font.BOLD, 12));
            lbl.setForeground(TEXT_BODY);
            lbl.setBackground(HEADER_BG);
            lbl.setOpaque(true);
            lbl.setHorizontalAlignment(align);
            lbl.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER_CARD),
                    BorderFactory.createEmptyBorder(0, 10, 0, 10)
            ));
            return lbl;
        }
    }

    private static class PaddedCellRenderer extends DefaultTableCellRenderer {

        private final int align;

        PaddedCellRenderer(int align) {
            this.align = align;
            setHorizontalAlignment(align);
        }

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            JLabel lbl = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, false, row, column);
            lbl.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            lbl.setForeground(TEXT_DARK);
            lbl.setBackground(isSelected ? ROW_SELECTED : Color.WHITE);
            lbl.setHorizontalAlignment(align);
            lbl.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
            return lbl;
        }
    }

    private static class StatusBadgeRenderer extends DefaultTableCellRenderer {

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            String status = value == null ? "" : value.toString();
            Color bgPill = new Color(241, 245, 249);
            Color fgPill = TEXT_BODY;

            if (HoaDonDAO.TRANG_THAI_DA_TT.equals(status) || HoaDonDAO.TT_THANH_CONG.equals(status)) {
                bgPill = new Color(220, 252, 231);
                fgPill = new Color(22, 101, 52);
            } else if (HoaDonDAO.TRANG_THAI_CHUA_TT.equals(status)) {
                bgPill = new Color(254, 243, 199);
                fgPill = new Color(146, 64, 14);
            } else if (HoaDonDAO.TRANG_THAI_DA_HUY.equals(status) || HoaDonDAO.TT_THAT_BAI.equals(status)) {
                bgPill = new Color(254, 226, 226);
                fgPill = new Color(153, 27, 27);
            } else if (HoaDonDAO.TT_HOAN_TIEN.equals(status)) {
                bgPill = new Color(224, 231, 255);
                fgPill = new Color(55, 48, 163);
            }

            final Color rowBg = isSelected ? ROW_SELECTED : Color.WHITE;
            final Color pillBgFinal = bgPill;
            final Color pillFgFinal = fgPill;

            JLabel pill = new JLabel(status, SwingConstants.CENTER) {
                @Override
                protected void paintComponent(Graphics g) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2.setColor(rowBg);
                    g2.fillRect(0, 0, getWidth(), getHeight());

                    FontMetrics fm = g2.getFontMetrics(getFont());
                    int tw = fm.stringWidth(getText());
                    int pw = Math.min(getWidth() - 12, tw + 18);
                    int ph = 22;
                    int px = (getWidth() - pw) / 2;
                    int py = (getHeight() - ph) / 2;

                    g2.setColor(pillBgFinal);
                    g2.fillRoundRect(px, py, pw, ph, 12, 12);
                    g2.dispose();
                    super.paintComponent(g);
                }
            };
            pill.setOpaque(false);
            pill.setFont(new Font("Segoe UI", Font.BOLD, 11));
            pill.setForeground(pillFgFinal);
            return pill;
        }
    }

    private static class CardIcon implements Icon {

        @Override
        public void paintIcon(Component c, Graphics g, int x, int y) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(Color.WHITE);
            g2.setStroke(new BasicStroke(1.5f));
            g2.drawRoundRect(x + 1, y + 3, 14, 10, 2, 2);
            g2.fillRect(x + 1, y + 6, 14, 2);
            g2.dispose();
        }

        @Override
        public int getIconWidth() {
            return 16;
        }

        @Override
        public int getIconHeight() {
            return 16;
        }
    }

    private static class CancelIcon implements Icon {

        @Override
        public void paintIcon(Component c, Graphics g, int x, int y) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(Color.WHITE);
            g2.setStroke(new BasicStroke(1.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g2.drawOval(x + 1, y + 1, 13, 13);
            g2.drawLine(x + 5, y + 5, x + 10, y + 10);
            g2.drawLine(x + 10, y + 5, x + 5, y + 10);
            g2.dispose();
        }

        @Override
        public int getIconWidth() {
            return 16;
        }

        @Override
        public int getIconHeight() {
            return 16;
        }
    }

    private static class RefreshIcon implements Icon {

        @Override
        public void paintIcon(Component c, Graphics g, int x, int y) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(Color.WHITE);
            g2.setStroke(new BasicStroke(1.6f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g2.drawArc(x + 2, y + 2, 11, 11, 40, 285);
            g2.drawLine(x + 12, y + 2, x + 13, y + 6);
            g2.drawLine(x + 13, y + 6, x + 9, y + 6);
            g2.dispose();
        }

        @Override
        public int getIconWidth() {
            return 16;
        }

        @Override
        public int getIconHeight() {
            return 16;
        }
    }

    // ==================== NETBEANS GENERATED CODE ====================

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlRoot = new javax.swing.JPanel();
        pnlTop = new javax.swing.JPanel();
        pnlHeader = new javax.swing.JPanel();
        lblTitle = new javax.swing.JLabel();
        lblBreadcrumb = new javax.swing.JLabel();
        pnlToolbar = new javax.swing.JPanel();
        pnlToolbarLeft = new javax.swing.JPanel();
        pnlFilterStatus = new javax.swing.JPanel();
        lblLocTrangThai = new javax.swing.JLabel();
        cboLocTrangThai = new javax.swing.JComboBox<>();
        pnlPaymentMethod = new javax.swing.JPanel();
        lblPhuongThuc = new javax.swing.JLabel();
        cboPhuongThuc = new javax.swing.JComboBox<>();
        pnlButtonsWrap = new javax.swing.JPanel();
        lblBtnSpacer = new javax.swing.JLabel();
        pnlButtons = new javax.swing.JPanel();
        btnThanhToan = new javax.swing.JButton();
        btnHuy = new javax.swing.JButton();
        btnLamMoi = new javax.swing.JButton();
        pnlSearchWrap = new javax.swing.JPanel();
        lblSearchSpacer = new javax.swing.JLabel();
        txtTimKiem = new javax.swing.JTextField();
        pnlInvoicesCard = new javax.swing.JPanel();
        lblTableTitle = new javax.swing.JLabel();
        scrHoaDon = new javax.swing.JScrollPane();
        tblHoaDon = new javax.swing.JTable();
        pnlBottomCard = new javax.swing.JPanel();
        tabDetails = new javax.swing.JTabbedPane();
        pnlTabChiTiet = new javax.swing.JPanel();
        lblChiTietTitle = new javax.swing.JLabel();
        scrChiTiet = new javax.swing.JScrollPane();
        tblChiTiet = new javax.swing.JTable();
        pnlTabThanhToan = new javax.swing.JPanel();
        lblThanhToanTitle = new javax.swing.JLabel();
        scrThanhToan = new javax.swing.JScrollPane();
        tblThanhToan = new javax.swing.JTable();
        pnlSummary = new javax.swing.JPanel();
        lblTongTien = new javax.swing.JLabel();
        lblSep1 = new javax.swing.JLabel();
        lblDaThanhToan = new javax.swing.JLabel();
        lblSep2 = new javax.swing.JLabel();
        lblConLai = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Quản lý Hóa đơn và Thanh toán");
        setBackground(new java.awt.Color(241, 245, 249));
        setMinimumSize(new java.awt.Dimension(980, 650));

        pnlRoot.setBackground(new java.awt.Color(241, 245, 249));
        pnlRoot.setPreferredSize(new java.awt.Dimension(1180, 730));
        pnlRoot.setLayout(new java.awt.BorderLayout(0, 14));

        pnlTop.setBackground(new java.awt.Color(241, 245, 249));
        pnlTop.setLayout(new java.awt.BorderLayout(0, 12));

        pnlHeader.setBackground(new java.awt.Color(241, 245, 249));
        pnlHeader.setLayout(new java.awt.BorderLayout(0, 4));

        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(15, 23, 42));
        lblTitle.setText("HÓA ĐƠN VÀ THANH TOÁN");
        pnlHeader.add(lblTitle, java.awt.BorderLayout.NORTH);

        lblBreadcrumb.setForeground(new java.awt.Color(100, 116, 139));
        lblBreadcrumb.setText("Trang chủ  /  Hóa đơn và thanh toán");
        pnlHeader.add(lblBreadcrumb, java.awt.BorderLayout.SOUTH);

        pnlTop.add(pnlHeader, java.awt.BorderLayout.NORTH);

        pnlToolbar.setBackground(new java.awt.Color(255, 255, 255));
        pnlToolbar.setLayout(new java.awt.BorderLayout(12, 0));

        pnlToolbarLeft.setBackground(new java.awt.Color(255, 255, 255));
        pnlToolbarLeft.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 12, 0));

        pnlFilterStatus.setBackground(new java.awt.Color(255, 255, 255));
        pnlFilterStatus.setLayout(new java.awt.BorderLayout(0, 4));

        lblLocTrangThai.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblLocTrangThai.setForeground(new java.awt.Color(51, 65, 85));
        lblLocTrangThai.setText("Lọc trạng thái:");
        pnlFilterStatus.add(lblLocTrangThai, java.awt.BorderLayout.NORTH);

        cboLocTrangThai.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cboLocTrangThai.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tất cả", "Chưa thanh toán", "Đã thanh toán", "Đã hủy" }));
        cboLocTrangThai.setPreferredSize(new java.awt.Dimension(142, 34));
        cboLocTrangThai.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboLocTrangThaiActionPerformed(evt);
            }
        });
        pnlFilterStatus.add(cboLocTrangThai, java.awt.BorderLayout.CENTER);

        pnlToolbarLeft.add(pnlFilterStatus);

        pnlPaymentMethod.setBackground(new java.awt.Color(255, 255, 255));
        pnlPaymentMethod.setLayout(new java.awt.BorderLayout(0, 4));

        lblPhuongThuc.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblPhuongThuc.setForeground(new java.awt.Color(51, 65, 85));
        lblPhuongThuc.setText("Phương thức:");
        pnlPaymentMethod.add(lblPhuongThuc, java.awt.BorderLayout.NORTH);

        cboPhuongThuc.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cboPhuongThuc.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tiền mặt", "Chuyển khoản", "Thẻ" }));
        cboPhuongThuc.setPreferredSize(new java.awt.Dimension(130, 34));
        pnlPaymentMethod.add(cboPhuongThuc, java.awt.BorderLayout.CENTER);

        pnlToolbarLeft.add(pnlPaymentMethod);

        pnlButtonsWrap.setBackground(new java.awt.Color(255, 255, 255));
        pnlButtonsWrap.setLayout(new java.awt.BorderLayout(0, 4));

        lblBtnSpacer.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblBtnSpacer.setText(" ");
        pnlButtonsWrap.add(lblBtnSpacer, java.awt.BorderLayout.NORTH);

        pnlButtons.setBackground(new java.awt.Color(255, 255, 255));
        pnlButtons.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 8, 0));

        btnThanhToan.setBackground(new java.awt.Color(31, 160, 73));
        btnThanhToan.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnThanhToan.setForeground(new java.awt.Color(255, 255, 255));
        btnThanhToan.setText("Thanh toán hóa đơn");
        btnThanhToan.setPreferredSize(new java.awt.Dimension(182, 34));
        btnThanhToan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnThanhToanActionPerformed(evt);
            }
        });
        pnlButtons.add(btnThanhToan);

        btnHuy.setBackground(new java.awt.Color(220, 53, 69));
        btnHuy.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnHuy.setForeground(new java.awt.Color(255, 255, 255));
        btnHuy.setText("Hủy hóa đơn");
        btnHuy.setPreferredSize(new java.awt.Dimension(136, 34));
        btnHuy.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHuyActionPerformed(evt);
            }
        });
        pnlButtons.add(btnHuy);

        btnLamMoi.setBackground(new java.awt.Color(108, 117, 125));
        btnLamMoi.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnLamMoi.setForeground(new java.awt.Color(255, 255, 255));
        btnLamMoi.setText("Làm mới");
        btnLamMoi.setPreferredSize(new java.awt.Dimension(112, 34));
        btnLamMoi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLamMoiActionPerformed(evt);
            }
        });
        pnlButtons.add(btnLamMoi);

        pnlButtonsWrap.add(pnlButtons, java.awt.BorderLayout.CENTER);

        pnlToolbarLeft.add(pnlButtonsWrap);

        pnlToolbar.add(pnlToolbarLeft, java.awt.BorderLayout.WEST);

        pnlSearchWrap.setBackground(new java.awt.Color(255, 255, 255));
        pnlSearchWrap.setLayout(new java.awt.BorderLayout(0, 4));

        lblSearchSpacer.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblSearchSpacer.setText(" ");
        pnlSearchWrap.add(lblSearchSpacer, java.awt.BorderLayout.NORTH);

        txtTimKiem.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtTimKiem.setPreferredSize(new java.awt.Dimension(215, 34));
        txtTimKiem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTimKiemActionPerformed(evt);
            }
        });
        pnlSearchWrap.add(txtTimKiem, java.awt.BorderLayout.CENTER);

        pnlToolbar.add(pnlSearchWrap, java.awt.BorderLayout.EAST);

        pnlTop.add(pnlToolbar, java.awt.BorderLayout.CENTER);

        pnlRoot.add(pnlTop, java.awt.BorderLayout.NORTH);

        pnlInvoicesCard.setBackground(new java.awt.Color(255, 255, 255));
        pnlInvoicesCard.setLayout(new java.awt.BorderLayout(0, 10));

        lblTableTitle.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        lblTableTitle.setForeground(new java.awt.Color(15, 23, 42));
        lblTableTitle.setText("Danh sách hóa đơn");
        pnlInvoicesCard.add(lblTableTitle, java.awt.BorderLayout.NORTH);

        tblHoaDon.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã HĐ", "Hội viên", "Nhân viên lập", "Ngày lập", "Tổng tiền", "Trạng thái", "Ghi chú"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblHoaDon.setRowHeight(34);
        scrHoaDon.setViewportView(tblHoaDon);

        pnlInvoicesCard.add(scrHoaDon, java.awt.BorderLayout.CENTER);

        pnlRoot.add(pnlInvoicesCard, java.awt.BorderLayout.CENTER);

        pnlBottomCard.setBackground(new java.awt.Color(255, 255, 255));
        pnlBottomCard.setPreferredSize(new java.awt.Dimension(1090, 265));
        pnlBottomCard.setLayout(new java.awt.BorderLayout(0, 8));

        tabDetails.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N

        pnlTabChiTiet.setBackground(new java.awt.Color(255, 255, 255));
        pnlTabChiTiet.setLayout(new java.awt.BorderLayout(0, 8));

        lblChiTietTitle.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblChiTietTitle.setForeground(new java.awt.Color(15, 23, 42));
        lblChiTietTitle.setText("Chi tiết của hóa đơn");
        pnlTabChiTiet.add(lblChiTietTitle, java.awt.BorderLayout.NORTH);

        tblChiTiet.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã CT", "Mô tả dịch vụ / Gói tập", "Số lượng", "Đơn giá", "Thành tiền"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblChiTiet.setRowHeight(34);
        scrChiTiet.setViewportView(tblChiTiet);

        pnlTabChiTiet.add(scrChiTiet, java.awt.BorderLayout.CENTER);

        tabDetails.addTab("Chi tiết hóa đơn", pnlTabChiTiet);

        pnlTabThanhToan.setBackground(new java.awt.Color(255, 255, 255));
        pnlTabThanhToan.setLayout(new java.awt.BorderLayout(0, 8));

        lblThanhToanTitle.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblThanhToanTitle.setForeground(new java.awt.Color(15, 23, 42));
        lblThanhToanTitle.setText("Lịch sử thanh toán của hóa đơn");
        pnlTabThanhToan.add(lblThanhToanTitle, java.awt.BorderLayout.NORTH);

        tblThanhToan.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã TT", "Ngày thanh toán", "Số tiền", "Phương thức", "Trạng thái"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblThanhToan.setRowHeight(34);
        scrThanhToan.setViewportView(tblThanhToan);

        pnlTabThanhToan.add(scrThanhToan, java.awt.BorderLayout.CENTER);

        tabDetails.addTab("Lịch sử thanh toán", pnlTabThanhToan);

        pnlBottomCard.add(tabDetails, java.awt.BorderLayout.CENTER);

        pnlSummary.setBackground(new java.awt.Color(255, 255, 255));
        pnlSummary.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 14, 4));

        lblTongTien.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblTongTien.setForeground(new java.awt.Color(15, 23, 42));
        lblTongTien.setText("Tổng tiền: 0 đ");
        pnlSummary.add(lblTongTien);

        lblSep1.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblSep1.setForeground(new java.awt.Color(203, 213, 225));
        lblSep1.setText("|");
        pnlSummary.add(lblSep1);

        lblDaThanhToan.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblDaThanhToan.setForeground(new java.awt.Color(15, 23, 42));
        lblDaThanhToan.setText("Đã thanh toán: 0 đ");
        pnlSummary.add(lblDaThanhToan);

        lblSep2.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblSep2.setForeground(new java.awt.Color(203, 213, 225));
        lblSep2.setText("|");
        pnlSummary.add(lblSep2);

        lblConLai.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblConLai.setForeground(new java.awt.Color(15, 23, 42));
        lblConLai.setText("Còn lại: 0 đ");
        pnlSummary.add(lblConLai);

        pnlBottomCard.add(pnlSummary, java.awt.BorderLayout.SOUTH);

        pnlRoot.add(pnlBottomCard, java.awt.BorderLayout.SOUTH);

        getContentPane().add(pnlRoot, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void cboLocTrangThaiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboLocTrangThaiActionPerformed
        if (suppressingFilter) {
            return;
        }
        HoaDon current = getHoaDonDangChon();
        taiDanhSachHoaDon(current == null ? null : current.getMaHoaDon());
    }//GEN-LAST:event_cboLocTrangThaiActionPerformed

    private void btnThanhToanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThanhToanActionPerformed
        xuLyThanhToan();
    }//GEN-LAST:event_btnThanhToanActionPerformed

    private void btnHuyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHuyActionPerformed
        xuLyHuyHoaDon();
    }//GEN-LAST:event_btnHuyActionPerformed

    private void btnLamMoiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLamMoiActionPerformed
        suppressingFilter = true;
        cboLocTrangThai.setSelectedIndex(0);
        cboPhuongThuc.setSelectedIndex(0);
        showingPlaceholder = true;
        txtTimKiem.setText(SEARCH_PLACEHOLDER);
        txtTimKiem.setForeground(TEXT_MUTED);
        suppressingFilter = false;
        taiDanhSachHoaDon(null);
    }//GEN-LAST:event_btnLamMoiActionPerformed

    private void txtTimKiemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTimKiemActionPerformed
        locVaHienThi();
    }//GEN-LAST:event_txtTimKiemActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnHuy;
    private javax.swing.JButton btnLamMoi;
    private javax.swing.JButton btnThanhToan;
    private javax.swing.JComboBox<String> cboLocTrangThai;
    private javax.swing.JComboBox<String> cboPhuongThuc;
    private javax.swing.JLabel lblBreadcrumb;
    private javax.swing.JLabel lblBtnSpacer;
    private javax.swing.JLabel lblChiTietTitle;
    private javax.swing.JLabel lblConLai;
    private javax.swing.JLabel lblDaThanhToan;
    private javax.swing.JLabel lblLocTrangThai;
    private javax.swing.JLabel lblPhuongThuc;
    private javax.swing.JLabel lblSearchSpacer;
    private javax.swing.JLabel lblSep1;
    private javax.swing.JLabel lblSep2;
    private javax.swing.JLabel lblTableTitle;
    private javax.swing.JLabel lblThanhToanTitle;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblTongTien;
    private javax.swing.JPanel pnlBottomCard;
    private javax.swing.JPanel pnlButtons;
    private javax.swing.JPanel pnlButtonsWrap;
    private javax.swing.JPanel pnlFilterStatus;
    private javax.swing.JPanel pnlHeader;
    private javax.swing.JPanel pnlInvoicesCard;
    private javax.swing.JPanel pnlPaymentMethod;
    private javax.swing.JPanel pnlRoot;
    private javax.swing.JPanel pnlSearchWrap;
    private javax.swing.JPanel pnlSummary;
    private javax.swing.JPanel pnlTabChiTiet;
    private javax.swing.JPanel pnlTabThanhToan;
    private javax.swing.JPanel pnlToolbar;
    private javax.swing.JPanel pnlToolbarLeft;
    private javax.swing.JPanel pnlTop;
    private javax.swing.JScrollPane scrChiTiet;
    private javax.swing.JScrollPane scrHoaDon;
    private javax.swing.JScrollPane scrThanhToan;
    private javax.swing.JTabbedPane tabDetails;
    private javax.swing.JTable tblChiTiet;
    private javax.swing.JTable tblHoaDon;
    private javax.swing.JTable tblThanhToan;
    private javax.swing.JTextField txtTimKiem;
    // End of variables declaration//GEN-END:variables
}
