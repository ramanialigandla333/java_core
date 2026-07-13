package methods;

public class WR_WP
{
    public double div(double a,double b)
    {
        double div=a/b;
        return div;
    }
    public static void main (String args[])
    {
        WR_WP wrwp=new WR_WP();
        System.out.println("Division:" +wrwp.div(20,10));
    }
}
