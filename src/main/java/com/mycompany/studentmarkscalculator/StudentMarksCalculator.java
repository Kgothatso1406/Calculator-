
          /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.studentmarkscalculator;

import java.util.Scanner;

/**
 *
 * @author user
 */
public class StudentMarksCalculator {

    public static void main(String[] args) {
        //Scanner o bject to allow user input 
        Scanner input = new Scanner(System.in);
        //Creating object of student class
        Student student = new Student();
     
        //Declaring variables
     String studentId;
     String studentName;
     double firstMark;
     double secondMark;
     double thirdMark;
     
        
        //Ask user to enter their details
          System.out.print("Please enter student ID: ");
          studentId = input.nextLine();
          student.setStudentID(studentId);
          
         System.out.print("Please enter studentName: ");
          studentName = input.nextLine();
          student.setStudentName(studentName);
          
          //entering 3 marks
           System.out.print("Please enter firstMark: ");
          firstMark = input.nextDouble();
          student.setFirstMark(firstMark);
          
           System.out.print("Please enter secondMark: ");
          secondMark = input.nextDouble();
          student.setSecondMark(secondMark);
          
         System.out.print("Please enter thirdMark: ");
          thirdMark = input.nextDouble();
          student.setThirdMark(thirdMark);
 
        
        
      //display results
        System.out.println("\n--- Student Details --- ");
        System.out.println("ID: " +student.getStudentID());
        System.out.println("StudentName:  " + student.getStudentName());
        System.out.println("Average mark: " + student.calculateAverage());
        
        //close scanner
        input.close();

    }
}
