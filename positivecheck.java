import java.lang.*;
import java.util.Scanner;
class positivecheck{
	public static void main(String args[])
	{
		Scanner getValue=new Scanner(System.in);
		System.out.println("Enter the number:");
		int number=getValue.nextInt();
		if(number > 0)
		{
			System.out.println("positive");
		}
		else
		{
			System.out.println("negative or zero");
		}
	}
}