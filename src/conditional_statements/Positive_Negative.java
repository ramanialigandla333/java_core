package conditional_statements;
import java.util.Scanner;

public class Positive_Negative {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter any Number:");
		int num=sc.nextInt();
		
		if(num>0)
		{
			System.out.println(+num+"is a positive number");
		}
		else if(num<0)
		{
			System.out.println(num+"is a negative number");
		}
		else
		{
			System.out.println(num+"is Zero");
		}

	}

}
