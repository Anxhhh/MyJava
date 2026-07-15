import java.util.Scanner;
public class incDec 
{
    public static void main (String args[])
    {
        Scanner s = new Scanner (System.in);
        float x;
        System.out.printf("Enter the value of x: ");
        x = s.nextFloat();
        x++; // increment operation
        System.out.println("Incremented value of x is: " + x);
        float y;
        System.out.printf("Enter the value of y: ");
        y = s.nextFloat();
        y--; // decrement operation
        System.out.println("Decremented value of y is: " + y);
    }    
}
