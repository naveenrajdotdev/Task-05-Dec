import java.lang.*;
import java.util.Scanner;
class largecheck{
	public static void main(String args[])
	{
		Scanner getValue=new Scanner(System.in);
		System.out.println("Enter your number:");
		int number=getValue.nextInt();
		if(number > 999)
		{
			System.out.println("large number");
		}
		else
		{
			System.out.println("small number");
		}
	}
}