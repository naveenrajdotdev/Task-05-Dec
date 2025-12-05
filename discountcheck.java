import java.lang.*;
import java.util.Scanner;
class scorecheck{
	public static void main(String args[])
	{
		Scanner getValue=new Scanner(System.in);
		System.out.println("Enter first score:");
		int first=getValue.nextInt();
		System.out.println("Enter second score:");
		int second=getValue.nextInt();
		if(first > second)
		{
			System.out.println("first is higher");
		}
		else
		{
			System.out.println("second is higher");
		}
	}
}