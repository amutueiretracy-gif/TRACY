

package com.tracie.loops.loops;
   import java.util.Scanner;

public class Loops {

    public static void main(String[] args) {
      Scanner s = new Scanner(System.in);
      
      System.out.println("Enter a value less than 10");
      int j =s.nextInt();
      do{
         System.out.println(j+=j);
      
      } while(j <40);
}
}
