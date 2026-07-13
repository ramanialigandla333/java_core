package basic_javaprograms;

import java.util.Scanner;
import methods.*;

public class Calculator2
{
    public static void main(String args[])
    {
        Calculator cal3=new Calculator();
        cal3.Addition();
        cal3.Subtraction();
        Calculator.Multiplication();
        Calculator1.Division();
        Calculator1 cal4=new Calculator1();
        cal4.Modulus();
    }
}
