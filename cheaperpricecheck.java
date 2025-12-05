import java.lang.*;
import java.util.Scanner;
class cheaperpricecheck
{
	public static void main(String args[])
	{
		Scanner getValue=new Scanner(System.in);
		System.out.println("Enter prize 1:");
		int first=getValue.nextInt();
		System.out.println("Enter prize 2:");
		int second=getValue.nextInt();
		if(first < second)
		{
			System.out.println("Price one is cheaper");
		}
		else
		{
			System.out.println("Price two is cheaper");
		}
	}
}