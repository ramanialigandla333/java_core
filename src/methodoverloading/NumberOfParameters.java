package methodoverloading;

public class NumberOfParameters
{
    public void Parameter()//zero parameters
    {
        System.out.println("No Parmeters");
    }
    public void Parameters(String name) //one parameter
    {
        System.out.println("One Paarmeters");
        System.out.println("Name:"+name);
    }
    public void Parameters(int htno,int marks) //two parameter
    {
        System.out.println("Two Paarmeters");
        System.out.println("htno:"+htno);
        System.out.println("marks"+marks);
    }
    public void Parameters(int a,int b,int c) //three parameters
    {
        System.out.println("Three Paarmeters");
        int sum=a+b+c;
        System.out.println("Addition:"+sum);
    }

    static void main(String[] args) {
        NumberOfParameters np=new NumberOfParameters();
        np.Parameter();
        np.Parameters("ramani");
        np.Parameters(502,80);
        np.Parameters(2,3,5);

    }
}
