import java.util.Scanner;
public class Area
/*{
    public static void main (String args[])
    {
        float b,h,area;
        Scanner ar = new Scanner (System.in); // take the inputs
        System.out.printf("Enter the base: ");
        b = ar.nextFloat();
        System.out.printf("Enter the height: ");
        h = ar.nextFloat();
        area = (float)1/2*(b*h); // formula for the area of rectangle
        System.out.println("Area is: " + area);
    }    
}*/
{
    public static void main (String args[])
    {
        int a,b,c;
        float s;
        Scanner sc = new Scanner (System.in);
        System.out.printf("Enter the value of a: ");
        a = sc.nextInt();
        System.out.printf("Enter the value of b: ");
        b = sc.nextInt();
        System.out.printf("Enter the value of c: ");
        c = sc.nextInt();
        s =(a+b+c)*2f;
        System.out.println("Value of s is: " + s);
        double area = Math.sqrt(s*(s-a)*(s-b)*(s-c)); // math.sqrt take take the double value
        System.out.println("Area of the expression is: " + area);
}
}