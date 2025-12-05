import java.lang.*;
import java.util.Scanner;
class percentagecheck{
	public static void main(String args[])
	{
		Scanner getValue=new Scanner(System.in);
		System.out.println("Enter Percentage:");
		int percentage=getValue.nextInt();
		if(percentage > 90)
		{
			System.out.println("Excellent");
		}
		else
		{
			System.out.println("Good");
		}
	}
}