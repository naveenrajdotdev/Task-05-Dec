import java.lang.*;
import java.util.Scanner;
class tallerperson{
	public static void main(String args[])
	{
		Scanner getValue=new Scanner(System.in);
		System.out.println("Enter the first person height:");
		int a=getValue.nextInt();
		System.out.println("Enter the Second person height:");
		int b=getValue.nextInt();
		if(a > b)
		{
			System.out.println("First is taller");
		}
		else
		{
			System.out.println("Second is taller");
		}
	}
}