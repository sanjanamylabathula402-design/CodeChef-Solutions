import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int k=sc.nextInt();
        int[] a=new int[n];
        for(int i=0;i<n;i++)
        {
            a[i]=sc.nextInt();
        }
        int ans=Integer.MIN_VALUE;
        int s=0;
        for(int i=0;i<k;i++)
        {
            s=s+a[i];
        }
        ans=s;
        for(int i=1;i<n-k;i++)
        {
            s=s-a[i-1];
            s=s+a[i+k-1];
            if(s>ans)
            {
                ans=s;
            }
        }
        System.out.println(ans);
	}
}