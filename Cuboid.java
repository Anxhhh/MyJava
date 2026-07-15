import java.util.Scanner;
public class Cuboid 
{
    public static void main (String args[])
    {
        int l,b,h;
        int totalArea;
        Scanner s = new Scanner (System.in);
        System.out.printf("Enter the length: ");
        l = s.nextInt();
        System.out.printf("Enter the breath: ");
        b = s.nextInt();
        System.out.printf("Enter the height: ");
        h = s.nextInt();
        totalArea = 2*(l*b+l*h+b*h);
        System.out.println("Total area is: " + totalArea);
        int Volume = l*b*h;
        System.out.println("Total volume is: " + Volume);

        
    }   
}
