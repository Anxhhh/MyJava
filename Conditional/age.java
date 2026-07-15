package Conditional;
import java.util.*;
public class age {
    public static void main (String args[]){
        int Age;
        Scanner s = new Scanner(System.in);
        System.out.printf("Enter the age: ");
        Age = s.nextInt();
        //conditional statements to varify Age
        if(Age >= 18){
            System.out.println("Your age is " + Age + " you are Adult");
        }
        //nested else if ladder 
        else if (Age == 16) {
            System.out.println("Your age is " + Age + " you are Adult in UK");
        }
        else if (Age <= 10){
            System.out.println("Your age is " + Age + " you are minor");
        }
        else{
            System.out.println("You age is "+ Age + " you are not an Adult");
        }
    }
}
