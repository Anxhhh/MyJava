import java.util.Scanner;
public class Arithmetic 
{
    public static void main (String args[])  
    {
        Scanner s = new Scanner (System.in);
        int a, b, c, d;
        c = 100;
        System.out.printf("Enter the value of a: ");
        a = s.nextInt();
        System.out.printf("Enter the value of b: ");
        b = s.nextInt();
        d = (a+b)/(2*c); // formula changed precedene 
        System.out.println("The result of the expression is: " + c );
    }
}
