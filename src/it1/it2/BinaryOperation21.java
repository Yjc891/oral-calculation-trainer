package it2;

import java.util.Random;

public class BinaryOperation21 {
    public static void main(String[] args) {
        Random rand = new Random();
        
        System.out.println("生成50道100以内的加减法算式题：");
        for (int i = 1; i <= 50; i++) {
            int a = rand.nextInt(100);
            int b = rand.nextInt(100);
            char operator = rand.nextBoolean() ? '+' : '-';
            
            System.out.printf("%2d. %2d %c %2d = %n", i, a, operator, b);
        }
    }
}