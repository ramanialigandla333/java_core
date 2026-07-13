package methods;

public class UserDefinedMethods {
    public void Addition()
    {
        int a=20,b=20;
        int c=a+b;
        System.out.println("Addition:"+c);
    }

    public static void Subtraction(int a,int b)
    {
        int sub=a-b;
        System.out.println("Subtraction:"+sub);
    }
    public int Multiplication()
    {
        int a=10,b=5;
        int mul=a*b;
        return mul;

    }
    public double div(double a,double b)
    {
        double div=a/b;
        return div;
    }
public static void main(String args[]) {
    System.out.println("Without ReturnType and Without parameters");
    WOR_WOP worwop = new WOR_WOP();
    worwop.Addition();
    System.out.println("Without ReturnType and With parameters");
    WOR_WP.Subtraction(20,10);
    System.out.println("With ReturnType and Without Parameters");
    WR_WOP wop=new WR_WOP();
    int muloutput=wop.Multiplication();
    System.out.println("Multification:"+muloutput);
    System.out.println("With ReturnType and With parameters");
    WR_WP wrwp=new WR_WP();
    System.out.println("Division:" +wrwp.div(20,10));
}
}
