package Ban2;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.util.List;

public class BuyMedicineView extends JFrame implements IBuyMedicineView {
	
	private JTable            medicineTable;
	    private DefaultTableModel tableModel;
	    private JTextField        txtQuantity;
	    private JComboBox<String> cboPayment;
	    private JButton           btnAddToCart;
	    private JButton           btnConfirmOrder;
	    private JTextArea         txtOrderDetail;
	    private JLabel            lblStatus;

	    // ── Callback ra Controller ───────────────────────────────────────── //
	    private Runnable          onAddToCart;
	    private Runnable          onConfirmOrder;

	    // ── Constructor ──────────────────────────────────────────────────── //
	    public BuyMedicineView() {
	        super("Nhà Thuốc – Mua Thuốc");
	        buildUI();
	    }

	    // ── Xây dựng giao diện ──────────────────────────────────────────── //
	    private void buildUI() {
	        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	        setSize(900, 600);
	        setLocationRelativeTo(null);
	        setLayout(new BorderLayout(8, 8));

	        // ── Panel trái: Danh sách thuốc ─────────────────────────────── //
	        JPanel leftPanel = new JPanel(new BorderLayout(4, 4));
	        leftPanel.setBorder(BorderFactory.createTitledBorder("Danh sách thuốc"));

	        String[] columns = {"Mã", "Tên thuốc", "Công dụng", "Tồn kho", "Đơn giá (đ)"};
	        tableModel    = new DefaultTableModel(columns, 0) {
	            @Override public boolean isCellEditable(int r, int c) { return false; }
	        };
	        medicineTable = new JTable(tableModel);
	        medicineTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
	        medicineTable.getTableHeader().setReorderingAllowed(false);

	        leftPanel.add(new JScrollPane(medicineTable), BorderLayout.CENTER);

	        // ── Panel chọn số lượng + thanh toán ────────────────────────── //
	        JPanel inputPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
	        inputPanel.add(new JLabel("Số lượng:"));
	        txtQuantity = new JTextField("1", 4);
	        inputPanel.add(txtQuantity);

	        inputPanel.add(new JLabel("Thanh toán:"));
	        cboPayment = new JComboBox<>(new String[]{"Tiền mặt", "Online"});
	        inputPanel.add(cboPayment);

	        btnAddToCart = new JButton("Thêm vào đơn");
	        inputPanel.add(btnAddToCart);
	        leftPanel.add(inputPanel, BorderLayout.SOUTH);

	        // ── Panel phải: Chi tiết đơn hàng ───────────────────────────── //
	        JPanel rightPanel = new JPanel(new BorderLayout(4, 4));
	        rightPanel.setBorder(BorderFactory.createTitledBorder("Đơn hàng"));
	        rightPanel.setPreferredSize(new Dimension(300, 0));

	        txtOrderDetail = new JTextArea();
	        txtOrderDetail.setEditable(false);
	        txtOrderDetail.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
	        rightPanel.add(new JScrollPane(txtOrderDetail), BorderLayout.CENTER);

	        btnConfirmOrder = new JButton("Xác nhận đơn hàng");
	        btnConfirmOrder.setBackground(new Color(34, 139, 34));
	        btnConfirmOrder.setForeground(Color.WHITE);
	        rightPanel.add(btnConfirmOrder, BorderLayout.SOUTH);

	        // ── Status bar ───────────────────────────────────────────────── //
	        lblStatus = new JLabel(" Sẵn sàng");
	        lblStatus.setBorder(BorderFactory.createEtchedBorder());

	        // ── Gắn listener → gọi callback của Controller ──────────────── //
	        btnAddToCart.addActionListener(e -> {
	            if (onAddToCart != null) onAddToCart.run();
	        });
	        btnConfirmOrder.addActionListener(e -> {
	            if (onConfirmOrder != null) onConfirmOrder.run();
	        });

	        // ── Layout tổng ─────────────────────────────────────────────── //
	        add(leftPanel,  BorderLayout.CENTER);
	        add(rightPanel, BorderLayout.EAST);
	        add(lblStatus,  BorderLayout.SOUTH);
	    }

	    // ══════════════════════════════════════════════════════════════════ //
	    //  Implements IMuaThuocView
	    // ══════════════════════════════════════════════════════════════════ //

	    @Override
	    public void showMedicineList(List<Medicine> medicineList) {
	        SwingUtilities.invokeLater(() -> {
	            tableModel.setRowCount(0);
	            for (Medicine t :  medicineList) {
	                tableModel.addRow(new Object[]{
	                    t.getMedicineId(),
	                    t.getMedicineName(),
	                    t.getUsage(),
	                    t.getQuantity(),
	                    String.format("%,.0f", t.getPrice())
	                });
	            }
	        });
	    }

	    @Override
	    public void showNewOrder() {
	        SwingUtilities.invokeLater(() -> {
	            txtOrderDetail.setText("");
	            lblStatus.setText(" Đơn hàng mới tạo");
	        });
	    }

	    @Override
	    public void showOrderDetails(Order order) {
	        SwingUtilities.invokeLater(() -> {
	            StringBuilder sb = new StringBuilder();
	            sb.append("Mã đơn: ").append(order.getOrderId()).append("\n");
	            sb.append("Ngày:   ").append(order.getReleaseDate()).append("\n");
	            sb.append("─".repeat(35)).append("\n");
	            for (OrderDetails ct : order.getOrderDetails()) {
	                sb.append(ct).append("\n");
	            }
	            sb.append("─".repeat(35)).append("\n");
	            sb.append(String.format("TỔNG: %,.0f đ", order.getTotalAmount()));
	            txtOrderDetail.setText(sb.toString());
	        });
	    }

	    @Override
	    public void showSuccess(String message) {
	        SwingUtilities.invokeLater(() -> {
	            lblStatus.setForeground(new Color(0, 128, 0));
	            lblStatus.setText(" ✔ " + message);
	            JOptionPane.showMessageDialog(this, message, "Thành công",
	                    JOptionPane.INFORMATION_MESSAGE);
	        });
	    }

	    @Override
	    public void showError(String message) {
	        SwingUtilities.invokeLater(() -> {
	            lblStatus.setForeground(Color.RED);
	            lblStatus.setText(" ✖ " + message);
	            JOptionPane.showMessageDialog(this, message, "Lỗi",
	                    JOptionPane.ERROR_MESSAGE);
	        });
	    }

	    // ── Getters để Controller đọc input ─────────────────────────────── //
	    public String getSelectedMedicineId() {
	        int row = medicineTable.getSelectedRow();
	        if (row < 0) return null;
	        return (String) tableModel.getValueAt(row, 0);
	    }

	    public int getSelectedQuantity() {
	        try {
	            return Integer.parseInt(txtQuantity.getText().trim());
	        } catch (NumberFormatException e) {
	            return -1;
	        }
	    }

	    public String getSelectedPaymentMethod() {
	        return (String) cboPayment.getSelectedItem();
	    }

	    // ── Đăng ký callback từ Controller ──────────────────────────────── //
	    public void onAddToCart(Runnable action)     { this.onAddToCart     = action; }
	    public void onConfirmOrder(Runnable action)  { this.onConfirmOrder  = action; }

	    @Override
	    public void showView() { 
	        this.setVisible(true); 
	    }

	    // Nếu bạn dùng tên hàm là show()
	    public void showFrame() {
	        this.setVisible(true);
	    }
}
