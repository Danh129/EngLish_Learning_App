/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ltd.englishlearningapp.factory;

/**
 *
 * @author letha
 */
//dung factory dat cau hoi chua su dung database
public class VocabularyQuestions implements Questions{
    @Override
    public String getQuestionText() {
        return "[Tu vung] Tu nao sau day co nghia la 'Qua tao'?";
    }
    @Override
    public String getCorrectAnswer() {
        return "apple";
    }
    
    @Override
    public String getHint() {
        return "Goi y: Tu nay bat dau bang chu 'a' và ket thuc bang chu 'e'.";
    }
}
