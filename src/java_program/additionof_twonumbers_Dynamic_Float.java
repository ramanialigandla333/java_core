package java_program;

import java.util.Scanner;

public class additionof_twonumbers_Dynamic_Float {

public static void main(String[] args) 
{
	Scanner scan = new Scanner(System.in);
	System.out.print("Enter First float Value:");
	float num1=scan.nextFloat();
	System.out.print("Enter Second float Value:");
	float num2=scan.nextFloat();
	float sum=num1+num2;
	System.out.println("Addition:"+sum);
	scan.close();
}}