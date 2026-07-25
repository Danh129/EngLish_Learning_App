/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ltd.englishlearningapp.factory;

/**
 *
 * @author letha
 */
public class GrammarQuestions implements Questions{
    @Override
    public String getQuestionText(){
        return "[Ngu phap] Dien vao cho trong: She ___ (go) to school every day.";
    }
    
    @Override
    public String getCorrectAnswer(){
        return "goes";
    }
    
    @Override
    public String getHint() {
        return "Goi y: Chu ngu la 'She' (Ngoi thu 3 so it), dong tu 'go' can them 'es'.";
    }
}
