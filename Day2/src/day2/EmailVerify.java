package day2;
import java.util.*;
public class EmailVerify {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc=new Scanner(System.in);
		 String e=sc.nextLine();
		 if(e.contains("@company.com")) {
			 System.out.println("Valid email");
		 }
		 else {
			 System.out.println("Invalid Email");
		 }
	}

}
