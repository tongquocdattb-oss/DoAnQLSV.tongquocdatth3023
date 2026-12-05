package view;

import model.TaiKhoan;

import javax.swing.*;
import java.awt.*;

public class TrangChuFrame extends JFrame {
    private TaiKhoan taiKhoan;

    public TrangChuFrame(TaiKhoan tk) {
        this.taiKhoan = tk;
        setTitle("Phần mềm Quản lý Sinh viên Khoa CNTT Năm 2");
        setSize(560, 390);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        initUI();
    }

    private void initUI() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 15));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        // Header
        JPanel headerPanel = new JPanel(new GridLayout(3, 1, 4, 4));
        JLabel lblTitle = new JLabel("QUẢN LÝ SINH VIÊN KHOA CNTT NĂM 2", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 18));
        lblTitle.setForeground(new Color(25, 80, 145));

        JLabel lblSub = new JLabel("Sinh viên thực hiện: Tống Quốc Đạt - Lớp: TH30.23", SwingConstants.CENTER);
        lblSub.setFont(new Font("Arial", Font.ITALIC, 13));

        JLabel lblUser = new JLabel("Tài khoản đang đăng nhập: " + taiKhoan.getHoTen()
                + " (" + taiKhoan.getQuyenHan() + ")", SwingConstants.CENTER);
        lblUser.setFont(new Font("Arial", Font.PLAIN, 12));

        headerPanel.add(lblTitle);
        headerPanel.add(lblSub);
        headerPanel.add(lblUser);
        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // Cac nut chuc nang mo tung Form
        JPanel menuPanel = new JPanel(new GridLayout(2, 2, 15, 15));
        menuPanel.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));

        JButton btnSinhVien = new JButton("Quản lý Sinh viên");
        JButton btnLop = new JButton("Quản lý Lớp học");
        JButton btnMonHoc = new JButton("Quản lý Môn học");
        JButton btnDiem = new JButton("Quản lý Điểm thi");

        Font btnFont = new Font("Arial", Font.BOLD, 14);
        btnSinhVien.setFont(btnFont);
        btnLop.setFont(btnFont);
        btnMonHoc.setFont(btnFont);
        btnDiem.setFont(btnFont);

        menuPanel.add(btnSinhVien);
        menuPanel.add(btnLop);
        menuPanel.add(btnMonHoc);
        menuPanel.add(btnDiem);
        mainPanel.add(menuPanel, BorderLayout.CENTER);

        // Footer
        JPanel footerPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnDangXuat = new JButton("Đăng xuất");
        footerPanel.add(btnDangXuat);
        mainPanel.add(footerPanel, BorderLayout.SOUTH);

        add(mainPanel);

        // Su kien mo cac form con
        btnSinhVien.addActionListener(e -> new QuanLySinhVienFrame().setVisible(true));
        btnLop.addActionListener(e -> new QuanLyLopFrame().setVisible(true));
        btnMonHoc.addActionListener(e -> new QuanLyMonHocFrame().setVisible(true));
        btnDiem.addActionListener(e -> new QuanLyDiemFrame().setVisible(true));

        btnDangXuat.addActionListener(e -> {
            int chon = JOptionPane.showConfirmDialog(this, "Bạn có chắc muốn đăng xuất?",
                    "Xác nhận", JOptionPane.YES_NO_OPTION);
            if (chon == JOptionPane.YES_OPTION) {
                new DangNhapFrame().setVisible(true);
                this.dispose();
            }
        });
    }
}
