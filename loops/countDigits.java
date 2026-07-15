package loops;

import java.util.Scanner;

public class countDigits {
    public static void main (String args[]){
        Scanner s = new Scanner(System.in);
        int n;
        int count=0;
        System.out.println("Enter the digit: ");
        n = s.nextInt();
        //While Loop
        while(n>0){
            n = n/10;
            count++;
        }
        System.out.println(count);
    }
}
