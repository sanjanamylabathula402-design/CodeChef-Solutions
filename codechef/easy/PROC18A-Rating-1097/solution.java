import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner s=new Scanner(System.in);
		int t=s.nextInt();
		while(t-->0)
		{
		    int n=s.nextInt();
		    int k=s.nextInt();
		    int a[]=new int[n];
		    for(int i=0;i<n;i++)
		    {
		        a[i]=s.nextInt();
		    }
		    int sum=0;
		    for(int i=0;i<k;i++)
		    {
		        sum+=a[i];
		    }
		    int max=sum;
		    for(int i=k;i<n;i++)
		    {
		        sum=sum-a[i-k]+a[i];
		        max=Math.max(max,sum);
		    }
		    System.out.println(max);
		}
	}
}