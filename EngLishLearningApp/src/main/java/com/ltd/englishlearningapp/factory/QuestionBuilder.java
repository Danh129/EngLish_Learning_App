/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ltd.englishlearningapp.factory;

/**
 *
 * @author letha
 */
public interface QuestionBuilder {
    QuestionBuilder builQuestionText(String text);
    QuestionBuilder builCorrectAnswer(String answer);
    QuestionBuilder builHint(String hint);
    CustomQuestion getResult();
}
