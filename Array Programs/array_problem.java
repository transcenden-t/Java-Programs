// WAP in java to accept a 4*4 matrix and arrange every row in ascending order and then display the
// new array
import java.util.*;
public class array_problem
{
    public static void main(String args[])
    {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter 16 numbers");
        int arr[][]=new int[4][4];
        for(int i=0;i<=3;i++)
        {
            for(int j=0;j<=3;j++)
            {
                arr[i][j]=in.nextInt();
            }
        }
        int min=0;
        for(int i=0;i<=3;i++)
        {
            for(int j=i;j<=3;j++)
            {
                if(arr[i][j]<min) arr[i][j]=min;
            }
        }
    }
}