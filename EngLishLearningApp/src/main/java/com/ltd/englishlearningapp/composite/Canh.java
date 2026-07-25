/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ltd.englishlearningapp.composite;

import java.util.ArrayList;
import java.util.List;
import javafx.scene.control.TreeItem;

/**
 *
 * @author letha
 */
public class Canh implements CourseComponent{
    private String name;
    private List<CourseComponent> children = new ArrayList<>();

    public Canh(String name) {
        this.name = name;
    }
    
    
   public void add(CourseComponent course){
       children.add(course);
   }
   
   @Override
   public TreeItem<String> convertToTreeItem(){
       TreeItem<String> item = new TreeItem<>("📁 " + name);
        item.setExpanded(true); // Tự động bung menu ra
        for (CourseComponent child : children) {
            item.getChildren().add(child.convertToTreeItem()); // Đệ quy tạo nhánh con
        }
        return item;
   }
}
