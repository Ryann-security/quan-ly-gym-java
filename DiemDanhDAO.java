package com.mycompany.quanlygym.view;


import com.mycompany.quanlygym.connection.DBConnection;
import com.mycompany.quanlygym.view.DiemDanh;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class DiemDanhDAO {

    public List<DiemDanh> getPage(String keyword, int page, int pageSize) throws SQLException {
        List<DiemDanh> list = new ArrayList<>();
        String kw = keyword == null ? "" : keyword.trim();
        int offset = (page - 1) * pageSize;

        String sql = """
            SELECT dd.MaDiemDanh, dd.MaHoiVien, hv.HoTen, dd.MaLichTap,
                   dd.ThoiGianDiemDanh, dd.TrangThai, dd.GhiChu
            FROM dbo.DiemDanh dd
            INNER JOIN dbo.HoiVien hv ON dd.MaHoiVien = hv.MaHoiVien
            WHERE (? = '' OR hv.HoTen LIKE ? OR CAST(dd.MaHoiVien AS VARCHAR(20)) = ?)
            ORDER BY dd.MaDiemDanh DESC
            OFFSET ? ROWS FETCH NEXT ? ROWS ONLY
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, kw);
            ps.setNString(2, "%" + kw + "%");
            ps.setString(3, kw);
            ps.setInt(4, offset);
            ps.setInt(5, pageSize);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Integer maLich = rs.getObject("MaLichTap") != null ? rs.getInt("MaLichTap") : null;
                    list.add(new DiemDanh(
                            rs.getInt("MaDiemDanh"),
                            rs.getInt("MaHoiVien"),
                            rs.getNString("HoTen"),
                            maLich,
                            rs.getTimestamp("ThoiGianDiemDanh"),
                            rs.getNString("TrangThai"),
                            rs.getNString("GhiChu")
                    ));
                }
            }
        }
        return list;
    }

    public int countAll(String keyword) throws SQLException {
        String kw = keyword == null ? "" : keyword.trim();
        String sql = """
            SELECT COUNT(*)
            FROM dbo.DiemDanh dd
            INNER JOIN dbo.HoiVien hv ON dd.MaHoiVien = hv.MaHoiVien
            WHERE (? = '' OR hv.HoTen LIKE ? OR CAST(dd.MaHoiVien AS VARCHAR(20)) = ?)
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, kw);
            ps.setNString(2, "%" + kw + "%");
            ps.setString(3, kw);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        }
    }

    public boolean insert(DiemDanh dd) throws SQLException {
        String sql = """
            INSERT INTO dbo.DiemDanh (MaHoiVien, MaLichTap, TrangThai, GhiChu)
            VALUES (?, ?, ?, ?)
        """;
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, dd.getMaHoiVien());
            if (dd.getMaLichTap() == null) {
                ps.setNull(2, Types.INTEGER);
            } else {
                ps.setInt(2, dd.getMaLichTap());
            }
            ps.setNString(3, dd.getTrangThai());
            ps.setNString(4, dd.getGhiChu());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean update(DiemDanh dd) throws SQLException {
        String sql = """
            UPDATE dbo.DiemDanh
            SET MaHoiVien = ?, MaLichTap = ?, TrangThai = ?, GhiChu = ?
            WHERE MaDiemDanh = ?
        """;
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, dd.getMaHoiVien());
            if (dd.getMaLichTap() == null) {
                ps.setNull(2, Types.INTEGER);
            } else {
                ps.setInt(2, dd.getMaLichTap());
            }
            ps.setNString(3, dd.getTrangThai());
            ps.setNString(4, dd.getGhiChu());
            ps.setInt(5, dd.getMaDiemDanh());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean delete(int maDiemDanh) throws SQLException {
        String sql = "DELETE FROM dbo.DiemDanh WHERE MaDiemDanh = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, maDiemDanh);
            return ps.executeUpdate() > 0;
        }
    }
}
