package arrays;
import java.util.Scanner;

public class Single_Dimension_Dynamic {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int htno[]=new int[5];
        System.out.println("Enter the array Values");

        for(int i=0;i<5;i++)
        {
            htno[i]=sc.nextInt();
        }
        System.out.println("The Array Values are:");

        for(int i=0;i<5;i++)
        {
            System.out.println(htno[i]);
        }


    }
}
