package Ban1;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class LoginView extends JFrame implements ILoginView {
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin;
    
    // Biến lưu trữ tạm DTO để Controller bốc dữ liệu
    private LoginDTO cachedDto;

    public LoginView() {
        // Cấu hình cửa sổ Swing cơ bản
        setTitle("HỆ THỐNG ĐĂNG NHẬP PHÂN QUYỀN");
        setSize(400, 220);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Hiển thị giữa màn hình
        setResizable(false);

        // Tạo layout dạng lưới (Grid) để xếp các ô nhập liệu
        JPanel panel = new JPanel(new GridLayout(4, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Hàng 1: Tài khoản
        JPanel pnlUser = new JPanel(new BorderLayout(5, 0));
        pnlUser.add(new JLabel("Tên đăng nhập:"), BorderLayout.WEST);
        txtUsername = new JTextField();
        pnlUser.add(txtUsername, BorderLayout.CENTER);
        panel.add(pnlUser);

        // Hàng 2: Mật khẩu
        JPanel pnlPass = new JPanel(new BorderLayout(5, 0));
        pnlPass.add(new JLabel("Mật khẩu:        "), BorderLayout.WEST);
        txtPassword = new JPasswordField();
        pnlPass.add(txtPassword, BorderLayout.CENTER);
        panel.add(pnlPass);

        // Hàng 3: Nút bấm Đăng nhập
        btnLogin = new JButton("ĐĂNG NHẬP THÀNH VIÊN");
        btnLogin.setFont(new Font("Arial", Font.BOLD, 13));
        btnLogin.setBackground(new Color(52, 152, 219));
        btnLogin.setForeground(Color.WHITE);
        panel.add(btnLogin);

        add(panel);
    }

    @Override
    public void showForm() {
        // Lắng nghe sự kiện click chuột vào nút Đăng nhập
        btnLogin.addActionListener((ActionEvent e) -> {
            String username = txtUsername.getText();
            String password = new String(txtPassword.getPassword());
            
            // Đóng gói thông tin thô vào DTO giống hệt bên Console cũ
            cachedDto = new LoginDTO(username, password);
            
            // KÍCH HOẠT: Báo cho Controller biết để kéo luồng xử lý chạy
            AccountConTroller.getInstance().handleLogin();
        });

        // Hiển thị cửa sổ lên màn hình máy tính
        setVisible(true);
    }

    @Override
    public LoginDTO getLoginInfo() {
        return this.cachedDto;
    }

    @Override
    public void showError(String message) {
        // Bật hộp thoại thông báo lỗi Popup trực quan
        JOptionPane.showMessageDialog(this, message, "Thông báo lỗi", JOptionPane.ERROR_MESSAGE);
    }

    @Override
    public void showSuccess() {
        // Bật hộp thoại thông báo thành công
        JOptionPane.showMessageDialog(this, "Đăng nhập thành công tốt đẹp!", "Thành công", JOptionPane.INFORMATION_MESSAGE);
    }

    @Override
    public void navigateTo(String targetView) {
        // Ẩn cửa sổ đăng nhập hiện tại đi
        setVisible(false);
        dispose();
        
        // Hiện thông báo chuyển trang
        JOptionPane.showMessageDialog(null, "Hệ thống đang mở màn hình làm việc: " + targetView, "Điều hướng", JOptionPane.INFORMATION_MESSAGE);
    }
}