package constructors;

public class WithoutParameters_Constructors
{
    public WithoutParameters_Constructors()
    {
        int htno=123;
        String name="krishna";
        double percentage=99.99;
        boolean result=true;

        System.out.println("HTNO:"+htno);
        System.out.println("Name:"+name);
        System.out.println("Percentage:"+percentage);
        System.out.println("Result"+result);
    }
    public static void main(String args[]) {
        WithoutParameters_Constructors wpc=new  WithoutParameters_Constructors();
    }
}
