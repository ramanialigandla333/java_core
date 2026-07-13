package conditional_statements;
import java.util.Scanner;

public class EvenorOdd {

	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		
		System.out.println("Enter any Number");
		int number=scan.nextInt();
		
		if(number%2==0)
		{
			System.out.println("The number "+number+" is even");
		}
		else
		{
			System.out.println("The number "+number+" is odd");
		}
		
		
		

	}

}
