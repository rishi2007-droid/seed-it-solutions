/**
 * Problem: Q0.66 - Count Factors of a Number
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
      int count=0;
      for(int i=1;i<=n;i++)
        if(n%i==0)
          count++;
      System.out.println(count);
    }
}
