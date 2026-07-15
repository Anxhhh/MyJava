import java.util.Scanner;
public class Quad 
{
    public static void main(String args[])
    {
        int a,b,c;
        double r1,r2;
        Scanner sc = new Scanner (System.in);
        System.out.printf("Enter the value of a: ");
        a = sc.nextInt();
        System.out.printf("Enter the value of b: ");
        b = sc.nextInt();
        System.out.printf("Enter the value of c: ");
        c = sc.nextInt();
        r1 = (-b+Math.sqrt(b*b-4*a*c))/((2*a));
        r2 = (-b-Math.sqrt(b*b-4*a*c))/((2*a));
        System.out.println("Roots are "+r1+" and "+r2);
    }
}
