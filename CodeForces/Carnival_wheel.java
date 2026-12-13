import java.util.*;
public class Carnival_wheel
{
    public static void main(String args[])
    {
        Scanner in = new Scanner(System.in);
        int tc=in.nextInt();
        while(tc-->0)
        {
            int l=in.nextInt();
            int a=in.nextInt();
            int b=in.nextInt();
            int max=a,sta=a,cur=(a+b)%l;
            while(cur!=sta)
            {
                max=Math.max(max,cur);
                cur=(cur+b)%l;
            }
            System.out.println(max);
        }
    }
}