package Conditional;
import java.util.*;
public class grades {
    public static void main (String args[]){
        char A='A';
        char B='B';
        char C='C';
        char F='F';
      Scanner s = new Scanner(System.in);
      System.out.println("Enter your marks in English out of 60: ");
      int a = s.nextInt();
      System.out.println("Enter your marks in Maths out of 60: ");
      int b = s.nextInt();
      System.out.println("Enter your marks in Physics out of 60: ");
      int c = s.nextInt();
      float avg = (float)(a+b+c)/2;
      //conditions
    if (avg >= 70){
        System.out.println("Your grade is: "+ A);
    }
    else if(avg>=60 && avg<70){
        System.out.println("Your grade is: "+ B);
    }
    else if(avg>=50 && avg<40){
        System.out.println("Your grade is: "+C);
    }
    else{
        System.out.println("Your grade is: "+F);
    }
}
}
