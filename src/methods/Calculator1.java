package methods;

public class Calculator1 {
    public void Modulus()
    {
        int a=20,b=10;
        int mod=a%b;
        System.out.println("Modulus is:"+mod);
    }
    public static void Division()
    {
        int a=10,b=5;
        int div=a/b;
        System.out.println("Division is:"+div);
    }
    public static void main(String args[])
    {
        //Method calling through object
        Calculator cal=new Calculator();
        cal.Addition();
        cal.Subtraction();
        Calculator.Multiplication();//calling through class name
       Calculator1 calc=new Calculator1();
        calc.Modulus();
        Calculator1.Division();
    }
}
