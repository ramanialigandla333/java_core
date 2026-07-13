package java_tokens;

public class Java_datatype {
	
	//global variables
	
	int num2=20; //instance variable
	int num3=30; //instance variable or non-static variable
	static int num4=40; //static variable or class variable
	public static void main(String args[]) {
		
		Java_datatype vb=new Java_datatype();
		
		//local variables
		int num1=10;
		System.out.println("Local variable: "+num1);
		
		//static variable call  through class name
		System.out.println("Static variable: "+Java_datatype.num4);
		//instance variable call through object reference variable
		System.out.println("Instance variable: "+vb.num2);
	//final variable
		final int num5=50;
		System.out.println("Final variable: "+num5);
		
	}

}
