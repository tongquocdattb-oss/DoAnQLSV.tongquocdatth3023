package view;

import dao.DiemDAO;
import dao.MonHocDAO;
import dao.SinhVienDAO;
import model.Diem;
import model.MonHoc;
import model.SinhVien;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

public class QuanLyDiemFrame extends JFrame {
    private JComboBox<String> cboMaSV, cboMaMH;
    private JTextField txtDiemCC, txtDiemGK, txtDiemCK, txtDiemTK, txtXepLoai, txtTimKiem;
    private JTable table;
    private DefaultTableModel tableModel;

    public QuanLyDiemFrame() {
        setTitle("Quản lý Điểm sinh viên");
        setSize(940, 580);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        initUI();
        loadComboBoxes();
        loadData(DiemDAO.getInstance().selectAll());
    }

    private void initUI() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(12, 15, 12, 15));

        JLabel lblTitle = new JLabel("QUẢN LÝ ĐIỂM HỌC TẬP SINH VIÊN", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 17));
        lblTitle.setForeground(new Color(25, 80, 145));
        mainPanel.add(lblTitle, BorderLayout.NORTH);

        JPanel topPanel = new JPanel(new BorderLayout(8, 8));

        JPanel inputPanel = new JPanel(new GridLayout(4, 4, 10, 8));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Nhập điểm môn học (TK = 10% CC + 30% GK + 60% CK)"));

        inputPanel.add(new JLabel("Mã sinh viên:"));
        cboMaSV = new JComboBox<>();
        inputPanel.add(cboMaSV);

        inputPanel.add(new JLabel("Mã môn học:"));
        cboMaMH = new JComboBox<>();
        inputPanel.add(cboMaMH);

        inputPanel.add(new JLabel("Điểm chuyên cần (10%):"));
        txtDiemCC = new JTextField();
        inputPanel.add(txtDiemCC);

        inputPanel.add(new JLabel("Điểm giữa kỳ (30%):"));
        txtDiemGK = new JTextField();
        inputPanel.add(txtDiemGK);

        inputPanel.add(new JLabel("Điểm cuối kỳ (60%):"));
        txtDiemCK = new JTextField();
        inputPanel.add(txtDiemCK);

        inputPanel.add(new JLabel("Điểm tổng kết (tự tính):"));
        txtDiemTK = new JTextField();
        txtDiemTK.setEditable(false);
        inputPanel.add(txtDiemTK);

        inputPanel.add(new JLabel("Xếp loại (tự tính):"));
        txtXepLoai = new JTextField();
        txtXepLoai.setEditable(false);
        inputPanel.add(txtXepLoai);

        inputPanel.add(new JLabel(""));
        inputPanel.add(new JLabel(""));

        topPanel.add(inputPanel, BorderLayout.CENTER);

        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        JButton btnThem = new JButton("Thêm điểm");
        JButton btnSua = new JButton("Cập nhật");
        JButton btnXoa = new JButton("Xóa");
        JButton btnLamMoi = new JButton("Làm mới");
        txtTimKiem = new JTextField(16);
        JButton btnTimKiem = new JButton("Tìm kiếm");

        actionPanel.add(btnThem);
        actionPanel.add(btnSua);
        actionPanel.add(btnXoa);
        actionPanel.add(btnLamMoi);
        actionPanel.add(Box.createHorizontalStrut(20));
        actionPanel.add(new JLabel("Tìm (SV/Môn):"));
        actionPanel.add(txtTimKiem);
        actionPanel.add(btnTimKiem);
        topPanel.add(actionPanel, BorderLayout.SOUTH);

        String[] cols = {"Mã SV", "Họ tên SV", "Mã MH", "Tên môn học", "Chuyên cần", "Giữa kỳ", "Cuối kỳ", "Tổng kết", "Xếp loại"};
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
                    cboMaSV.setSelectedItem(tableModel.getValueAt(row, 0).toString());
                    cboMaMH.setSelectedItem(tableModel.getValueAt(row, 2).toString());
                    cboMaSV.setEnabled(false);
                    cboMaMH.setEnabled(false);
                    txtDiemCC.setText(tableModel.getValueAt(row, 4).toString());
                    txtDiemGK.setText(tableModel.getValueAt(row, 5).toString());
                    txtDiemCK.setText(tableModel.getValueAt(row, 6).toString());
                    txtDiemTK.setText(tableModel.getValueAt(row, 7).toString());
                    txtXepLoai.setText(tableModel.getValueAt(row, 8).toString());
                }
            }
        });

        btnThem.addActionListener(e -> {
            Diem d = layDuLieuForm();
            if (d == null) return;
            if (DiemDAO.getInstance().insert(d) > 0) {
                JOptionPane.showMessageDialog(this, "Thêm điểm thành công!");
                lamMoi();
            } else {
                JOptionPane.showMessageDialog(this, "Thêm thất bại (sinh viên đã có điểm môn này)!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnSua.addActionListener(e -> {
            Diem d = layDuLieuForm();
            if (d == null) return;
            if (DiemDAO.getInstance().update(d) > 0) {
                JOptionPane.showMessageDialog(this, "Cập nhật điểm thành công!");
                lamMoi();
            } else {
                JOptionPane.showMessageDialog(this, "Cập nhật thất bại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnXoa.addActionListener(e -> {
            if (cboMaSV.getSelectedItem() == null || cboMaMH.getSelectedItem() == null) return;
            String maSV = cboMaSV.getSelectedItem().toString();
            String maMH = cboMaMH.getSelectedItem().toString();
            int cf = JOptionPane.showConfirmDialog(this, "Xóa điểm môn " + maMH + " của sinh viên " + maSV + "?",
                    "Xác nhận", JOptionPane.YES_NO_OPTION);
            if (cf == JOptionPane.YES_OPTION) {
                Diem d = new Diem();
                d.setMaSV(maSV);
                d.setMaMH(maMH);
                if (DiemDAO.getInstance().delete(d) > 0) {
                    JOptionPane.showMessageDialog(this, "Xóa điểm thành công!");
                    lamMoi();
                } else {
                    JOptionPane.showMessageDialog(this, "Xóa thất bại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        btnLamMoi.addActionListener(e -> lamMoi());
        btnTimKiem.addActionListener(e -> loadData(DiemDAO.getInstance().selectByCondition(txtTimKiem.getText().trim())));
    }

    private void loadComboBoxes() {
        cboMaSV.removeAllItems();
        for (SinhVien sv : SinhVienDAO.getInstance().selectAll()) {
            cboMaSV.addItem(sv.getMaSV());
        }
        cboMaMH.removeAllItems();
        for (MonHoc mh : MonHocDAO.getInstance().selectAll()) {
            cboMaMH.addItem(mh.getMaMH());
        }
    }

    private String tinhXepLoai(double diemTK) {
        if (diemTK >= 8.5) return "Giỏi";
        if (diemTK >= 7.0) return "Khá";
        if (diemTK >= 5.5) return "Trung bình khá";
        if (diemTK >= 4.0) return "Trung bình";
        return "Yếu";
    }

    private Diem layDuLieuForm() {
        if (cboMaSV.getSelectedItem() == null || cboMaMH.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Thiếu dữ liệu Sinh viên hoặc Môn học!");
            return null;
        }
        double cc, gk, ck;
        try {
            cc = Double.parseDouble(txtDiemCC.getText().trim());
            gk = Double.parseDouble(txtDiemGK.getText().trim());
            ck = Double.parseDouble(txtDiemCK.getText().trim());
            if (cc < 0 || cc > 10 || gk < 0 || gk > 10 || ck < 0 || ck > 10) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Các đầu điểm phải là số từ 0 đến 10!");
            return null;
        }
        double tk = Math.round((0.1 * cc + 0.3 * gk + 0.6 * ck) * 100.0) / 100.0;
        String xepLoai = tinhXepLoai(tk);
        txtDiemTK.setText(String.valueOf(tk));
        txtXepLoai.setText(xepLoai);

        return new Diem(
                cboMaSV.getSelectedItem().toString(),
                cboMaMH.getSelectedItem().toString(),
                cc, gk, ck, tk, xepLoai
        );
    }

    private void loadData(ArrayList<Diem> list) {
        tableModel.setRowCount(0);
        for (Diem d : list) {
            tableModel.addRow(new Object[]{
                    d.getMaSV(), d.getHoTenSV(), d.getMaMH(), d.getTenMH(),
                    d.getDiemChuyenCan(), d.getDiemGiuaKy(), d.getDiemCuoiKy(),
                    d.getDiemTongKet(), d.getXepLoai()
            });
        }
    }

    private void lamMoi() {
        cboMaSV.setEnabled(true);
        cboMaMH.setEnabled(true);
        txtDiemCC.setText("");
        txtDiemGK.setText("");
        txtDiemCK.setText("");
        txtDiemTK.setText("");
        txtXepLoai.setText("");
        txtTimKiem.setText("");
        loadComboBoxes();
        loadData(DiemDAO.getInstance().selectAll());
    }
}
