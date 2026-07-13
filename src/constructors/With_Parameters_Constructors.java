package constructors;

public class With_Parameters_Constructors
{
    private With_Parameters_Constructors(int htno,String name,double percentage)
    {
        System.out.println("HTNO:"+htno);
        System.out.println("Name:"+name);
        System.out.println("Percentage:"+percentage);
    }

    public static void main(String[] args)
    {
        With_Parameters_Constructors wpc=new With_Parameters_Constructors(121,"ramani",90.5);
    }
}
