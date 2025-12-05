import java.lang.*;
import java.util.Scanner;
class bigger{
	public static void main(String args[])
	{
		Scanner getValue=new Scanner(System.in);
		System.out.println("Enter the first number:");
		int a=getValue.nextInt();
		System.out.println("Enter the Second number:");
		int b=getValue.nextInt();
		if(a > b)
		{
			System.out.println("First is bigger");
		}
		else
		{
			System.out.println("Second is bigger");
		}
	}
}
		
		