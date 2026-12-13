import java.util.*;
public class ashmal
{
    public static void main(String args[])
    {
        Scanner in = new Scanner(System.in);
        int tc=in.nextInt();
        while(tc-->0)
        {
            int n=in.nextInt();
            String arr[]= new String[n];
            for(int i=0;i<n;i++) arr[i]=in.next();
            if(n==1)
            {
                System.out.println(arr[0]);
            }
            else
            {
                String s=arr[0];
                String a1;
                String a2;
                for(int i=1;i<n;i++)
                {
                    a1=s+arr[i];
                    a2=arr[i]+s;
                    if(a1.compareTo(a2)<0) s=a1;
                    else s=a2;
                }
                System.out.println(s);
            }
        }
    }
}