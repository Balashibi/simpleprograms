package day2;
import java.util.*;
public class Secondmax {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int[] arr=new int[n];
		 for(int i=0;i<n;i++) {
       	  arr[i]=sc.nextInt();
         }
		 Arrays.sort(arr);
		 if(arr[n-2]==arr[n-1]) {
		 System.out.print(arr[n-3]);
	}
		 else {
			 System.out.print(arr[n-2]);
		 }
}
}
