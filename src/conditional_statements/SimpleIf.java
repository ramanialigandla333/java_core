package conditional_statements;
import java.util.Scanner;

public class SimpleIf {

	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		
		System.out.println("Enter the Obtained_marks:");
		int Obtained_marks=scan.nextInt();
		
		if(Obtained_marks>=35)
		{
			System.out.println("Congulations! You are Passed");
		}
		else
		{
			System.out.println("Sorry! you are failed");
		}
		
	}

}
