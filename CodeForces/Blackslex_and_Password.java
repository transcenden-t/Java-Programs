import java.util.*;
public class Blackslex_and_Password
{
    public static void main(String args[])
    {
        Scanner in = new Scanner(System.in);
        int tc=in.nextInt();
        while(tc-->0)
        {
            int k=in.nextInt();
            int x = in.nextInt();
            System.out.println((k*x)+1);
        }
    }
}