package conditional_statements;
import java.util.Scanner;

public class Nested_Ifelse {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter your age:");
		int age=sc.nextInt();
		
		System.out.println("Enter your weight:");
		int weight=sc.nextInt();
		
		/*if(age>=18)
		{
			if(weight>=40)
			{
				System.out.println("You are eligible for blood donation:");
			}
			else 
			{
				System.out.println("You are not eligibile for blood donation:");
			}
			
		}
		else
		{
			System.out.println("Your age" +age+" is not eligible for blood nonation");
		
		}*/
		
		if (age>=18 && weight>=40)
		{
			System.out.println("You are eligible for blood donation:");
		}
		else
		{
			System.out.println("You are not eligibile for blood donation:");
		}
	}

}
