package com.mycompany.quanlygym.view;

import com.mycompany.quanlygym.connection.DBConnection;
import com.mycompany.quanlygym.view.HoaDon;
import com.mycompany.quanlygym.view.ChiTietHoaDon;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO xu ly Hoa don, Chi tiet hoa don va Lich su thanh toan tren SQL Server.
 */
public class HoaDonDAO {

    public static final String TRANG_THAI_TAT_CA = "Tất cả";
    public static final String TRANG_THAI_CHUA_TT = "Chưa thanh toán";
    public static final String TRANG_THAI_DA_TT = "Đã thanh toán";
    public static final String TRANG_THAI_DA_HUY = "Đã hủy";

    public static final String TT_THANH_CONG = "Thành công";
    public static final String TT_THAT_BAI = "Thất bại";
    public static final String TT_HOAN_TIEN = "Hoàn tiền";

    public List<HoaDon> getDanhSachHoaDon(String trangThaiLoc) throws SQLException {
        List<HoaDon> list = new ArrayList<>();
        boolean locTheoTrangThai = trangThaiLoc != null
                && !trangThaiLoc.isBlank()
                && !TRANG_THAI_TAT_CA.equals(trangThaiLoc);

        StringBuilder sql = new StringBuilder();
        sql.append("SELECT hd.MaHoaDon, hd.MaHoiVien, hv.HoTen AS TenHoiVien, ");
        sql.append("       hd.MaNhanVien, nv.HoTen AS TenNhanVien, ");
        sql.append("       hd.NgayLap, hd.TongTien, hd.TrangThai, hd.GhiChu ");
        sql.append("FROM dbo.HoaDon hd ");
        sql.append("INNER JOIN dbo.HoiVien hv ON hv.MaHoiVien = hd.MaHoiVien ");
        sql.append("INNER JOIN dbo.NhanVien nv ON nv.MaNhanVien = hd.MaNhanVien ");
        if (locTheoTrangThai) {
            sql.append("WHERE hd.TrangThai = ? ");
        }
        sql.append("ORDER BY hd.MaHoaDon ASC");

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {
            if (locTheoTrangThai) {
                ps.setNString(1, trangThaiLoc);
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new HoaDon(
                            rs.getInt("MaHoaDon"),
                            rs.getInt("MaHoiVien"),
                            rs.getNString("TenHoiVien"),
                            rs.getInt("MaNhanVien"),
                            rs.getNString("TenNhanVien"),
                            rs.getTimestamp("NgayLap"),
                            safeBigDecimal(rs.getBigDecimal("TongTien")),
                            rs.getNString("TrangThai"),
                            rs.getNString("GhiChu")
                    ));
                }
            }
        }
        return list;
    }

    public List<ChiTietHoaDon> getChiTietByHoaDon(int maHoaDon) throws SQLException {
        List<ChiTietHoaDon> list = new ArrayList<>();
        String sql = "SELECT MaChiTiet, MaHoaDon, MaGoiTap, MoTa, SoLuong, DonGia, ThanhTien "
                + "FROM dbo.ChiTietHoaDon "
                + "WHERE MaHoaDon = ? "
                + "ORDER BY MaChiTiet ASC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, maHoaDon);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Object rawGoiTap = rs.getObject("MaGoiTap");
                    Integer maGoiTap = (rawGoiTap == null) ? null : rs.getInt("MaGoiTap");
                    list.add(new ChiTietHoaDon(
                            rs.getInt("MaChiTiet"),
                            rs.getInt("MaHoaDon"),
                            maGoiTap,
                            rs.getNString("MoTa"),
                            rs.getInt("SoLuong"),
                            safeBigDecimal(rs.getBigDecimal("DonGia")),
                            safeBigDecimal(rs.getBigDecimal("ThanhTien"))
                    ));
                }
            }
        }
        return list;
    }

    public List<ThanhToan> getThanhToanByHoaDon(int maHoaDon) throws SQLException {
        List<ThanhToan> list = new ArrayList<>();
        String sql = "SELECT MaThanhToan, MaHoaDon, NgayThanhToan, SoTien, PhuongThuc, TrangThai "
                + "FROM dbo.ThanhToan "
                + "WHERE MaHoaDon = ? "
                + "ORDER BY MaThanhToan ASC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, maHoaDon);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new ThanhToan(
                            rs.getInt("MaThanhToan"),
                            rs.getInt("MaHoaDon"),
                            rs.getTimestamp("NgayThanhToan"),
                            safeBigDecimal(rs.getBigDecimal("SoTien")),
                            rs.getNString("PhuongThuc"),
                            rs.getNString("TrangThai")
                    ));
                }
            }
        }
        return list;
    }

    public BigDecimal getTongDaThanhToan(int maHoaDon) throws SQLException {
        String sql = "SELECT COALESCE(SUM(SoTien), 0) AS DaThanhToan "
                + "FROM dbo.ThanhToan "
                + "WHERE MaHoaDon = ? AND TrangThai = N'Thành công'";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, maHoaDon);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return safeBigDecimal(rs.getBigDecimal("DaThanhToan"));
                }
            }
        }
        return BigDecimal.ZERO;
    }

    /**
     * Ghi nhan thanh toan trong mot transaction.
     * Tra ve true neu hoa don da duoc thanh toan du va chuyen trang thai "Đã thanh toán".
     */
    public boolean thanhToanHoaDon(int maHoaDon, BigDecimal soTien, String phuongThuc) throws SQLException {
        if (!"Tiền mặt".equals(phuongThuc)
                && !"Chuyển khoản".equals(phuongThuc)
                && !"Thẻ".equals(phuongThuc)) {
            throw new SQLException("Phương thức thanh toán không hợp lệ: " + phuongThuc);
        }

        String sqlLock = "SELECT TongTien, TrangThai FROM dbo.HoaDon WITH (UPDLOCK, ROWLOCK) WHERE MaHoaDon = ?";
        String sqlSum = "SELECT COALESCE(SUM(SoTien), 0) AS DaThanhToan "
                + "FROM dbo.ThanhToan WHERE MaHoaDon = ? AND TrangThai = N'Thành công'";
        String sqlInsertTT = "INSERT INTO dbo.ThanhToan (MaHoaDon, NgayThanhToan, SoTien, PhuongThuc, TrangThai) "
                + "VALUES (?, GETDATE(), ?, ?, N'Thành công')";
        String sqlUpdateHD = "UPDATE dbo.HoaDon SET TrangThai = N'Đã thanh toán' WHERE MaHoaDon = ?";

        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false);

            BigDecimal tongTien;
            String trangThai;
            try (PreparedStatement ps = conn.prepareStatement(sqlLock)) {
                ps.setInt(1, maHoaDon);
                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next()) {
                        throw new SQLException("Không tìm thấy hóa đơn trong cơ sở dữ liệu.");
                    }
                    tongTien = safeBigDecimal(rs.getBigDecimal("TongTien"));
                    trangThai = rs.getNString("TrangThai");
                }
            }

            if (TRANG_THAI_DA_HUY.equals(trangThai)) {
                throw new SQLException("Hóa đơn đã bị hủy, không thể thanh toán.");
            }
            if (TRANG_THAI_DA_TT.equals(trangThai)) {
                throw new SQLException("Hóa đơn đã được thanh toán đầy đủ.");
            }

            BigDecimal daThanhToan = BigDecimal.ZERO;
            try (PreparedStatement ps = conn.prepareStatement(sqlSum)) {
                ps.setInt(1, maHoaDon);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        daThanhToan = safeBigDecimal(rs.getBigDecimal("DaThanhToan"));
                    }
                }
            }

            BigDecimal conLai = tongTien.subtract(daThanhToan);
            if (conLai.compareTo(BigDecimal.ZERO) <= 0) {
                try (PreparedStatement ps = conn.prepareStatement(sqlUpdateHD)) {
                    ps.setInt(1, maHoaDon);
                    ps.executeUpdate();
                }
                conn.commit();
                return true;
            }

            if (soTien == null || soTien.compareTo(BigDecimal.ZERO) <= 0) {
                throw new SQLException("Số tiền thanh toán phải lớn hơn 0.");
            }
            if (soTien.compareTo(conLai) > 0) {
                throw new SQLException("Số tiền thanh toán vượt quá số tiền còn lại.");
            }

            try (PreparedStatement ps = conn.prepareStatement(sqlInsertTT)) {
                ps.setInt(1, maHoaDon);
                ps.setBigDecimal(2, soTien);
                ps.setNString(3, phuongThuc);
                ps.executeUpdate();
            }

            boolean daThanhToanDu = daThanhToan.add(soTien).compareTo(tongTien) >= 0;
            if (daThanhToanDu) {
                try (PreparedStatement ps = conn.prepareStatement(sqlUpdateHD)) {
                    ps.setInt(1, maHoaDon);
                    ps.executeUpdate();
                }
            }

            conn.commit();
            return daThanhToanDu;
        } catch (SQLException ex) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ignored) {
                }
            }
            throw ex;
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException ignored) {
                }
            }
        }
    }

    /**
     * Huy hoa don chua phat sinh thanh toan thanh cong.
     */
    public void huyHoaDon(int maHoaDon, String lyDo) throws SQLException {
        String sqlLock = "SELECT TrangThai, GhiChu FROM dbo.HoaDon WITH (UPDLOCK, ROWLOCK) WHERE MaHoaDon = ?";
        String sqlSum = "SELECT COALESCE(SUM(SoTien), 0) AS DaThanhToan "
                + "FROM dbo.ThanhToan WHERE MaHoaDon = ? AND TrangThai = N'Thành công'";
        String sqlUpdate = "UPDATE dbo.HoaDon SET TrangThai = N'Đã hủy', GhiChu = ? WHERE MaHoaDon = ?";

        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false);

            String trangThai;
            String ghiChuCu;
            try (PreparedStatement ps = conn.prepareStatement(sqlLock)) {
                ps.setInt(1, maHoaDon);
                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next()) {
                        throw new SQLException("Không tìm thấy hóa đơn trong cơ sở dữ liệu.");
                    }
                    trangThai = rs.getNString("TrangThai");
                    ghiChuCu = rs.getNString("GhiChu");
                }
            }

            if (TRANG_THAI_DA_HUY.equals(trangThai)) {
                throw new SQLException("Hóa đơn này đã ở trạng thái Đã hủy.");
            }
            if (TRANG_THAI_DA_TT.equals(trangThai)) {
                throw new SQLException("Hóa đơn đã thanh toán, không thể hủy trực tiếp.");
            }

            BigDecimal daThanhToan = BigDecimal.ZERO;
            try (PreparedStatement ps = conn.prepareStatement(sqlSum)) {
                ps.setInt(1, maHoaDon);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        daThanhToan = safeBigDecimal(rs.getBigDecimal("DaThanhToan"));
                    }
                }
            }

            if (daThanhToan.compareTo(BigDecimal.ZERO) > 0) {
                throw new SQLException("Hóa đơn đã phát sinh giao dịch thanh toán thành công, không thể hủy trực tiếp.");
            }

            String ghiChuMoi = ghepGhiChuHuy(ghiChuCu, lyDo);
            try (PreparedStatement ps = conn.prepareStatement(sqlUpdate)) {
                ps.setNString(1, ghiChuMoi);
                ps.setInt(2, maHoaDon);
                ps.executeUpdate();
            }

            conn.commit();
        } catch (SQLException ex) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ignored) {
                }
            }
            throw ex;
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException ignored) {
                }
            }
        }
    }

    private String ghepGhiChuHuy(String ghiChuCu, String lyDo) {
        String cleanLyDo = lyDo == null ? "" : lyDo.trim();
        String cleanCu = ghiChuCu == null ? "" : ghiChuCu.trim();
        String result;
        if (cleanLyDo.isEmpty()) {
            result = cleanCu;
        } else if (cleanCu.isEmpty()) {
            result = cleanLyDo;
        } else {
            result = cleanCu + " | Lý do hủy: " + cleanLyDo;
        }
        if (result.length() > 255) {
            return result.substring(0, 255);
        }
        return result;
    }

    private BigDecimal safeBigDecimal(BigDecimal value) {
        return value == null ? BigDecimal.ZERO : value;
    }
}
