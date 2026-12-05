package view;

import dao.LopDAO;
import dao.SinhVienDAO;
import model.Lop;
import model.SinhVien;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Date;
import java.util.ArrayList;

public class QuanLySinhVienFrame extends JFrame {
    private JTextField txtMaSV, txtHoTen, txtNgaySinh, txtDiaChi, txtSDT, txtEmail, txtTimKiem;
    private JComboBox<String> cboGioiTinh, cboMaLop;
    private JTable table;
    private DefaultTableModel tableModel;

    public QuanLySinhVienFrame() {
        setTitle("Quản lý Sinh viên");
        setSize(920, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        initUI();
        loadComboBoxLop();
        loadData(SinhVienDAO.getInstance().selectAll());
    }

    private void initUI() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(12, 15, 12, 15));

        // Tieu de
        JLabel lblTitle = new JLabel("QUẢN LÝ THÔNG TIN SINH VIÊN", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 17));
        lblTitle.setForeground(new Color(25, 80, 145));
        mainPanel.add(lblTitle, BorderLayout.NORTH);

        // Khu vuc nhap lieu + nut bam
        JPanel topPanel = new JPanel(new BorderLayout(8, 8));

        JPanel inputPanel = new JPanel(new GridLayout(4, 4, 10, 8));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Thông tin chi tiết sinh viên"));

        inputPanel.add(new JLabel("Mã sinh viên:"));
        txtMaSV = new JTextField();
        inputPanel.add(txtMaSV);

        inputPanel.add(new JLabel("Họ và tên:"));
        txtHoTen = new JTextField();
        inputPanel.add(txtHoTen);

        inputPanel.add(new JLabel("Ngày sinh (yyyy-MM-dd):"));
        txtNgaySinh = new JTextField("2007-01-01");
        inputPanel.add(txtNgaySinh);

        inputPanel.add(new JLabel("Giới tính:"));
        cboGioiTinh = new JComboBox<>(new String[]{"Nam", "Nữ"});
        inputPanel.add(cboGioiTinh);

        inputPanel.add(new JLabel("Địa chỉ:"));
        txtDiaChi = new JTextField();
        inputPanel.add(txtDiaChi);

        inputPanel.add(new JLabel("Số điện thoại:"));
        txtSDT = new JTextField();
        inputPanel.add(txtSDT);

        inputPanel.add(new JLabel("Email:"));
        txtEmail = new JTextField();
        inputPanel.add(txtEmail);

        inputPanel.add(new JLabel("Mã lớp:"));
        cboMaLop = new JComboBox<>();
        inputPanel.add(cboMaLop);

        topPanel.add(inputPanel, BorderLayout.CENTER);

        // Thanh cong cu: Them, Sua, Xoa, Lam moi, Tim kiem
        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        JButton btnThem = new JButton("Thêm");
        JButton btnSua = new JButton("Sửa");
        JButton btnXoa = new JButton("Xóa");
        JButton btnLamMoi = new JButton("Làm mới");

        txtTimKiem = new JTextField(18);
        JButton btnTimKiem = new JButton("Tìm kiếm");

        actionPanel.add(btnThem);
        actionPanel.add(btnSua);
        actionPanel.add(btnXoa);
        actionPanel.add(btnLamMoi);
        actionPanel.add(Box.createHorizontalStrut(25));
        actionPanel.add(new JLabel("Tìm (Mã/Tên/Lớp):"));
        actionPanel.add(txtTimKiem);
        actionPanel.add(btnTimKiem);

        topPanel.add(actionPanel, BorderLayout.SOUTH);

        // Bang hien thi danh sach
        String[] columns = {"Mã SV", "Họ tên", "Ngày sinh", "Giới tính", "Địa chỉ", "SĐT", "Email", "Mã lớp"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        table.setRowHeight(24);
        JScrollPane scrollPane = new JScrollPane(table);

        JPanel centerPanel = new JPanel(new BorderLayout(8, 8));
        centerPanel.add(topPanel, BorderLayout.NORTH);
        centerPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(centerPanel, BorderLayout.CENTER);

        add(mainPanel);

        // Su kien chon dong tren bang
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                if (row >= 0) {
                    txtMaSV.setText(tableModel.getValueAt(row, 0).toString());
                    txtMaSV.setEditable(false);
                    txtHoTen.setText(tableModel.getValueAt(row, 1).toString());
                    txtNgaySinh.setText(tableModel.getValueAt(row, 2).toString());
                    cboGioiTinh.setSelectedItem(tableModel.getValueAt(row, 3).toString());
                    txtDiaChi.setText(tableModel.getValueAt(row, 4) != null ? tableModel.getValueAt(row, 4).toString() : "");
                    txtSDT.setText(tableModel.getValueAt(row, 5) != null ? tableModel.getValueAt(row, 5).toString() : "");
                    txtEmail.setText(tableModel.getValueAt(row, 6) != null ? tableModel.getValueAt(row, 6).toString() : "");
                    cboMaLop.setSelectedItem(tableModel.getValueAt(row, 7).toString());
                }
            }
        });

        btnThem.addActionListener(e -> themSinhVien());
        btnSua.addActionListener(e -> suaSinhVien());
        btnXoa.addActionListener(e -> xoaSinhVien());
        btnLamMoi.addActionListener(e -> lamMoiForm());
        btnTimKiem.addActionListener(e -> timKiemSinhVien());
    }

    private void loadComboBoxLop() {
        cboMaLop.removeAllItems();
        ArrayList<Lop> dsLop = LopDAO.getInstance().selectAll();
        for (Lop l : dsLop) {
            cboMaLop.addItem(l.getMaLop());
        }
    }

    private void loadData(ArrayList<SinhVien> list) {
        tableModel.setRowCount(0);
        for (SinhVien sv : list) {
            tableModel.addRow(new Object[]{
                    sv.getMaSV(), sv.getHoTen(), sv.getNgaySinh(), sv.getGioiTinh(),
                    sv.getDiaChi(), sv.getSoDienThoai(), sv.getEmail(), sv.getMaLop()
            });
        }
    }

    private SinhVien layDuLieuForm() {
        String maSV = txtMaSV.getText().trim();
        String hoTen = txtHoTen.getText().trim();
        String ngaySinhStr = txtNgaySinh.getText().trim();
        if (maSV.isEmpty() || hoTen.isEmpty() || ngaySinhStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ Mã SV, Họ tên và Ngày sinh!");
            return null;
        }
        Date ngaySinh;
        try {
            ngaySinh = Date.valueOf(ngaySinhStr);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, "Ngày sinh phải đúng định dạng yyyy-MM-dd (ví dụ: 2007-10-19)!");
            return null;
        }
        if (cboMaLop.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Chưa có lớp học nào trong CSDL!");
            return null;
        }
        return new SinhVien(
                maSV,
                hoTen,
                ngaySinh,
                cboGioiTinh.getSelectedItem().toString(),
                txtDiaChi.getText().trim(),
                txtSDT.getText().trim(),
                txtEmail.getText().trim(),
                cboMaLop.getSelectedItem().toString()
        );
    }

    private void themSinhVien() {
        SinhVien sv = layDuLieuForm();
        if (sv == null) return;
        int kq = SinhVienDAO.getInstance().insert(sv);
        if (kq > 0) {
            JOptionPane.showMessageDialog(this, "Thêm sinh viên thành công!");
            lamMoiForm();
        } else {
            JOptionPane.showMessageDialog(this, "Thêm thất bại! Kiểm tra trùng Mã SV, SĐT hoặc Email.", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void suaSinhVien() {
        SinhVien sv = layDuLieuForm();
        if (sv == null) return;
        int kq = SinhVienDAO.getInstance().update(sv);
        if (kq > 0) {
            JOptionPane.showMessageDialog(this, "Cập nhật thông tin sinh viên thành công!");
            lamMoiForm();
        } else {
            JOptionPane.showMessageDialog(this, "Cập nhật thất bại! Kiểm tra lại Mã SV hoặc SĐT/Email trùng.", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void xoaSinhVien() {
        String maSV = txtMaSV.getText().trim();
        if (maSV.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn sinh viên cần xóa trên bảng!");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this, "Bạn có chắc chắn muốn xóa sinh viên " + maSV + "?",
                "Xác nhận xóa", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            SinhVien sv = new SinhVien();
            sv.setMaSV(maSV);
            int kq = SinhVienDAO.getInstance().delete(sv);
            if (kq > 0) {
                JOptionPane.showMessageDialog(this, "Xóa sinh viên thành công!");
                lamMoiForm();
            } else {
                JOptionPane.showMessageDialog(this, "Không thể xóa (sinh viên đã có điểm trong bảng Điểm)!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void timKiemSinhVien() {
        String keyword = txtTimKiem.getText().trim();
        loadData(SinhVienDAO.getInstance().selectByCondition(keyword));
    }

    private void lamMoiForm() {
        txtMaSV.setText("");
        txtMaSV.setEditable(true);
        txtHoTen.setText("");
        txtNgaySinh.setText("2007-01-01");
        cboGioiTinh.setSelectedIndex(0);
        txtDiaChi.setText("");
        txtSDT.setText("");
        txtEmail.setText("");
        txtTimKiem.setText("");
        loadComboBoxLop();
        loadData(SinhVienDAO.getInstance().selectAll());
    }
}
