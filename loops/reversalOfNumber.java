package loops;
import java.util.Scanner;
public class reversalOfNumber {
    public static void main(String args[]){
        Scanner s = new Scanner(System.in);
        int n,r;
        int rev = 0;
        System.out.printf("Enter the digit to reverse: ");
        n = s.nextInt();
        int m = n;
        //while loop
        while(n>0){
            r = n%10;//for remainder
            rev = rev*10+r;//prepare the reverse
            n = n/10;//for quetient
        }
        System.out.println("Reversal is: "+rev);
        //checking Palindrome
        if(rev == m){
            System.out.println("It is an Palindrome");
        }
        else{
            System.out.println("It is not an Palindrome");
        }
    }
}
