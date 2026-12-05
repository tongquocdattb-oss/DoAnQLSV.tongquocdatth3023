package dao;

import database.JDBCUtil;
import model.SinhVien;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class SinhVienDAO implements DAOInterface<SinhVien> {

    public static SinhVienDAO getInstance() {
        return new SinhVienDAO();
    }

    @Override
    public int insert(SinhVien t) {
        int ketQua = 0;
        Connection con = null;
        try {
            // Buoc 1: Ket noi CSDL
            con = JDBCUtil.getConnection();
            if (con == null) return 0;

            // Buoc 2: Tao PreparedStatement
            String sql = "INSERT INTO SinhVien (MaSV, HoTen, NgaySinh, GioiTinh, DiaChi, SoDienThoai, Email, MaLop) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, t.getMaSV());
            pst.setNString(2, t.getHoTen());
            pst.setDate(3, t.getNgaySinh());
            pst.setNString(4, t.getGioiTinh());
            pst.setNString(5, t.getDiaChi());
            pst.setString(6, t.getSoDienThoai());
            pst.setString(7, t.getEmail());
            pst.setString(8, t.getMaLop());

            // Buoc 3: Thuc thi cau lenh SQL
            ketQua = pst.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            // Buoc 5: Ngat ket noi
            JDBCUtil.closeConnection(con);
        }
        return ketQua;
    }

    @Override
    public int update(SinhVien t) {
        int ketQua = 0;
        Connection con = null;
        try {
            con = JDBCUtil.getConnection();
            if (con == null) return 0;
            String sql = "UPDATE SinhVien SET HoTen = ?, NgaySinh = ?, GioiTinh = ?, DiaChi = ?, "
                    + "SoDienThoai = ?, Email = ?, MaLop = ? WHERE MaSV = ?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setNString(1, t.getHoTen());
            pst.setDate(2, t.getNgaySinh());
            pst.setNString(3, t.getGioiTinh());
            pst.setNString(4, t.getDiaChi());
            pst.setString(5, t.getSoDienThoai());
            pst.setString(6, t.getEmail());
            pst.setString(7, t.getMaLop());
            pst.setString(8, t.getMaSV());

            ketQua = pst.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JDBCUtil.closeConnection(con);
        }
        return ketQua;
    }

    @Override
    public int delete(SinhVien t) {
        int ketQua = 0;
        Connection con = null;
        try {
            con = JDBCUtil.getConnection();
            if (con == null) return 0;
            String sql = "DELETE FROM SinhVien WHERE MaSV = ?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, t.getMaSV());

            ketQua = pst.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JDBCUtil.closeConnection(con);
        }
        return ketQua;
    }

    @Override
    public ArrayList<SinhVien> selectAll() {
        ArrayList<SinhVien> list = new ArrayList<>();
        Connection con = null;
        try {
            con = JDBCUtil.getConnection();
            if (con == null) return list;
            String sql = "SELECT * FROM SinhVien ORDER BY MaSV";
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                SinhVien sv = new SinhVien(
                        rs.getString("MaSV"),
                        rs.getNString("HoTen"),
                        rs.getDate("NgaySinh"),
                        rs.getNString("GioiTinh"),
                        rs.getNString("DiaChi"),
                        rs.getString("SoDienThoai"),
                        rs.getString("Email"),
                        rs.getString("MaLop")
                );
                list.add(sv);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JDBCUtil.closeConnection(con);
        }
        return list;
    }

    @Override
    public SinhVien selectById(SinhVien t) {
        SinhVien sv = null;
        Connection con = null;
        try {
            con = JDBCUtil.getConnection();
            if (con == null) return null;
            String sql = "SELECT * FROM SinhVien WHERE MaSV = ?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, t.getMaSV());
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                sv = new SinhVien(
                        rs.getString("MaSV"),
                        rs.getNString("HoTen"),
                        rs.getDate("NgaySinh"),
                        rs.getNString("GioiTinh"),
                        rs.getNString("DiaChi"),
                        rs.getString("SoDienThoai"),
                        rs.getString("Email"),
                        rs.getString("MaLop")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JDBCUtil.closeConnection(con);
        }
        return sv;
    }

    @Override
    public ArrayList<SinhVien> selectByCondition(String keyword) {
        ArrayList<SinhVien> list = new ArrayList<>();
        Connection con = null;
        try {
            con = JDBCUtil.getConnection();
            if (con == null) return list;
            String sql = "SELECT * FROM SinhVien WHERE MaSV LIKE ? OR HoTen LIKE ? OR MaLop LIKE ? ORDER BY MaSV";
            PreparedStatement pst = con.prepareStatement(sql);
            String key = "%" + keyword + "%";
            pst.setString(1, key);
            pst.setNString(2, key);
            pst.setString(3, key);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                list.add(new SinhVien(
                        rs.getString("MaSV"),
                        rs.getNString("HoTen"),
                        rs.getDate("NgaySinh"),
                        rs.getNString("GioiTinh"),
                        rs.getNString("DiaChi"),
                        rs.getString("SoDienThoai"),
                        rs.getString("Email"),
                        rs.getString("MaLop")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JDBCUtil.closeConnection(con);
        }
        return list;
    }
}
