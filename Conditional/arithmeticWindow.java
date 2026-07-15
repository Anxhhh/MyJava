package Conditional;
import java.util.*;
public class arithmeticWindow {
    public static void main(String args[]){
        System.out.println("Welcome to Terminal Calculater");
        System.out.println("******************************");
        System.out.println("Press 1 for Addition");
        System.out.println("Press 2 for Subtraction");
        System.out.println("Press 3 for Multiplication");
        System.out.println("******************************");
        int a,b,c,d;
        Scanner s = new Scanner(System.in);
        a = s.nextInt();
        //Switch Cases
        switch(a){
            case 1: System.out.println("******Addition Terminal******");
                //Addition Window
                    System.out.println("Enter the variables to Add: ");
                    b = s.nextInt();
                    c = s.nextInt();
                    d = b+c;
                    System.out.println("Addition of "+b+" and "+c+" is: "+d);
                    break;
            case 2: System.out.println("*****Subtraction Terminal*****");
                //Subtraction Window
                    System.out.println("Enter the variables to Subtract: ");
                    b = s.nextInt();
                    c = s.nextInt();
                    d = b-c;
                    System.out.println("Subtraction of "+b+" and "+c+" is: "+d);
                    break;
            case 3: System.out.println("*****Multiplication Terminal*****");
                //Multiplication Window
                    System.out.println("Enter the variables to Multiply: ");
                    b = s.nextInt();
                    c = s.nextInt();
                    d = b*c;
                    System.out.println("Multiplication of "+b+" and "+c+" is: "+d);
                    break;
            default: System.out.println("Invalid Input!");
        }
    }
}
