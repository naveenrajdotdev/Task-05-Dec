import java.lang.*;
import java.util.Scanner;
class negativecheck{
	public static void main(String args[])
	{
		Scanner getValue=new Scanner(System.in);
		System.out.println("Enter the number:");
		int number=getValue.nextInt();
		if(number < 0)
		{
			System.out.println("negative");
		}
		else
		{
			System.out.println("positive or zero");
		}
	}
}