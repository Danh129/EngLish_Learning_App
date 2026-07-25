/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ltd.englishlearningapp.factory;

/**
 *
 * @author letha
 */
public class correctQuestionBuilder implements QuestionBuilder{
    private String questionText;
    private String correctAnswer;
    private String hint;

   @Override
   public QuestionBuilder builQuestionText(String text){
       this.questionText = text;
       return this;
   }
   
   @Override
   public QuestionBuilder builCorrectAnswer(String answer){
       this.correctAnswer = answer;
       return this;
   }
   
   @Override
   public QuestionBuilder builHint(String hint){
       this.hint = hint;
       return this;
   }
   
   @Override
   public CustomQuestion getResult(){
       return new CustomQuestion(questionText, correctAnswer, hint);
   }
   
    
    
    
}
