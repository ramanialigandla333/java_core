package conditional_statements;
import java.util.Scanner;

public class Biggest_3numbers {
	public static void main(String args[]) {
		
		Scanner sc=new Scanner(System.in);
		System.out .println("Enter 3 Numbers:");
		
		int a=sc.nextInt();
		int b=sc.nextInt();
		int c=sc.nextInt();
		
		if(a>b)
		{
			if(a>c)
			{
				System.out.println(a+ "a is biggest number");
			}
			else 
			{
				System.out.println(c+ "c is biggest number");
				}
		}
		else if(b>c)
		{
			System.out.println(b+"b is  biggest number");
		}
		else
		{
			System.out.println(c+"c is  biggest number");
		}
	}

}
