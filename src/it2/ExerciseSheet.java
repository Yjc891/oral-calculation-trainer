java

¸´ÖÆ

ÏÂÔØ
package it3;

import java.util.ArrayList;

public class ExerciseSheet {
    private ArrayList<Exercise> list = new ArrayList<Exercise>();
    
    public void add(Exercise e) {
        list.add(e);
    }
    
    public void print() {
        for(int i = 0; i < list.size(); i++) {
            Exercise e = list.get(i);
            System.out.println((i + 1) + ". " + e.getOperation());
        }
    }
}