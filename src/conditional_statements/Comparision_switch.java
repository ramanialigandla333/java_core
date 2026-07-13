package conditional_statements;
import java.util.Scanner;

public class Comparision_switch {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the first number");
		int num1=sc.nextInt();
		System.out.println("Enter the second number:");
		int num2= sc.nextInt();
		
		System.out.println("Calculator");
		System.out.println("1. Addition");
		System.out.println("2. Subtraction");
		System.out.println("3. Multiplication");
		System.out.println("4. Division");
		
		System.out.println("Enter your choice (1-4):");
		int choice=sc.nextInt();
		
		switch(choice)
		{
		case 1:
		{
			int sum=num1+num2;
			System.out.println("Addition:"+sum);
			break;
		}
	
		
		case 2:
		{
		    int sub=num1-num2;
		System.out.println("Subtraction:"+sub);
		break;
		}
		case 3:
		{
			int multiply=num1*num2;
			System.out.println("multiplication:"+multiply);
			break;
		}
		case 4:
		{
			if(num2!=0)
			{
				int div=num1/num2;
				System.out.println("Division:"+div);
				break;
			}
			else
			{
				System.out.println("Error:Dividion by 0 is not possible");
			}
		}
		}
}
}
