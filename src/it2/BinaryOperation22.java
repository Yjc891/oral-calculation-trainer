package it2;

import java.util.Random;

public class BinaryOperation22 {
    public static void main(String[] args) {
        Random rand = new Random();
        int count = 0;
        
        System.out.println("50道结果在0-100以内的加减法题（带答案）：");
        while (count < 50) {
            int a = rand.nextInt(100);
            int b = rand.nextInt(100);
            char operator = rand.nextBoolean() ? '+' : '-';
            
            int result = (operator == '+') ? (a + b) : (a - b);
            
            if ((operator == '+' && result <= 100) || 
                (operator == '-' && result >= 0)) {
                count++;
                System.out.printf("%2d. %2d %c %2d = %-3d\t", 
                                  count, a, operator, b, result);
                if (count % 5 == 0) {
                    System.out.println();
                }
            }
        }
    }
}