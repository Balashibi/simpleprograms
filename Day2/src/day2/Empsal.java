package day2;
import java.util.*;
public class Empsal {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int sum=0,count=0;
          int[] sal=new int[n];
          for(int i=0;i<n;i++) {
        	  sal[i]=sc.nextInt();
        	  sum=sum+sal[i];
          }
          int avg=sum/n;
          int min=sal[0],max=sal[0];
          for(int i=0;i<n;i++) {
        	  if(sal[i]<min) {
        		  min=sal[i];
        	  }
        	  if(sal[i]>max) {
        		  max=sal[i];
        	  }
        	  if(sal[i]>avg) {
        		  count=count+1;
        	  }
          }
          System.out.println(min+" "+ max); 
          System.out.println(avg+" "+count);
	}
}
