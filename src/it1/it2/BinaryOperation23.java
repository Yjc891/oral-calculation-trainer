package it2;

import java.util.HashSet;
import java.util.Random;

public class BinaryOperation23 {
    public static void main(String[] args) {
        Random rand = new Random();
        HashSet<String> generatedSet = new HashSet<>();
        int count = 0;
        
        System.out.println("50道无重复的混合加减法题（带答案）：");
        while (count < 50) {
            int a = rand.nextInt(100);
            int b = rand.nextInt(100);
            char operator = rand.nextBoolean() ? '+' : '-';
            
            if (operator == '-' && a < b) {
                int temp = a;
                a = b;
                b = temp;
            }
            
            int result = (operator == '+') ? (a + b) : (a - b);
            
            if ((operator == '+' && result > 100) || 
                (operator == '-' && result < 0)) {
                continue;
            }
            
            String normalizedExpr;
            if (operator == '+') {
                int small = Math.min(a, b);
                int large = Math.max(a, b);
                normalizedExpr = small + "+" + large;
            } else {
                normalizedExpr = a + "-" + b;
            }
            
            if (generatedSet.contains(normalizedExpr)) {
                continue;
            }
            
            generatedSet.add(normalizedExpr);
            count++;
            
            System.out.printf("%2d. %2d %c %2d = %-3d\t", 
                              count, a, operator, b, result);
            if (count % 5 == 0) {
                System.out.println();
            }
        }
        
        System.out.println("\n实际生成题目数量: " + count);
        System.out.println("集合大小（应等于题目数量）: " + generatedSet.size());
    }
}