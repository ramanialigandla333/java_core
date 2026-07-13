package java_program;
import java.util.Scanner;

public class Multiplication_of_3numbers_Dynamic {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.print("Enter a value:");
		int a =scan.nextInt();
		System.out.print("Enter b value:");
		int b= scan.nextInt();
		System.out.print("Enter c value:");
		int c= scan.nextInt();
		int d = a*b*c;
		System.out.println("Multiplication of three numbers:"+d);
		
	}

}
