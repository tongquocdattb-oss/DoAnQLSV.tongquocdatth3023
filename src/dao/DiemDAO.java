package dao;

import database.JDBCUtil;
import model.Diem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class DiemDAO implements DAOInterface<Diem> {

    public static DiemDAO getInstance() {
        return new DiemDAO();
    }

    @Override
    public int insert(Diem t) {
        int ketQua = 0;
        Connection con = null;
        try {
            con = JDBCUtil.getConnection();
            if (con == null) return 0;
            String sql = "INSERT INTO Diem (MaSV, MaMH, DiemChuyenCan, DiemGiuaKy, DiemCuoiKy, DiemTongKet, XepLoai) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, t.getMaSV());
            pst.setString(2, t.getMaMH());
            pst.setDouble(3, t.getDiemChuyenCan());
            pst.setDouble(4, t.getDiemGiuaKy());
            pst.setDouble(5, t.getDiemCuoiKy());
            pst.setDouble(6, t.getDiemTongKet());
            pst.setNString(7, t.getXepLoai());

            ketQua = pst.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JDBCUtil.closeConnection(con);
        }
        return ketQua;
    }

    @Override
    public int update(Diem t) {
        int ketQua = 0;
        Connection con = null;
        try {
            con = JDBCUtil.getConnection();
            if (con == null) return 0;
            String sql = "UPDATE Diem SET DiemChuyenCan = ?, DiemGiuaKy = ?, DiemCuoiKy = ?, "
                    + "DiemTongKet = ?, XepLoai = ? WHERE MaSV = ? AND MaMH = ?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setDouble(1, t.getDiemChuyenCan());
            pst.setDouble(2, t.getDiemGiuaKy());
            pst.setDouble(3, t.getDiemCuoiKy());
            pst.setDouble(4, t.getDiemTongKet());
            pst.setNString(5, t.getXepLoai());
            pst.setString(6, t.getMaSV());
            pst.setString(7, t.getMaMH());

            ketQua = pst.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JDBCUtil.closeConnection(con);
        }
        return ketQua;
    }

    @Override
    public int delete(Diem t) {
        int ketQua = 0;
        Connection con = null;
        try {
            con = JDBCUtil.getConnection();
            if (con == null) return 0;
            String sql = "DELETE FROM Diem WHERE MaSV = ? AND MaMH = ?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, t.getMaSV());
            pst.setString(2, t.getMaMH());

            ketQua = pst.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JDBCUtil.closeConnection(con);
        }
        return ketQua;
    }

    @Override
    public ArrayList<Diem> selectAll() {
        ArrayList<Diem> list = new ArrayList<>();
        Connection con = null;
        try {
            con = JDBCUtil.getConnection();
            if (con == null) return list;
            String sql = "SELECT d.*, sv.HoTen, mh.TenMH FROM Diem d "
                    + "INNER JOIN SinhVien sv ON d.MaSV = sv.MaSV "
                    + "INNER JOIN MonHoc mh ON d.MaMH = mh.MaMH "
                    + "ORDER BY d.MaSV, d.MaMH";
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                Diem d = new Diem(
                        rs.getString("MaSV"),
                        rs.getString("MaMH"),
                        rs.getDouble("DiemChuyenCan"),
                        rs.getDouble("DiemGiuaKy"),
                        rs.getDouble("DiemCuoiKy"),
                        rs.getDouble("DiemTongKet"),
                        rs.getNString("XepLoai")
                );
                d.setHoTenSV(rs.getNString("HoTen"));
                d.setTenMH(rs.getNString("TenMH"));
                list.add(d);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JDBCUtil.closeConnection(con);
        }
        return list;
    }

    @Override
    public Diem selectById(Diem t) {
        Diem d = null;
        Connection con = null;
        try {
            con = JDBCUtil.getConnection();
            if (con == null) return null;
            String sql = "SELECT * FROM Diem WHERE MaSV = ? AND MaMH = ?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, t.getMaSV());
            pst.setString(2, t.getMaMH());
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                d = new Diem(
                        rs.getString("MaSV"),
                        rs.getString("MaMH"),
                        rs.getDouble("DiemChuyenCan"),
                        rs.getDouble("DiemGiuaKy"),
                        rs.getDouble("DiemCuoiKy"),
                        rs.getDouble("DiemTongKet"),
                        rs.getNString("XepLoai")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JDBCUtil.closeConnection(con);
        }
        return d;
    }

    @Override
    public ArrayList<Diem> selectByCondition(String keyword) {
        ArrayList<Diem> list = new ArrayList<>();
        Connection con = null;
        try {
            con = JDBCUtil.getConnection();
            if (con == null) return list;
            String sql = "SELECT d.*, sv.HoTen, mh.TenMH FROM Diem d "
                    + "INNER JOIN SinhVien sv ON d.MaSV = sv.MaSV "
                    + "INNER JOIN MonHoc mh ON d.MaMH = mh.MaMH "
                    + "WHERE d.MaSV LIKE ? OR sv.HoTen LIKE ? OR d.MaMH LIKE ? OR mh.TenMH LIKE ? "
                    + "ORDER BY d.MaSV, d.MaMH";
            PreparedStatement pst = con.prepareStatement(sql);
            String key = "%" + keyword + "%";
            pst.setString(1, key);
            pst.setNString(2, key);
            pst.setString(3, key);
            pst.setNString(4, key);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                Diem d = new Diem(
                        rs.getString("MaSV"),
                        rs.getString("MaMH"),
                        rs.getDouble("DiemChuyenCan"),
                        rs.getDouble("DiemGiuaKy"),
                        rs.getDouble("DiemCuoiKy"),
                        rs.getDouble("DiemTongKet"),
                        rs.getNString("XepLoai")
                );
                d.setHoTenSV(rs.getNString("HoTen"));
                d.setTenMH(rs.getNString("TenMH"));
                list.add(d);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JDBCUtil.closeConnection(con);
        }
        return list;
    }
}
