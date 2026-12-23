/**
 * Problem: Q0.34 - Check Positive, Negative, or Zero
 * Category: Math
 * Difficulty: Beginner
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-23
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a=sc.nextInt();
      if(a<0)
        System.out.println("Negative");
      else if(a>0)
        System.out.println("Positive");
      else
        System.out.println("Zero");
        
    }
}
