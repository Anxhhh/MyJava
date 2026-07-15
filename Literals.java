public class Literals {
    public static void main (String args[])
    {
        // For using Short other wise it is condsidered as a Integer
        short x = 459;
        System.out.println(x);
        // For using Long we use L or l other wise it is condsidered as a Integer
        long a = 999_999_999_999L;
        System.out.println(a);
        // For using Float we use F or f other wise it is condsidered as a Double
        float b = 45.99F;
        System.out.println(b);
        // always considered as Double
        double c = 239.99;
        System.out.println(c);
        // For using Charactor Single Quote it hold value of only 2 byte
        char A = 'A';
        System.out.println(A);
        // For using String Double Quote it can hold the value more than 2 bytes
        String B = "Java";
        System.out.println(B);
    }
}