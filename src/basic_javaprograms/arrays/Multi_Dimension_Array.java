package arrays;
import java.util.Scanner;

public class Multi_Dimension_Array {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        //First Array (a)
        System.out.println("First Array row size:");
        int frow = sc.nextInt();

        System.out.println("First Array Column Size");
        int fcol = sc.nextInt();

        int a[][] = new int[frow][fcol];
        System.out.println("Enter First Array Elements:");

        for (int i = 0; i <a.length; i++) {
            for (int j = 0; j <a[0].length; j++) {
                a[i][j] = sc.nextInt();
            }
        }
        //Second Array (b)
        System.out.println("Second Array row size:");
        int srow = sc.nextInt();

        System.out.println("Second Array Column Size");
        int scol = sc.nextInt();

        int b[][] = new int[srow][scol];
        System.out.println("Enter Second Array Elements:");

        for (int i = 0; i <b.length; i++)
        {
            for (int j = 0; j <b[0].length; j++)
            {
                b[i][j] = sc.nextInt();
            }
        }

        int sum[][] = new int[frow][fcol];

        if (frow == srow && fcol == scol)
        {
            System.out.println("Addition of given Two arrays:");
            for (int i = 0; i < frow; i++)
            {
                for (int j = 0; j < fcol; j++)
                {
                    sum[i][j] = a[i][j] + b[i][j];
                    System.out.print(sum[i][j]+" ");
                }
                System.out.println();
            }
        }
        else
        {
            System.out.println("addition is not possible");
        }
    }
}
