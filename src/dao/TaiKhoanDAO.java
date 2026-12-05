package dao;

import database.JDBCUtil;
import model.TaiKhoan;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class TaiKhoanDAO {
    public static TaiKhoanDAO getInstance() {
        return new TaiKhoanDAO();
    }

    public TaiKhoan kiemTraDangNhap(String tenDangNhap, String matKhau) {
        TaiKhoan tk = null;
        Connection con = null;
        try {
            // Buoc 1: Tao ket noi den CSDL
            con = JDBCUtil.getConnection();
            if (con == null) return null;

            // Buoc 2: Tao doi tuong PreparedStatement
            String sql = "SELECT * FROM TaiKhoan WHERE TenDangNhap = ? AND MatKhau = ? AND TrangThai = 1";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, tenDangNhap);
            pst.setString(2, matKhau);

            // Buoc 3: Thuc thi cau lenh SQL
            ResultSet rs = pst.executeQuery();

            // Buoc 4: Xu ly ket qua
            if (rs.next()) {
                tk = new TaiKhoan(
                        rs.getString("TenDangNhap"),
                        rs.getString("MatKhau"),
                        rs.getNString("HoTen"),
                        rs.getNString("QuyenHan"),
                        rs.getBoolean("TrangThai")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            // Buoc 5: Ngat ket noi
            JDBCUtil.closeConnection(con);
        }
        return tk;
    }
}
