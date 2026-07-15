import java.util.Scanner;
public class bitwise 
{
    public static void main (String args[])
    {
        Scanner s = new Scanner (System.in);
        int a,b,c,d,e;
        System.out.printf("Enter a: ");
        a = s.nextInt();
        System.out.printf("Enter b: ");
        b = s.nextInt();
        c = a&b; //AND operation
        d = a|b; //OR operation
        e = a^b; //XOR operation
        System.out.println("AND of a and b is: " + c);
        System.out.println("OR of a and b is: " + d);
        System.out.println("XOR of a and b is: " + e);
        //>> left shift, << right shift , >>> unsigned left shift and <<< unsigned right shift
    }    
}
