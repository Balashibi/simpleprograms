package day2;
import java.util.*;
public class Student {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      Scanner sc=new Scanner(System.in);
      int[][] mark=new int[3][4];
      int s=0;
      double a=0;
      int[] sum=new int[3];
      double[] avg=new double[3];
      for(int i=0;i<mark.length;i++) {
    	  for(int j=0;j<mark[0].length;j++) {
    		  mark[i][j]=sc.nextInt();
                s=s+mark[i][j];  
    	  }
    	  a=s/4;
    	  avg[i]=a;
    	  a=0;
    	  sum[i]=s;
    	  s=0;
      }
      System.out.println(Arrays.toString(sum));
      System.out.println(Arrays.toString(avg));
      int m=sum[0];
     for(int i=0;i<3;i++) {
    	 if(sum[i]>m) {
    		 m=sum[i];
    	 }
     }
     for(int i=0;i<3;i++) {
    	 if(sum[i]==m) {
    		System.out.println(i);
    	 }
     }
    
	}

}
