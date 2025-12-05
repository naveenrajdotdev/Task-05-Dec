import java.lang.*;
import java.util.Scanner;
class hightemperaturecheck{
	public static void main(String args[])
	{
		Scanner getValue=new Scanner(System.in);
		System.out.println("Enter Temperature:");
		int temp=getValue.nextInt();
		if(temp > 90)
		{
			System.out.println("Excellent");
		}
		else
		{
			System.out.println("Good");
		}
	}
}