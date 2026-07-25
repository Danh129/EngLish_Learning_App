/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ltd.englishlearningapp.composite;

import com.ltd.englishlearningapp.model.UserSession;
import javafx.scene.control.TreeItem;

/**
 *
 * @author letha
 */
//Dung Proxy de chan khi diem so kh du ma nguoi dung muon lam bai Vip
public class LessonProxy implements CourseComponent{
    private Lesson realLesson;
    //So diem toi thieu de mo dc bai Vip
    private int requiredPoint;

    public LessonProxy(String title, int requiredPoint) {
        this.realLesson = new Lesson(title);
        this.requiredPoint = requiredPoint;
    }
    
    //kiem tra user du dieu kien de hoc dc bai Vip nay kh?
    public boolean isAccessible(){
        int currentPoint = UserSession.getInstance().getPoint();
        return currentPoint >= requiredPoint;
    }
    
    public String getTitle(){
        return realLesson.convertToTreeItem().getValue().replace(" ", " ");
    }
    
    @Override
    public TreeItem<String> convertToTreeItem(){
        //neu kh du diem thi hien thi len khoa
        if (!isAccessible()) {
            return new TreeItem<>("🔒 " + getTitle() + " (Cần " + requiredPoint + " XP)");
        }
        return realLesson.convertToTreeItem();
    }
    
    
}
