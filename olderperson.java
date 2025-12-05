import java.lang.*;
import java.util.Scanner;
class olderperson{
	public static void main(String args[])
	{
		Scanner getValue=new Scanner(System.in);
		System.out.println("Enter the first person age:");
		int a=getValue.nextInt();
		System.out.println("Enter the Second person age:");
		int b=getValue.nextInt();
		if(a > b)
		{
			System.out.println("First is older");
		}
		else
		{
			System.out.println("Second is older");
		}
	}
}