package operators;

import java.util.Scanner; 
public class Arthematic_Operator {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter any two numbers:");
		int a= sc.nextInt();
		 int b= sc.nextInt();
		 
		 
		 System.out.println("Addition:"+(a+b));
		 System.out.println("Subtraction:"+(a-b));
		 System.out.println("multiplication:"+(a*b));
		 System.out.println("Division:"+(a/b));
		 System.out.println("Modulus:"+(a%b));

	}

}
