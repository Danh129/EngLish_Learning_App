/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ltd.englishlearningapp.composite;

import javafx.scene.control.TreeItem;

/**
 *
 * @author letha
 */
//Lop Lesson la lop la cua CourseComponent
public class Lesson implements CourseComponent{
    private String title;

    public Lesson(String title) {
        this.title = title;
    }
    
    @Override
    public TreeItem<String> convertToTreeItem(){
        return new TreeItem<>(" " + title);
    }
}
