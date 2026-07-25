/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ltd.englishlearningapp.factory;

/**
 *
 * @author letha
 */
public class CustomQuestion implements Questions{
    private String questionText;
    private String correctAnswer;
    private String hint;

    public CustomQuestion(String questionText, String correctAnswer, String hint) {
        this.questionText = questionText;
        this.correctAnswer = correctAnswer;
        this.hint = hint;
    }

    @Override
    public String getQuestionText(){
        return this.questionText;
    }
    
    @Override
    public String getCorrectAnswer(){
        return this.correctAnswer;
    }
    
    @Override
    public String getHint(){
        return this.hint;
    }
    
    
    
}
