package loops;
import java.util.*;
public class sumOfNumbers {
    public static void main (String args[]){
        Scanner s = new Scanner(System.in);
        int n;
        int sum = 0;
        System.out.println("Enter the sum of to add: ");
        n = s.nextInt();
        //Loop
        for(int i = 1; i <= n; i++)
        {
            sum = sum + i;
        }
        System.out.println(sum);
    }
}
