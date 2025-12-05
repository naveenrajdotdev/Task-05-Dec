import java.lang.*;
import java.util.Scanner;
class salarycheck{
	public static void main(String args[])
	{
		Scanner getValue=new Scanner(System.in);
		System.out.println("Enter your salary:");
		int salary=getValue.nextInt();
		if(salary > 50000)
		{
			System.out.println("high salary");
		}
		else
		{
			System.out.println("normal salary");
		}
	}
}