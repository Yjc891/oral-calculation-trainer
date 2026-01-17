package it3; 
public class MainTest { 
    public static void main(String[] args) { 
        ExerciseSheet s = new ExerciseSheet(); 
        s.add(new Exercise(new Addition(10,20))); 
        s.add(new Exercise(new Subtraction(50,30))); 
        s.print(); 
    } 
} 
