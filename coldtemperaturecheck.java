import java.lang.*;
import java.util.Scanner;
class coldtemperaturecheck{
	public static void main(String args[])
	{
		Scanner getValue=new Scanner(System.in);
		System.out.println("Enter Temperature:");
		int temp=getValue.nextInt();
		if(temp < 15)
		{
			System.out.println("Cold...");
		}
		else
		{
			System.out.println("Warm");
		}
	}
}