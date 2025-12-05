import java.lang.*;
import java.util.Scanner;
class freezecheck{
	public static void main(String args[])
	{
		Scanner getValue=new Scanner(System.in);
		System.out.println("Temperature:");
		int temperature=getValue.nextInt();
		if(temperature < 0)
		{
			System.out.println("water freezes");
		}
		else
		{
			System.out.println("not frozen");
		}
	}
}