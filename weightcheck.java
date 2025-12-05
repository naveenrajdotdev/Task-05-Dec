import java.lang.*;
import java.util.Scanner;
class weightcheck{
	public static void main(String args[])
	{
		Scanner getValue=new Scanner(System.in);
		System.out.println("Enter your weight:");
		int weight=getValue.nextInt();
		if(weight < 50)
		{
			System.out.println("cannot donate");
		}
		else
		{
			System.out.println("can donate");
		}
	}
}