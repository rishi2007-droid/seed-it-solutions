/**
 * Problem: Q0.212 - Count Zeros and Ones in Binary Array
 * Category: Arrays
 * Difficulty: Beginner
 * Level: Level 2
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-30
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
      int n=sc.nextInt();
      int[] arr=new int[n];
      int z=0;
      int o=0;
      for(int i=0;i<n;i++)
        {
          int val=sc.nextInt();
          if(val==0)
            z++;
          else
            o++;
        }
      System.out.println("0:"+z);
      System.out.println("1:"+o);
    }
}
