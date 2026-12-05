package view;

import dao.MonHocDAO;
import model.MonHoc;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

public class QuanLyMonHocFrame extends JFrame {
    private JTextField txtMaMH, txtTenMH, txtSoTinChi, txtTimKiem;
    private JComboBox<Integer> cboHocKy;
    private JTable table;
    private DefaultTableModel tableModel;

    public QuanLyMonHocFrame() {
        setTitle("Quản lý Môn học năm 2");
        setSize(760, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        initUI();
        loadData(MonHocDAO.getInstance().selectAll());
    }

    private void initUI() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(12, 15, 12, 15));

        JLabel lblTitle = new JLabel("QUẢN LÝ MÔN HỌC NĂM 2 (HK3 - HK4)", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 17));
        lblTitle.setForeground(new Color(25, 80, 145));
        mainPanel.add(lblTitle, BorderLayout.NORTH);

        JPanel topPanel = new JPanel(new BorderLayout(8, 8));

        JPanel inputPanel = new JPanel(new GridLayout(2, 4, 10, 8));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Thông tin môn học"));

        inputPanel.add(new JLabel("Mã môn học:"));
        txtMaMH = new JTextField();
        inputPanel.add(txtMaMH);

        inputPanel.add(new JLabel("Tên môn học:"));
        txtTenMH = new JTextField();
        inputPanel.add(txtTenMH);

        inputPanel.add(new JLabel("Số tín chỉ (1-10):"));
        txtSoTinChi = new JTextField("3");
        inputPanel.add(txtSoTinChi);

        inputPanel.add(new JLabel("Học kỳ (Năm 2):"));
        cboHocKy = new JComboBox<>(new Integer[]{3, 4});
        inputPanel.add(cboHocKy);

        topPanel.add(inputPanel, BorderLayout.CENTER);

        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        JButton btnThem = new JButton("Thêm");
        JButton btnSua = new JButton("Sửa");
        JButton btnXoa = new JButton("Xóa");
        JButton btnLamMoi = new JButton("Làm mới");
        txtTimKiem = new JTextField(15);
        JButton btnTimKiem = new JButton("Tìm kiếm");

        actionPanel.add(btnThem);
        actionPanel.add(btnSua);
        actionPanel.add(btnXoa);
        actionPanel.add(btnLamMoi);
        actionPanel.add(Box.createHorizontalStrut(15));
        actionPanel.add(new JLabel("Tìm môn:"));
        actionPanel.add(txtTimKiem);
        actionPanel.add(btnTimKiem);
        topPanel.add(actionPanel, BorderLayout.SOUTH);

        String[] cols = {"Mã MH", "Tên môn học", "Số tín chỉ", "Học kỳ"};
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
                    txtMaMH.setText(tableModel.getValueAt(row, 0).toString());
                    txtMaMH.setEditable(false);
                    txtTenMH.setText(tableModel.getValueAt(row, 1).toString());
                    txtSoTinChi.setText(tableModel.getValueAt(row, 2).toString());
                    cboHocKy.setSelectedItem(Integer.parseInt(tableModel.getValueAt(row, 3).toString()));
                }
            }
        });

        btnThem.addActionListener(e -> {
            MonHoc mh = layDuLieuForm();
            if (mh == null) return;
            if (MonHocDAO.getInstance().insert(mh) > 0) {
                JOptionPane.showMessageDialog(this, "Thêm môn học thành công!");
                lamMoi();
            } else {
                JOptionPane.showMessageDialog(this, "Thêm thất bại (trùng Mã môn học)!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnSua.addActionListener(e -> {
            MonHoc mh = layDuLieuForm();
            if (mh == null) return;
            if (MonHocDAO.getInstance().update(mh) > 0) {
                JOptionPane.showMessageDialog(this, "Cập nhật môn học thành công!");
                lamMoi();
            } else {
                JOptionPane.showMessageDialog(this, "Cập nhật thất bại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnXoa.addActionListener(e -> {
            String maMH = txtMaMH.getText().trim();
            if (maMH.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng chọn môn học cần xóa!");
                return;
            }
            int cf = JOptionPane.showConfirmDialog(this, "Xóa môn học " + maMH + "?", "Xác nhận", JOptionPane.YES_NO_OPTION);
            if (cf == JOptionPane.YES_OPTION) {
                MonHoc mh = new MonHoc();
                mh.setMaMH(maMH);
                if (MonHocDAO.getInstance().delete(mh) > 0) {
                    JOptionPane.showMessageDialog(this, "Xóa môn học thành công!");
                    lamMoi();
                } else {
                    JOptionPane.showMessageDialog(this, "Không thể xóa môn học đã có điểm!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        btnLamMoi.addActionListener(e -> lamMoi());
        btnTimKiem.addActionListener(e -> loadData(MonHocDAO.getInstance().selectByCondition(txtTimKiem.getText().trim())));
    }

    private MonHoc layDuLieuForm() {
        String maMH = txtMaMH.getText().trim();
        String tenMH = txtTenMH.getText().trim();
        if (maMH.isEmpty() || tenMH.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập Mã môn học và Tên môn học!");
            return null;
        }
        int soTC;
        try {
            soTC = Integer.parseInt(txtSoTinChi.getText().trim());
            if (soTC <= 0 || soTC > 10) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Số tín chỉ phải là số nguyên từ 1 đến 10!");
            return null;
        }
        int hocKy = (Integer) cboHocKy.getSelectedItem();
        return new MonHoc(maMH, tenMH, soTC, hocKy);
    }

    private void loadData(ArrayList<MonHoc> list) {
        tableModel.setRowCount(0);
        for (MonHoc mh : list) {
            tableModel.addRow(new Object[]{mh.getMaMH(), mh.getTenMH(), mh.getSoTinChi(), mh.getHocKy()});
        }
    }

    private void lamMoi() {
        txtMaMH.setText("");
        txtMaMH.setEditable(true);
        txtTenMH.setText("");
        txtSoTinChi.setText("3");
        cboHocKy.setSelectedIndex(0);
        txtTimKiem.setText("");
        loadData(MonHocDAO.getInstance().selectAll());
    }
}
