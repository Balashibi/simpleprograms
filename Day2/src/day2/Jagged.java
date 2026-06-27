package day2;
import java.util.*;
public class Jagged {

	public static void main(String[] args) {
		// TODO Auto-generated method stud
		int[][]  emp=new int[3][];
		emp[0]=new int[] {101,102,103,104,105};
		emp[1]=new int[] {201,202,203};
		emp[2]=new int[] {301,302,303,304};
		int count=emp[0].length+emp[1].length+emp[2].length;
		System.out.println("Department 1: "+emp[0].length);
		System.out.println("Department 2: "+emp[1].length);
		System.out.println("Department 3: "+emp[2].length);
		System.out.println("Total employees: "+count);
      
	}

}
