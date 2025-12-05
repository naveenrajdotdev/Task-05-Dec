import java.lang.*;
import java.util.Scanner;
class attendancewarning{
	public static void main(String args[])
	{
		Scanner getValue=new Scanner(System.in);
		System.out.println("Enter your attendence:");
		int attendence=getValue.nextInt();
		if(attendence < 75)
		{
			System.out.println("Warning");
		}
		else
		{
			System.out.println("Allowed");
		}
	}
}