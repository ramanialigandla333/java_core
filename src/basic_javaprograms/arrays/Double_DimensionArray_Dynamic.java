package arrays;
import java.util.Scanner;

public class Double_DimensionArray_Dynamic {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter row size:");
        int row=sc.nextInt();

        System.out.println("Enter column size:");
        int col=sc.nextInt();

        int a[][]=new int[row][col];
        System.out.println("Enter Array Elements:");

        for(int i=0;i<row;i++)
        {
            for(int j=0;j<col;j++)
            {
                a[i][j]=sc.nextInt();
            }
        }
        System.out.println("Given Array is");
        for(int i=0;i<row;i++) {
            for (int j = 0; j < col; j++) {
                System.out.print(a[i][j] + "  ");
            }
            System.out.println();
        }

    }
}
