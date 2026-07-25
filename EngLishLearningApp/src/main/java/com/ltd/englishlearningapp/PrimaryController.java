package com.ltd.englishlearningapp;

import com.ltd.englishlearningapp.model.UserSession;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class PrimaryController implements Initializable{
    @FXML private TextField txtName;
    @FXML private Button primaryButton;
    
    @FXML
    private void switchToSecondary() throws IOException {
        // 1. Lấy chuỗi chữ mà người dùng vừa gõ vào ô nhập
        String usernameInput = txtName.getText().trim();

        // Nếu người dùng để trống không nhập gì thì dừng lại, không cho đăng nhập
        if (usernameInput.isEmpty()) {
            System.out.println("Lỗi: Bạn chưa nhập tên đăng nhập kìa!");
            txtName.setStyle("-fx-border-color: red; -fx-prompt-text-fill: red;"); // Làm viền đỏ cảnh báo
            return;
        }

        try {
            // 2. GỌI SINGLETON: Lưu cái tên người dùng vừa nhập vào hệ thống
            UserSession.getInstance().setUsername(usernameInput);
            UserSession.getInstance().addPoint(100); // Thưởng 100 điểm khi tạo tài khoản

            // 3. CHUYỂN MÀN HÌNH: Nhảy sang giao diện Dashboard
            App.setRoot("Dashboard");
            
            System.out.println("Dang nhap thanh cong cho hoc vien: " + usernameInput);
            
        } catch (IOException e) {
            System.out.println(" Loi he thong: Khong tim thay file Dashboard.fxml!");
            e.printStackTrace();
        }
    }
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // Mẹo: Ép cho cái nút bấm chiếm focus trước, ô nhập sẽ nhường chỗ và hiện Prompt Text lên!
        primaryButton.requestFocus(); 
    }
}
