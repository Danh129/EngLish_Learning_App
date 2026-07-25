/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ltd.englishlearningapp;

import com.ltd.englishlearningapp.model.UserSession;
import javafx.scene.control.Alert;

/**
 *
 * @author letha
 */
public class LearningFacade {
    public static boolean checkAndReward(String userAnswer, String correctAnswer, boolean isVip) {
        int pointChange = 0;
        boolean isCorrect = userAnswer.trim().equalsIgnoreCase(correctAnswer.trim());
        
        //Dung nay khi ma chi can co cau tra loi dung
//        if (userAnswer.trim().equalsIgnoreCase(correctAnswer.trim())) {
//            UserSession.getInstance().addPoint(50); 
//            Alert alert = new Alert(Alert.AlertType.INFORMATION);
//            alert.setTitle("Chính Xác!");
//            alert.setHeaderText(null);
//            alert.setContentText("Chúc mừng! Bạn đã trả lời đúng và nhận được 50 XP.");
//            alert.showAndWait();
//            return true;
//        } else {
//            Alert alert = new Alert(Alert.AlertType.ERROR);
//            alert.setTitle("Sai Rồi");
//            alert.setHeaderText(null);
//            alert.setContentText("Rất tiếc! Đáp án đúng phải là: " + correctAnswer);
//            alert.showAndWait();
//            return false;
//        }

        //Dung nay khi muon tang diem khi tra loi True
        if(isCorrect){
            pointChange = isVip ? 50 : 20;
            UserSession.getInstance().addPoint(pointChange);
            
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Chính Xác!");
            alert.setHeaderText(null);
            alert.setContentText("Chúc mừng! Bạn đã trả lời đúng và nhận được 50 XP.");
            alert.showAndWait();
            return true;
        }
        else {
            pointChange = isVip ? -25 : -20;
            UserSession.getInstance().addPoint(pointChange);
            
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Sai Rồi");
            alert.setHeaderText(null);
            alert.setContentText("Rất tiếc! Đáp án đúng phải là: " + correctAnswer);
            alert.showAndWait();
            return false;
        }
    }
}
