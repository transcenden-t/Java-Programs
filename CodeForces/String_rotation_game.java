import java.util.*;
public class String_rotation_game
{
    public static void main(String args[])
    {
        Scanner in = new Scanner(System.in);
        int tc=in.nextInt();
        while(tc-->0)
        {
            int n=in.nextInt();
            String str = in.next();
            int s,max=0;
            String t;
            for(int i=0;i<n;i++)
            {
                s=1;
                t=str.substring(i)+str.substring(0,i);
                for(int j=1;j<n;j++)
                {
                    if(t.charAt(j)!=t.charAt(j-1)) s=s+1;
                }
                max=Math.max(max,s);
            }
            System.out.println(max);
        }
    }
}