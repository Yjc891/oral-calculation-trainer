package it3; 
public class BinaryOperation { 
    private int left, right; 
    private char operator; 
    public BinaryOperation(int l, int r, char op) { 
        left = l; 
        right = r; 
        operator = op; 
    } 
    public String toString() { 
        return left + " " + operator + " " + right; 
    } 
} 
