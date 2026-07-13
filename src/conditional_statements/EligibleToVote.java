package conditional_statements;
import java.util.Scanner;

public class EligibleToVote {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter your age:");
		int age=sc.nextInt();
		if (age>=18)
		{
		System.out.println("You are eligibile for vote:");
		System.out.println("Please complete next steps:");
		
		}
		else
		{
			System.out.println(" Sorry your age is "+age+", so Not eligibile for vote:");
			System.out.println("Please wait for 18 years :");
			
	
		}
		
	}

}
