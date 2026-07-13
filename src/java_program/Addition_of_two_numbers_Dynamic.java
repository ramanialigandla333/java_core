package java_program;
import java.util.Scanner;

public class Addition_of_two_numbers_Dynamic {

	public static void main(String[] args) 
	{
		Scanner scan = new Scanner(System.in);
		System.out.print("Enter First float Value:");
		float num1=scan.nextFloat();
		System.out.print("Enter Second float Value:");
		float num2=scan.nextFloat();
		float sum=num1+num2;
		System.out.println("Addition:"+sum);
	}

}
