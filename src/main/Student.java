/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

import java.util.Scanner;

/**
 *
 * @author NCPC
 */
public class Student {
    String studentId;
    String name;
    String dob;
    String phoneNumber;
    String major;
    double mathPoint;
    double physicsPoint;

    public Student(String studentId, String name, String dob, String phoneNumber, String major) {
        this.studentId = studentId;
        this.name = name;
        this.dob = dob;
        this.phoneNumber = phoneNumber;
        this.major = major;
    }
    
    public static void nameClass(){
        System.out.println("Day la class Student!");
    }
    
    public void enterPoint(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Math Point:");
        this.mathPoint = Double.parseDouble(sc.nextLine() )  ;
        System.out.println("Enter Physics Point:");
        this.physicsPoint = Double.parseDouble(sc.nextLine() )  ;
    }
    
    public double getAverage(){
        double res =( this.mathPoint + this.physicsPoint ) / 2;
        
        return res;
    }
    

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }
    
    
}
