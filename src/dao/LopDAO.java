package dao;

import database.JDBCUtil;
import model.Lop;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class LopDAO implements DAOInterface<Lop> {

    public static LopDAO getInstance() {
        return new LopDAO();
    }

    @Override
    public int insert(Lop t) {
        int ketQua = 0;
        Connection con = null;
        try {
            con = JDBCUtil.getConnection();
            if (con == null) return 0;
            String sql = "INSERT INTO Lop (MaLop, TenLop, KhoaHoc, NganhHoc, SiSo) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, t.getMaLop());
            pst.setNString(2, t.getTenLop());
            pst.setString(3, t.getKhoaHoc());
            pst.setNString(4, t.getNganhHoc());
            pst.setInt(5, t.getSiSo());

            ketQua = pst.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JDBCUtil.closeConnection(con);
        }
        return ketQua;
    }

    @Override
    public int update(Lop t) {
        int ketQua = 0;
        Connection con = null;
        try {
            con = JDBCUtil.getConnection();
            if (con == null) return 0;
            String sql = "UPDATE Lop SET TenLop = ?, KhoaHoc = ?, NganhHoc = ?, SiSo = ? WHERE MaLop = ?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setNString(1, t.getTenLop());
            pst.setString(2, t.getKhoaHoc());
            pst.setNString(3, t.getNganhHoc());
            pst.setInt(4, t.getSiSo());
            pst.setString(5, t.getMaLop());

            ketQua = pst.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JDBCUtil.closeConnection(con);
        }
        return ketQua;
    }

    @Override
    public int delete(Lop t) {
        int ketQua = 0;
        Connection con = null;
        try {
            con = JDBCUtil.getConnection();
            if (con == null) return 0;
            String sql = "DELETE FROM Lop WHERE MaLop = ?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, t.getMaLop());

            ketQua = pst.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JDBCUtil.closeConnection(con);
        }
        return ketQua;
    }

    @Override
    public ArrayList<Lop> selectAll() {
        ArrayList<Lop> list = new ArrayList<>();
        Connection con = null;
        try {
            con = JDBCUtil.getConnection();
            if (con == null) return list;
            String sql = "SELECT * FROM Lop ORDER BY MaLop";
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                Lop lop = new Lop(
                        rs.getString("MaLop"),
                        rs.getNString("TenLop"),
                        rs.getString("KhoaHoc"),
                        rs.getNString("NganhHoc"),
                        rs.getInt("SiSo")
                );
                list.add(lop);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JDBCUtil.closeConnection(con);
        }
        return list;
    }

    @Override
    public Lop selectById(Lop t) {
        Lop ketQua = null;
        Connection con = null;
        try {
            con = JDBCUtil.getConnection();
            if (con == null) return null;
            String sql = "SELECT * FROM Lop WHERE MaLop = ?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, t.getMaLop());
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                ketQua = new Lop(
                        rs.getString("MaLop"),
                        rs.getNString("TenLop"),
                        rs.getString("KhoaHoc"),
                        rs.getNString("NganhHoc"),
                        rs.getInt("SiSo")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JDBCUtil.closeConnection(con);
        }
        return ketQua;
    }

    @Override
    public ArrayList<Lop> selectByCondition(String keyword) {
        ArrayList<Lop> list = new ArrayList<>();
        Connection con = null;
        try {
            con = JDBCUtil.getConnection();
            if (con == null) return list;
            String sql = "SELECT * FROM Lop WHERE MaLop LIKE ? OR TenLop LIKE ?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, "%" + keyword + "%");
            pst.setNString(2, "%" + keyword + "%");
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                list.add(new Lop(
                        rs.getString("MaLop"),
                        rs.getNString("TenLop"),
                        rs.getString("KhoaHoc"),
                        rs.getNString("NganhHoc"),
                        rs.getInt("SiSo")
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
