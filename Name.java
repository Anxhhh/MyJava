import java.lang.*;
import java.util.Scanner;
class Name
{
	public static void main (String args[])
	{
		Scanner s=new Scanner(System.in);
		String name, lastname;
		System.out.println("Please enter your First name");
		name = s.nextLine();
		System.out.println("Please enter your last name");
		lastname = s.nextLine();
		System.out.println("Hey!" + name + " " + lastname);
	}
}