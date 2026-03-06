import java.util.Scanner;
public class Transpose
{
    public static void main(String[]args)
    {
        Scanner s = new Scanner(System.in);
        System.out.println("eneter the number of rows:");
        int rows=s.nextInt();
        System.out.println("eneter the number of columns:");
        int cols=s.nextInt();
        int[][]matrix=new int[rows][cols];
        System.out.println("eneter elements of matrix:");
        for(int i =0;i<rows;i++)
        {
            for (int j=0;j<cols;j++)
            {
                matrix[i][j]=s.nextInt();

            }
        }
        System.out.println("transpose of a matrix");
        for (int i=0;i<rows;i++)
        {
            for(int j=0;j<cols;j++){
                System.out.println(matrix[i][j]+" ");
            }
            System.out.println();
        }
    }
}