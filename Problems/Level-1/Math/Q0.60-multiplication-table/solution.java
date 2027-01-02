/**
 * Problem: Q0.60 - Multiplication Table
 * Category: Math
 * Difficulty: Beginner
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2027-01-02
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
      int n=sc.nextInt();
      int m=sc.nextInt();
      for(int i=1;i<=n;i++)
        System.out.println(i +" * "+ m +" = "+ i*m);
    }
}
