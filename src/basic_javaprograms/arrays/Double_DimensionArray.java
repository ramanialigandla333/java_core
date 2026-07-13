package arrays;

public class Double_DimensionArray {
    public static void main(String args[])
    {
        int a[][]={{1,2,3,5},{4,5,6,5},{7,8,9,5}};

        System.out.println("Given array is:");

        for(int i=0;i<3;i++)
        {
            for(int j=0;j<4;j++)
            {
                System.out.print(a[i][j]+"  ");
            }
            System.out.println();
        }
    }
}
