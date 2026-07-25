/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ltd.englishlearningapp;

import com.ltd.englishlearningapp.model.UserSession;
import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

/**
 *
 * @author letha
 */
public class LoginController {
    @FXML private TextField txtName;
    @FXML private Button btnLogin;

    // Hàm xử lý khi bấm nút ĐĂNG NHẬP (tên hàm phải trùng On Action)
    @FXML
    void handleLogin(ActionEvent event) {
        String inputName = txtName.getText();
    if (inputName.isEmpty()) return;

    // Lưu vào Singleton
    UserSession.getInstance().setUsername(inputName);
    UserSession.getInstance().addPoint(100); // Tặng 100 XP làm quà tân thủ

    try {
        // Tải file giao diện Dashboard.fxml
        Parent dashboardRoot = FXMLLoader.load(getClass().getResource("/com/englishapp/controller/Dashboard.fxml"));
        Scene dashboardScene = new Scene(dashboardRoot);
        
        // Lấy Stage (Cửa sổ) hiện tại từ nút bấm đã click
        Stage currentStage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        
        // Đổi màn hình hiển thị
        currentStage.setScene(dashboardScene);
        currentStage.setTitle("Trang Chủ - Ứng Dụng Học Tiếng Anh");
        currentStage.show();
        
    } catch (IOException e) {
        System.out.println("Lỗi không tìm thấy file Dashboard.fxml!");
        e.printStackTrace();
    }
    }
}
