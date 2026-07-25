/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ltd.englishlearningapp.model;

//Nay nhu singleton luu nguoi dung xuyen suot 
//B1
/**
 *
 * @author letha
 */
public class UserSession {
    private static volatile UserSession instance;
    private String username;
    private int point = 10;
    
    private UserSession(){} // khoa khong cho new bua bai
    
    public static UserSession getInstance(){
        if(instance == null){
            synchronized (UserSession.class) {
                if(instance == null){
                    instance = new UserSession();
                }
                
            }
        }
        return instance;
    }

    /**
     * @return the username
     */
    public String getUsername() {
        return username;
    }

    /**
     * @param username the username to set
     */
    public void setUsername(String username) {
        this.username = username;
    }

    /**
     * @return the point
     */
    public int getPoint() {
        return point;
    }
    
    public void addPoint(int pts){
        this.point += pts;
    }
}
