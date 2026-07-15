package loops;
import java.util.*;
public class factorial {
    public static void main (String args[]){
        Scanner s = new Scanner (System.in);
        int n;
        int fact = 1;
        System.out.printf("Enter the factorial: ");
        n = s.nextInt();
        //loop
        for(int i = 1; i<=n; i++){
            fact = fact*i;
        }
        System.out.println("Factorial of "+ n +" is "+ fact);
    }
}
