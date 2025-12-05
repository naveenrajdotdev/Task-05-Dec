import java.lang.*;
import java.util.Scanner;
class distancecompare{
	public static void main(String args[])
	{
		Scanner getValue=new Scanner(System.in);
		System.out.println("Enter distance one:");
		int distance1=getValue.nextInt();
		System.out.println("Enter distance two:");
		int distance2=getValue.nextInt();
		if(distance1 > distance2)
		{
			System.out.println("Distance one is longer");
		}
		else
		{
			System.out.println("Distance two is longer");
		}
	}
}