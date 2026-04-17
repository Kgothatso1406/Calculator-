/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.studentmarkscalculator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;


/**
 *
 * @author Student
 */

//unit test for Student class
public class StudentTest {
    
    //test if average calculation works
    @Test
    public void testCalculateAverage(){
        //make a new student for testing
        Student student = new Student();
        
        //set test marks
        student.setFirstMark(60.0);
        student.setSecondMark(70.0);
        student.setThirdMark(80.0);
        
        //expected average is 210/3 = 70.0
        double expected = 70.0;
        double actual = student.calculateAverage();
        
        //check if they match
        assertEquals(expected, actual, 0.01);
    }
    //test getters and setters for ID
    @Test
    public void testSetAndGetStudentID(){
        Student student = new Student();
        student.setStudentID("SA0606141161087");
        
        //check if get returns wha we set
        assertEquals("SA0606141161087" , student.getStudentID());
    }
    //test getters and setters for name
    @Test
    public void testSetAndGetStudentName(){
        Student student = new Student();
        student.setStudentName("Kgothatso");
        
        //check if get returns what we set
        assertEquals("Kgothatso" , student.getStudentName());
    }
    
    }

    
   