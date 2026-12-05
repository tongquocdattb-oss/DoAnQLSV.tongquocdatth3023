package view;

import dao.LopDAO;
import model.Lop;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

public class QuanLyLopFrame extends JFrame {
    private JTextField txtMaLop, txtTenLop, txtKhoaHoc, txtNganhHoc, txtSiSo, txtTimKiem;
    private JTable table;
    private DefaultTableModel tableModel;

    public QuanLyLopFrame() {
        setTitle("Quản lý Lớp học");
        setSize(800, 520);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        initUI();
        loadData(LopDAO.getInstance().selectAll());
    }

    private void initUI() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(12, 15, 12, 15));

        JLabel lblTitle = new JLabel("QUẢN LÝ LỚP HỌC KHOA CNTT", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 17));
        lblTitle.setForeground(new Color(25, 80, 145));
        mainPanel.add(lblTitle, BorderLayout.NORTH);

        JPanel topPanel = new JPanel(new BorderLayout(8, 8));

        JPanel inputPanel = new JPanel(new GridLayout(3, 4, 10, 8));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Thông tin lớp học"));

        inputPanel.add(new JLabel("Mã lớp:"));
        txtMaLop = new JTextField();
        inputPanel.add(txtMaLop);

        inputPanel.add(new JLabel("Tên lớp:"));
        txtTenLop = new JTextField();
        inputPanel.add(txtTenLop);

        inputPanel.add(new JLabel("Khóa học:"));
        txtKhoaHoc = new JTextField("K30 (2025-2029)");
        inputPanel.add(txtKhoaHoc);

        inputPanel.add(new JLabel("Ngành học:"));
        txtNganhHoc = new JTextField("Công nghệ thông tin");
        inputPanel.add(txtNganhHoc);

        inputPanel.add(new JLabel("Sĩ số:"));
        txtSiSo = new JTextField("0");
        inputPanel.add(txtSiSo);

        inputPanel.add(new JLabel(""));
        inputPanel.add(new JLabel(""));

        topPanel.add(inputPanel, BorderLayout.CENTER);

        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        JButton btnThem = new JButton("Thêm");
        JButton btnSua = new JButton("Sửa");
        JButton btnXoa = new JButton("Xóa");
        JButton btnLamMoi = new JButton("Làm mới");
        txtTimKiem = new JTextField(16);
        JButton btnTimKiem = new JButton("Tìm kiếm");

        actionPanel.add(btnThem);
        actionPanel.add(btnSua);
        actionPanel.add(btnXoa);
        actionPanel.add(btnLamMoi);
        actionPanel.add(Box.createHorizontalStrut(20));
        actionPanel.add(new JLabel("Tìm lớp:"));
        actionPanel.add(txtTimKiem);
        actionPanel.add(btnTimKiem);
        topPanel.add(actionPanel, BorderLayout.SOUTH);

        String[] cols = {"Mã lớp", "Tên lớp", "Khóa học", "Ngành học", "Sĩ số"};
        tableModel = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        table.setRowHeight(24);

        JPanel centerPanel = new JPanel(new BorderLayout(8, 8));
        centerPanel.add(topPanel, BorderLayout.NORTH);
        centerPanel.add(new JScrollPane(table), BorderLayout.CENTER);
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        add(mainPanel);

        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                if (row >= 0) {
                    txtMaLop.setText(tableModel.getValueAt(row, 0).toString());
                    txtMaLop.setEditable(false);
                    txtTenLop.setText(tableModel.getValueAt(row, 1).toString());
                    txtKhoaHoc.setText(tableModel.getValueAt(row, 2).toString());
                    txtNganhHoc.setText(tableModel.getValueAt(row, 3).toString());
                    txtSiSo.setText(tableModel.getValueAt(row, 4).toString());
                }
            }
        });

        btnThem.addActionListener(e -> {
            Lop l = layDuLieuForm();
            if (l == null) return;
            if (LopDAO.getInstance().insert(l) > 0) {
                JOptionPane.showMessageDialog(this, "Thêm lớp thành công!");
                lamMoi();
            } else {
                JOptionPane.showMessageDialog(this, "Thêm thất bại (trùng Mã lớp)!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnSua.addActionListener(e -> {
            Lop l = layDuLieuForm();
            if (l == null) return;
            if (LopDAO.getInstance().update(l) > 0) {
                JOptionPane.showMessageDialog(this, "Cập nhật lớp thành công!");
                lamMoi();
            } else {
                JOptionPane.showMessageDialog(this, "Cập nhật thất bại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnXoa.addActionListener(e -> {
            String maLop = txtMaLop.getText().trim();
            if (maLop.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng chọn lớp cần xóa!");
                return;
            }
            int cf = JOptionPane.showConfirmDialog(this, "Xóa lớp " + maLop + "?", "Xác nhận", JOptionPane.YES_NO_OPTION);
            if (cf == JOptionPane.YES_OPTION) {
                Lop l = new Lop();
                l.setMaLop(maLop);
                if (LopDAO.getInstance().delete(l) > 0) {
                    JOptionPane.showMessageDialog(this, "Xóa lớp thành công!");
                    lamMoi();
                } else {
                    JOptionPane.showMessageDialog(this, "Không thể xóa lớp đang có sinh viên!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        btnLamMoi.addActionListener(e -> lamMoi());
        btnTimKiem.addActionListener(e -> loadData(LopDAO.getInstance().selectByCondition(txtTimKiem.getText().trim())));
    }

    private Lop layDuLieuForm() {
        String maLop = txtMaLop.getText().trim();
        String tenLop = txtTenLop.getText().trim();
        String khoaHoc = txtKhoaHoc.getText().trim();
        String nganhHoc = txtNganhHoc.getText().trim();
        if (maLop.isEmpty() || tenLop.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập Mã lớp và Tên lớp!");
            return null;
        }
        int siSo;
        try {
            siSo = Integer.parseInt(txtSiSo.getText().trim());
            if (siSo < 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Sĩ số phải là số nguyên >= 0!");
            return null;
        }
        return new Lop(maLop, tenLop, khoaHoc, nganhHoc, siSo);
    }

    private void loadData(ArrayList<Lop> list) {
        tableModel.setRowCount(0);
        for (Lop l : list) {
            tableModel.addRow(new Object[]{l.getMaLop(), l.getTenLop(), l.getKhoaHoc(), l.getNganhHoc(), l.getSiSo()});
        }
    }

    private void lamMoi() {
        txtMaLop.setText("");
        txtMaLop.setEditable(true);
        txtTenLop.setText("");
        txtKhoaHoc.setText("K30 (2025-2029)");
        txtNganhHoc.setText("Công nghệ thông tin");
        txtSiSo.setText("0");
        txtTimKiem.setText("");
        loadData(LopDAO.getInstance().selectAll());
    }
}
