/**
 * Problem: Q0.192 - Check Adam Number
 * Category: Math
 * Difficulty: Beginner
 * Level: Level 2
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-30
 * Language: java
 */

import java.util.Scanner;

public class Main {
  static int reverseNum(int n)
  {
    int rev=0;
    while(n>0)
      {
        rev=(rev*10)+(n%10);
        n/=10;
      }
    return rev;
  }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
      int n=sc.nextInt();
      int N=n*n;
      int u=reverseNum(n);
      int U=u*u;
      if(N==reverseNum(U))
        System.out.print("Yes");
      else
        System.out.print("No");
      
    }
}
