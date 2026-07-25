/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ltd.englishlearningapp.decorator;

import com.ltd.englishlearningapp.factory.Questions;

/**
 *
 * @author letha
 */
public class QuestionDecorator implements Questions{
    protected Questions decoratedQuestion;

    public QuestionDecorator(Questions decoratedQuestion) {
        this.decoratedQuestion = decoratedQuestion;
    }

    @Override
    public String getQuestionText() {
        // Lấy câu hỏi gốc kèm theo dòng chữ gợi ý xuống hàng
        return decoratedQuestion.getQuestionText() + "\n\n💡 " + decoratedQuestion.getHint();
    }

    @Override
    public String getCorrectAnswer() {
        return decoratedQuestion.getCorrectAnswer();
    }

    @Override
    public String getHint() {
        return decoratedQuestion.getHint();
    }
}
