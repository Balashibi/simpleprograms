package day2;
import java.util.*;
public class VanishPhoneno {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		 String e=sc.nextLine();
		 StringBuffer sb=new StringBuffer(e);
		 sb.replace(0, 6, "******");
		 System.out.println(sb);
		 
	}

}
