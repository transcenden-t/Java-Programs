import java.util.Scanner;
public class Blackslex_and_Showering 
{
    public static void main(String args[])
    {
        Scanner in = new Scanner(System.in);
        int tc=in.nextInt();
        while(tc-->0)
        {
            int n=in.nextInt();
            int arr[]=new int[n];
            int maxs=0,s=0,tot=0;
            for(int i=0;i<n;i++) arr[i]=in.nextInt();
            for(int i=0;i<n-1;i++) tot=tot + Math.abs(arr[i]-arr[i+1]); //total time taken
            //checking the time saved if either end floor gets skipped 
            maxs = Math.max(Math.abs(arr[1] - arr[0]),Math.abs(arr[n - 1] - arr[n - 2]));
            for(int i=1;i<n-1;i++) //checking if any floor in the middle gets skipped
            {
                int r=Math.abs(arr[i]-arr[i-1])+Math.abs(arr[i]-arr[i+1]); //time removed after deleting ith floor
                int a=Math.abs(arr[i-1]-arr[i+1]); //time addded after deleting ith floor
                s=r-a; //total time saved
                if(maxs<s) maxs=s;
            }
            System.out.println(tot-maxs);
        }
    }
}
