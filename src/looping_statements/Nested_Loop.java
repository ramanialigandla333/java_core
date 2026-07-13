package looping_statements;

public class Nested_Loop {
    public static void main(String args[])
    {
        //printing a matrix with row and column size=5
        for(int i=5;i>=1;i--)
        {
            for(int j=5;j>=1;j--)
            {
                System.out.print( j+" ");
            }
            System.out.println();
        }

        // a matrix in right-angled triangle
        for(int i=1;i<=5;i++)
        {
            for(int j=1;j<=i;j++)
            {
                System.out.print( j+" ");
            }
            System.out.println();
        }

        //printing the table from 2 to 10
        for(int i=2;i<=10;i++)
        {
            for(int j=1; j<=10; j++)
            {
                System.out.println(i+" * "+j+ " = " +(j*i)+"     ");
            }
            System.out.println();
        }
    }
}
