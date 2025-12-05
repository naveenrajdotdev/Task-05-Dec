import java.lang.*;
import java.util.Scanner;
class balancecheck{
	public static void main(String args[])
	{
		Scanner getValue=new Scanner(System.in);
		System.out.println("Enter your balance:");
		int balance=getValue.nextInt();
		if(balance < 1000)
		{
			System.out.println("low balance");
		}
		else
		{
			System.out.println("balance ok!!!");
		}
	}
}