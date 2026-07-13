package methods;

public class Calculator
{
   public void Addition()
   {
       int a=10,b=20;
       int sum=a+b;
       System.out.println("Addition is:"+sum);
   }
    public void Subtraction()
    {
        int a=10,b=20;
        int sub=a-b;
        System.out.println("Subtraction is:"+sub);
    }
    public static void  Multiplication()
    {
        int a=10,b=20;
        int multiply=a*b;
        System.out.println("Multiplication is:"+multiply);
    }
   public static void main(String args[])
   {
       //Method calling through object
       Calculator cal=new Calculator();
       cal.Addition();
       cal.Subtraction();
      Calculator.Multiplication();//calling through class name
   }
}
