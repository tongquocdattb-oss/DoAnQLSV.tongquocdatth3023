package view;

import dao.TaiKhoanDAO;
import model.TaiKhoan;

import javax.swing.*;
import java.awt.*;

public class DangNhapFrame extends JFrame {
    private JTextField txtTenDangNhap;
    private JPasswordField txtMatKhau;
    private JButton btnDangNhap, btnThoat;

    public DangNhapFrame() {
        setTitle("Đăng nhập hệ thống - Quản lý sinh viên CNTT năm 2");
        setSize(420, 260);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        initUI();
    }

    private void initUI() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        // Tieu de
        JLabel lblTitle = new JLabel("ĐĂNG NHẬP HỆ THỐNG QLSV", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 16));
        lblTitle.setForeground(new Color(25, 80, 145));
        mainPanel.add(lblTitle, BorderLayout.NORTH);

        // Form nhap lieu
        JPanel formPanel = new JPanel(new GridLayout(2, 2, 10, 12));
        formPanel.setBorder(BorderFactory.createEmptyBorder(15, 5, 10, 5));

        formPanel.add(new JLabel("Tên đăng nhập:"));
        txtTenDangNhap = new JTextField("admin");
        formPanel.add(txtTenDangNhap);

        formPanel.add(new JLabel("Mật khẩu:"));
        txtMatKhau = new JPasswordField("123456");
        formPanel.add(txtMatKhau);

        mainPanel.add(formPanel, BorderLayout.CENTER);

        // Nut bam
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        btnDangNhap = new JButton("Đăng nhập");
        btnThoat = new JButton("Thoát");

        btnDangNhap.setPreferredSize(new Dimension(110, 32));
        btnThoat.setPreferredSize(new Dimension(90, 32));

        btnPanel.add(btnDangNhap);
        btnPanel.add(btnThoat);
        mainPanel.add(btnPanel, BorderLayout.SOUTH);

        add(mainPanel);

        // Su kien
        btnDangNhap.addActionListener(e -> xuLyDangNhap());
        txtMatKhau.addActionListener(e -> xuLyDangNhap());
        btnThoat.addActionListener(e -> System.exit(0));
    }

    private void xuLyDangNhap() {
        String user = txtTenDangNhap.getText().trim();
        String pass = new String(txtMatKhau.getPassword()).trim();

        if (user.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ tên đăng nhập và mật khẩu!");
            return;
        }

        TaiKhoan tk = TaiKhoanDAO.getInstance().kiemTraDangNhap(user, pass);
        if (tk != null) {
            JOptionPane.showMessageDialog(this, "Đăng nhập thành công! Xin chào " + tk.getHoTen());
            new TrangChuFrame(tk).setVisible(true);
            this.dispose();
        } else {
            JOptionPane.showMessageDialog(this,
                    "Sai tài khoản, mật khẩu hoặc chưa kết nối được SQL Server!",
                    "Lỗi đăng nhập", JOptionPane.ERROR_MESSAGE);
        }
    }
}
