/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.studentmarkscalculator;

/**
 *
 * @author user
 */
class Student {
    
    //Declaring private variables
    private String studentId;
    private String studentName;
    private double firstMark;
    private double secondMark;
    private double thirdMark;
    
    //getters and setters for studentId
    public String getStudentID(){
        return studentId;
    }
    public void setStudentID(String studentId){
        this.studentId = studentId;
    }
    
    //getters and setters for name
    public String getStudentName(){
        return studentName;
    }
    public void setStudentName(String studentName){
        this.studentName = studentName;
    }
    //getters and setters for first mark
    public double getFirstMark(){
        return firstMark;  
    }
    public void setFirstMark(double firstMark){
        this.firstMark = firstMark;
       } 
    //getters and setters for second mark
    public double getSecondMark(){
        return secondMark;  
    }
    public void setSecondMark(double secondMark){
        this.secondMark = secondMark;
    }
     //getters and setters for third mark
    public double getThirdMark(){
        return thirdMark;  
    }
    public void setThirdMark(double thirdMark){
        this.thirdMark = thirdMark;
    }
    //method to calculate average
    public double calculateAverage() {
        double total = firstMark + secondMark + thirdMark;
        double average = total/3;
        return average;
    }

    
    
    }

