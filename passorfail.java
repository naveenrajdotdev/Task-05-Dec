import java.lang.*;
import java.util.Scanner;
class passorfail{
	public static void main(String args[])
	{
		Scanner getValue=new Scanner(System.in);
		System.out.println("Enter your mark:");
		int mark=getValue.nextInt();
		if(mark > 34)
		{
			System.out.println("Pass");
		}
		else
		{
			System.out.println("Fail");
		}
	}
}