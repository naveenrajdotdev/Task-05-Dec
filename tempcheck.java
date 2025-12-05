import java.lang.*;
import java.util.Scanner;
class Tempcheck{
	public static void main(String args[])
	{
		Scanner getValue=new Scanner(System.in);
		System.out.println("Temperature:");
		int temperature=getValue.nextInt();
		if(temperature > 40)
		{
			System.out.println("very hot");
		}
		else
		{
			System.out.println("normal");
		}
	}
}