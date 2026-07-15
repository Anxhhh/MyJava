package loops;
import java.util.*;
public class multiplicationTable {
    public static void main (String args[]){
        Scanner s = new Scanner(System.in);
        int n;
        System.out.printf("Enter the table: ");
        n = s.nextInt();
        //table
        for(int i = 1; i<=10; i++){
            System.out.println(n + " * " + i + " = " + n*i);
        }
    }
}
