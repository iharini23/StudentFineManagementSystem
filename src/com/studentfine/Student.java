package com.studentfine;

public class Student {
    private int studentId;
    private String name;
    private String email;
    private double balance;
    public Student(int studentId, String name, String email) {
        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.balance = 0;
    }
    public int getStudentId() { 
    	return studentId; 
    }
    public String getName() { 
    	return name; 
    }
    public String getEmail() { 
    	return email; 
    }
    public double getBalance() { 
    	return balance; 
    }
    public void setName(String name) { 
    	this.name = name; 
    }
    public void setEmail(String email) { 
    	this.email = email; 
    }
    public void addBalance(double amount) {
        balance += amount;
    }
    public void reduceBalance(double amount) {
        balance -= amount;
    }
}