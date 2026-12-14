import java.util.*;
public class Lawn_mower
{
    public static void main(String args[])
    {
        Scanner in = new Scanner(System.in);
        int tc=in.nextInt();
        while(tc-->0)
        {
            int n=in.nextInt();
            int w=in.nextInt();
            int a=n/w;
            System.out.println(((w-1)*a) + n%w);
        }
    }
}