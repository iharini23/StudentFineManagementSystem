package com.studentfine;

public class Payment {
    private int paymentId;
    private int studentId;
    private String fineType;
    private double amount;
    private String date;
    public Payment(int paymentId, int studentId, String fineType, double amount, String date) {
        this.paymentId = paymentId;
        this.studentId = studentId;
        this.fineType = fineType;
        this.amount = amount;
        this.date = date;
    }
    public int getPaymentId(){ 
    	return paymentId; 
    }
    public int getStudentId() { 
    	return studentId; 
    }
    public String getFineType() { 
    	return fineType; 
    }
    public double getAmount() { 
    	return amount; 
    }
    public String getDate() { 
    	return date; 
    }
    public void setAmount(double amount) { 
    	this.amount = amount; 
    }
}