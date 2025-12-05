import java.lang.*;
import java.util.Scanner;
class heavyweight{
	public static void main(String args[])
	{
		Scanner getValue=new Scanner(System.in);
		System.out.println("Enter the first person weight:");
		int a=getValue.nextInt();
		System.out.println("Enter the Second person weight:");
		int b=getValue.nextInt();
		if(a > b)
		{
			System.out.println("First is havier");
		}
		else
		{
			System.out.println("Second is havier");
		}
	}
}