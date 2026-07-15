/*class Variables
{
    public static void main (String args[])
    {
        int x = 200; //varaible is X and value stored in it is 200
        System.out.println("Value of x is: " + x);
    }
}

import java.util.*;
class Variables
{
    public static void main(String args[])
    {
        Scanner s = new Scanner(System.in); // it is used to take the inputs from the keyboard
        byte a,b,c; // byte only contains integer values of 2 bytes
        System.out.println("Enter the value of a: ");
        a = s.nextByte();
        System.out.println("Enter the value of b: ");
        b = s.nextByte();
        System.out.println("Value of a is " + a + " and value of b is " + b );
    }
}*/

import java.util.*;
class Variables
{
    public static void main (String args[])
    {
        Scanner s = new Scanner (System.in);
        String a; // capable to store multiple charactors
        char b = 'D'; // capable to store single charactor
        System.out.println("Enter the value of charactor: ");
        a = s.next();
        System.out.println("Value of a is " + a + " and the value of char is: " + b);
    }
}