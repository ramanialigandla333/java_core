package constructors;

public class Sample_Constructor {

    //Constructor Method
    public Sample_Constructor()
    {
        System.out.println("This is a Sample Constructor");
    }
    public void Sample() {
        System.out.println("This is a Sample Method");
    }

    static void main(String[] args)
    {
        Sample_Constructor con=new Sample_Constructor();
        con.Sample();
    }
}
