/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ltd.englishlearningapp.factory;

/**
 *
 * @author letha
 */
public class QuestionFactory {
    public static Questions createQuestions(String type){
        if(type == null) 
            return null;
        
        if(type.equalsIgnoreCase("GRAMMAR")){
            return new GrammarQuestions();  
        }
        else if(type.equalsIgnoreCase("VOCABULARY")){         
            return new VocabularyQuestions();
        }
        return null;
    }
}
