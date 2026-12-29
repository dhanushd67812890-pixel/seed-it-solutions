/**
 * Problem: Q0.276 - Run Length Encoding
 * Category: Strings
 * Difficulty: Beginner
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-29
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s=sc.nextLine();
      char ch =s.charAt(0);
      int count=1;
      for(int i=1;i<s.length();i++){
       if(s.charAt(i)==ch) {
         count++;
       }else{
         System.out.print(ch+""+count);
         ch=s.charAt(i);
         count=1;
       }
      }
      System.out.print(ch+""+count);
    }
}
