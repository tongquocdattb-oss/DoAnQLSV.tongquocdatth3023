package dao;

import database.JDBCUtil;
import model.MonHoc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class MonHocDAO implements DAOInterface<MonHoc> {

    public static MonHocDAO getInstance() {
        return new MonHocDAO();
    }

    @Override
    public int insert(MonHoc t) {
        int ketQua = 0;
        Connection con = null;
        try {
            con = JDBCUtil.getConnection();
            if (con == null) return 0;
            String sql = "INSERT INTO MonHoc (MaMH, TenMH, SoTinChi, HocKy) VALUES (?, ?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, t.getMaMH());
            pst.setNString(2, t.getTenMH());
            pst.setInt(3, t.getSoTinChi());
            pst.setInt(4, t.getHocKy());

            ketQua = pst.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JDBCUtil.closeConnection(con);
        }
        return ketQua;
    }

    @Override
    public int update(MonHoc t) {
        int ketQua = 0;
        Connection con = null;
        try {
            con = JDBCUtil.getConnection();
            if (con == null) return 0;
            String sql = "UPDATE MonHoc SET TenMH = ?, SoTinChi = ?, HocKy = ? WHERE MaMH = ?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setNString(1, t.getTenMH());
            pst.setInt(2, t.getSoTinChi());
            pst.setInt(3, t.getHocKy());
            pst.setString(4, t.getMaMH());

            ketQua = pst.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JDBCUtil.closeConnection(con);
        }
        return ketQua;
    }

    @Override
    public int delete(MonHoc t) {
        int ketQua = 0;
        Connection con = null;
        try {
            con = JDBCUtil.getConnection();
            if (con == null) return 0;
            String sql = "DELETE FROM MonHoc WHERE MaMH = ?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, t.getMaMH());

            ketQua = pst.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JDBCUtil.closeConnection(con);
        }
        return ketQua;
    }

    @Override
    public ArrayList<MonHoc> selectAll() {
        ArrayList<MonHoc> list = new ArrayList<>();
        Connection con = null;
        try {
            con = JDBCUtil.getConnection();
            if (con == null) return list;
            String sql = "SELECT * FROM MonHoc ORDER BY HocKy, MaMH";
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                list.add(new MonHoc(
                        rs.getString("MaMH"),
                        rs.getNString("TenMH"),
                        rs.getInt("SoTinChi"),
                        rs.getInt("HocKy")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JDBCUtil.closeConnection(con);
        }
        return list;
    }

    @Override
    public MonHoc selectById(MonHoc t) {
        MonHoc mh = null;
        Connection con = null;
        try {
            con = JDBCUtil.getConnection();
            if (con == null) return null;
            String sql = "SELECT * FROM MonHoc WHERE MaMH = ?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, t.getMaMH());
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                mh = new MonHoc(
                        rs.getString("MaMH"),
                        rs.getNString("TenMH"),
                        rs.getInt("SoTinChi"),
                        rs.getInt("HocKy")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JDBCUtil.closeConnection(con);
        }
        return mh;
    }

    @Override
    public ArrayList<MonHoc> selectByCondition(String keyword) {
        ArrayList<MonHoc> list = new ArrayList<>();
        Connection con = null;
        try {
            con = JDBCUtil.getConnection();
            if (con == null) return list;
            String sql = "SELECT * FROM MonHoc WHERE MaMH LIKE ? OR TenMH LIKE ? ORDER BY MaMH";
            PreparedStatement pst = con.prepareStatement(sql);
            String key = "%" + keyword + "%";
            pst.setString(1, key);
            pst.setNString(2, key);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                list.add(new MonHoc(
                        rs.getString("MaMH"),
                        rs.getNString("TenMH"),
                        rs.getInt("SoTinChi"),
                        rs.getInt("HocKy")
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
