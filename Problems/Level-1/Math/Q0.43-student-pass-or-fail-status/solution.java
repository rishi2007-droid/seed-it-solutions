/**
 * Problem: Q0.43 - Student Pass or Fail Status
 * Category: Math
 * Difficulty: Beginner
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2027-01-01
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
      int mark= sc.nextInt();
      if(mark>=35)
        System.out.println("Pass");
      else 
        System.out.println("Fail");
    }
}
