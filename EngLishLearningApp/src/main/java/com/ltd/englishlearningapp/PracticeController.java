/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.ltd.englishlearningapp;

import com.ltd.englishlearningapp.composite.CourseComponent;
import com.ltd.englishlearningapp.factory.Questions;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.TreeItem;

/**
 * FXML Controller class
 *
 * @author letha
 */
public class PracticeController implements Initializable {

//    @FXML private Label lblQuestionText;
//    @FXML private TextField txtAnswer;
//    @FXML private Button btnHint; // Nút xem gợi ý vừa thêm
//
//    // Biến tĩnh dùng để hứng câu hỏi từ Dashboard truyền sang
//    private static Questions currentQuestion;
//
//    public static void setQuestion(Questions q) {
//        currentQuestion = q;
//    }
//
//    @Override
//    public void initialize(URL url, ResourceBundle rb) {
//        if (currentQuestion != null) {
//            lblQuestionText.setText(currentQuestion.getQuestionText());
//        // Reset lại nút gợi ý mở ra là bấm được bình thường
//            if (btnHint != null) {
//                btnHint.setDisable(false);
//            }
//        }
//    }
//
//    // 3. Hàm xử lý khi người dùng bấm nút "Xem Gợi Ý" (Dùng Decorator Pattern)
//    @FXML
//    private void handleShowHint() {
//        if (currentQuestion != null && lblQuestionText != null) {
//            // Áp dụng Decorator bọc lấy câu hỏi hiện tại để "trang trí" thêm văn bản gợi ý
//            com.ltd.englishlearningapp.decorator.QuestionDecorator decorated = 
//                new com.ltd.englishlearningapp.decorator.QuestionDecorator(currentQuestion);
//            
//            // Cập nhật lại nhãn hiển thị câu hỏi kèm dòng chữ bóng đèn gợi ý
//            lblQuestionText.setText(decorated.getQuestionText());
//            
//            // Bấm xem một lần rồi thì vô hiệu hóa nút đi để tránh spam
//            if (btnHint != null) {
//                btnHint.setDisable(true);
//            }
//        }
//    }
//
//    // 4. Hàm xử lý khi người dùng bấm nút "Nộp Bài" (Dùng Facade Pattern)
//    @FXML
//    private void handleSubmitAnswer() throws IOException {
//        if (currentQuestion != null) {
//            String userAns = txtAnswer.getText();
//            String correctAns = currentQuestion.getCorrectAnswer();
//            
//            // Gọi Facade xử lý kiểm tra đúng sai và cộng điểm ngầm vào Singleton
//            LearningFacade.checkAndReward(userAns, correctAns);
//            
//            // Làm xong ép app quay về màn hình chính Dashboard
//            App.setRoot("Dashboard");
//        }
//    }

    @FXML private Label lblQuestionText;
    @FXML private TextField txtAnswer;
    @FXML private Button btnHint; // Nút xem gợi ý vừa thêm

    // Biến tĩnh dùng để hứng câu hỏi từ Dashboard truyền sang
    private static Questions currentQuestion;

    public static void setQuestion(Questions q) {
        currentQuestion = q;
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        if (currentQuestion != null && lblQuestionText != null) {
            lblQuestionText.setText(currentQuestion.getQuestionText());
        // Reset lại nút gợi ý mở ra là bấm được bình thường
            if (btnHint != null) {
                btnHint.setDisable(false);
            }
        }
    }

    // 3. Hàm xử lý khi người dùng bấm nút "Xem Gợi Ý" (Dùng Decorator Pattern)
    @FXML
    private void handleShowHint() {
        if (currentQuestion != null && lblQuestionText != null) {
            // Áp dụng Decorator bọc lấy câu hỏi hiện tại để "trang trí" thêm văn bản gợi ý
            com.ltd.englishlearningapp.decorator.QuestionDecorator decorated = 
                new com.ltd.englishlearningapp.decorator.QuestionDecorator(currentQuestion);
            
            // Cập nhật lại nhãn hiển thị câu hỏi kèm dòng chữ bóng đèn gợi ý
            lblQuestionText.setText(decorated.getQuestionText());
            
            // Bấm xem một lần rồi thì vô hiệu hóa nút đi để tránh spam
            if (btnHint != null) {
                btnHint.setDisable(true);
            }
        }
    }

    // 4. Hàm xử lý khi người dùng bấm nút "Nộp Bài" (Dùng Facade Pattern)
    @FXML
    private void handleSubmitAnswer() throws IOException {
        System.out.println("Nguoi dung bam nop bai");
        if(currentQuestion != null && txtAnswer != null){
            String useAns = txtAnswer.getText();
            String correctAns = currentQuestion.getCorrectAnswer();
            
            //Kiem tra dap an nguoi dung nhap la dung hay sai
            boolean isVip = currentQuestion.getQuestionText().contains("[Bai Vip]");
            
            LearningFacade.checkAndReward(useAns, correctAns, isVip);
            
           
            try{
                App.setRoot("Dashboard");
            }
            catch (java.io.IOException e){
                e.printStackTrace();          
            }
           
        }
        
    }
    
}
