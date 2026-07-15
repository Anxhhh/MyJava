package loops;
import java.util.Scanner;
public class displayDigits {
    public static void main (String args[]){
        Scanner s = new Scanner(System.in);
        int n;
        System.out.println("Enter the digit: ");
        n = s.nextInt();
        //while loop
        while(n>0){
            int r = n % 10;
                n = n / 10;
                System.out.println(n);
        }
    }
}
