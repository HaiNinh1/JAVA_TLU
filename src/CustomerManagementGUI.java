import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class CustomerManagementGUI extends JFrame {
    private DatabaseConnection dbConnection;
    private JTextField txtSoTaiKhoan, txtHoTen, txtDiaChi, txtSoDuTaiKhoan;
    private JComboBox<String> cmbGioiTinh;
    private JTable tableKhachHang;
    private DefaultTableModel tableModel;
    private JButton btnThem, btnSua, btnXoa, btnLamMoi;

    public CustomerManagementGUI() {
        initializeComponents();
        setupLayout();
        setupEventHandlers();
        connectToDatabase();
        loadCustomerData();
    }

    private void initializeComponents() {
        setTitle("Quản Lý Khách Hàng Ngân Hàng");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);

        // Text fields
        txtSoTaiKhoan = new JTextField(20);
        txtHoTen = new JTextField(20);
        txtDiaChi = new JTextField(20);
        txtSoDuTaiKhoan = new JTextField(20);

        // Combo box for gender
        cmbGioiTinh = new JComboBox<>(new String[]{"Nam", "Nữ"});

        // Buttons
        btnThem = new JButton("Thêm Khách Hàng");
        btnSua = new JButton("Sửa Thông Tin");
        btnXoa = new JButton("Xóa Khách Hàng");
        btnLamMoi = new JButton("Làm Mới");

        // Table
        String[] columnNames = {"Số Tài Khoản", "Họ Tên", "Giới Tính", "Địa Chỉ", "Số Dư Tài Khoản"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Make table read-only
            }
        };
        tableKhachHang = new JTable(tableModel);
        tableKhachHang.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    }

    private void setupLayout() {
        setLayout(new BorderLayout());

        // Input panel
        JPanel inputPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        // Row 1
        gbc.gridx = 0; gbc.gridy = 0;
        inputPanel.add(new JLabel("Số Tài Khoản:"), gbc);
        gbc.gridx = 1;
        inputPanel.add(txtSoTaiKhoan, gbc);
        gbc.gridx = 2;
        inputPanel.add(new JLabel("Họ Tên:"), gbc);
        gbc.gridx = 3;
        inputPanel.add(txtHoTen, gbc);

        // Row 2
        gbc.gridx = 0; gbc.gridy = 1;
        inputPanel.add(new JLabel("Giới Tính:"), gbc);
        gbc.gridx = 1;
        inputPanel.add(cmbGioiTinh, gbc);
        gbc.gridx = 2;
        inputPanel.add(new JLabel("Địa Chỉ:"), gbc);
        gbc.gridx = 3;
        inputPanel.add(txtDiaChi, gbc);

        // Row 3
        gbc.gridx = 0; gbc.gridy = 2;
        inputPanel.add(new JLabel("Số Dư Tài Khoản:"), gbc);
        gbc.gridx = 1;
        inputPanel.add(txtSoDuTaiKhoan, gbc);

        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(btnThem);
        buttonPanel.add(btnSua);
        buttonPanel.add(btnXoa);
        buttonPanel.add(btnLamMoi);

        // Table panel
        JScrollPane scrollPane = new JScrollPane(tableKhachHang);
        scrollPane.setPreferredSize(new Dimension(750, 300));

        // Add panels to main frame
        add(inputPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void setupEventHandlers() {
        btnThem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                themKhachHang();
            }
        });

        btnSua.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                suaKhachHang();
            }
        });

        btnXoa.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                xoaKhachHang();
            }
        });

        btnLamMoi.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                lamMoiForm();
            }
        });

        // Table selection listener
        tableKhachHang.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                hienThiThongTinKhachHang();
            }
        });
    }

    private void connectToDatabase() {
        dbConnection = new DatabaseConnection();
        if (dbConnection.getConnection() != null) {
            dbConnection.createTableIfNotExists();
        } else {
            JOptionPane.showMessageDialog(this,
                "Không thể kết nối database!\nVui lòng kiểm tra cấu hình SQL Server.",
                "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void loadCustomerData() {
        if (dbConnection.getConnection() == null) return;

        tableModel.setRowCount(0);
        List<Khachhang> customers = dbConnection.getAllKhachHang();

        for (Khachhang kh : customers) {
            Object[] row = {
                kh.getSoTaiKhoan(),
                kh.getHoTen(),
                kh.getGioiTinh(),
                kh.getDiaChi(),
                kh.getSoDuTaiKhoan()
            };
            tableModel.addRow(row);
        }
    }

    private void themKhachHang() {
        if (!validateInput()) return;

        Khachhang kh = createKhachHangFromInput();

        if (dbConnection.insertKhachHang(kh)) {
            JOptionPane.showMessageDialog(this, "Thêm khách hàng thành công!");
            loadCustomerData();
            lamMoiForm();
        } else {
            JOptionPane.showMessageDialog(this, "Lỗi thêm khách hàng!", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void suaKhachHang() {
        int selectedRow = tableKhachHang.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn khách hàng cần sửa!");
            return;
        }

        if (!validateInput()) return;

        Khachhang kh = createKhachHangFromInput();

        if (dbConnection.updateKhachHang(kh)) {
            JOptionPane.showMessageDialog(this, "Cập nhật thông tin thành công!");
            loadCustomerData();
            lamMoiForm();
        } else {
            JOptionPane.showMessageDialog(this, "Lỗi cập nhật thông tin!", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void xoaKhachHang() {
        int selectedRow = tableKhachHang.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn khách hàng cần xóa!");
            return;
        }

        String soTaiKhoan = txtSoTaiKhoan.getText().trim();

        int confirm = JOptionPane.showConfirmDialog(this,
            "Bạn có chắc chắn muốn xóa khách hàng này?",
            "Xác nhận", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            if (dbConnection.deleteKhachHang(soTaiKhoan)) {
                JOptionPane.showMessageDialog(this, "Xóa khách hàng thành công!");
                loadCustomerData();
                lamMoiForm();
            } else {
                JOptionPane.showMessageDialog(this, "Lỗi xóa khách hàng!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void lamMoiForm() {
        txtSoTaiKhoan.setText("");
        txtHoTen.setText("");
        txtDiaChi.setText("");
        txtSoDuTaiKhoan.setText("");
        cmbGioiTinh.setSelectedIndex(0);
        tableKhachHang.clearSelection();
    }

    private void hienThiThongTinKhachHang() {
        int selectedRow = tableKhachHang.getSelectedRow();
        if (selectedRow != -1) {
            txtSoTaiKhoan.setText(tableModel.getValueAt(selectedRow, 0).toString());
            txtHoTen.setText(tableModel.getValueAt(selectedRow, 1).toString());
            cmbGioiTinh.setSelectedItem(tableModel.getValueAt(selectedRow, 2).toString());
            txtDiaChi.setText(tableModel.getValueAt(selectedRow, 3).toString());
            txtSoDuTaiKhoan.setText(tableModel.getValueAt(selectedRow, 4).toString());
        }
    }

    private boolean validateInput() {
        if (txtSoTaiKhoan.getText().trim().isEmpty() ||
            txtHoTen.getText().trim().isEmpty() ||
            txtDiaChi.getText().trim().isEmpty() ||
            txtSoDuTaiKhoan.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(this, "Vui lòng điền đầy đủ thông tin!");
            return false;
        }
        return true;
    }

    private Khachhang createKhachHangFromInput() {
        return new Khachhang(
            txtHoTen.getText().trim(),
            cmbGioiTinh.getSelectedItem().toString(),
            txtSoTaiKhoan.getText().trim(),
            txtDiaChi.getText().trim(),
            txtSoDuTaiKhoan.getText().trim()
        );
    }

    @Override
    public void dispose() {
        if (dbConnection != null) {
            dbConnection.closeConnection();
        }
        super.dispose();
    }
}
