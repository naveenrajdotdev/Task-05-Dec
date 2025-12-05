import java.lang.*;
import java.util.Scanner;
class votecheck{
	public static void main(String args[])
	{
		Scanner getValue=new Scanner(System.in);
		System.out.println("Enter your age:");
		int age=getValue.nextInt();
		if(age > 17)
		{
			System.out.println("Eligible");
		}
		else
		{
			System.out.println("Not Eligible");
		}
	}
}