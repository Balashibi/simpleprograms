package day2;

public class Employee {
	public int eId;
     public String eName;
	public String dept;
	public double salary;
	public Employee(int eId,String eName,String dept,double salary) {
		this.eId=eId;
		this.eName=eName;
		this.dept=dept;
		this.salary=salary;
	}
	void displayEmployee() {
		System.out.println("Employee ID: "+eId);
		System.out.println("Employee Name: "+eName);
		System.out.println("Employee Department: "+dept);
		System.out.println("Employee Salary: "+salary);
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
      Employee e=new Employee(101,"Anu","IT",12000.00);
      e.displayEmployee();
      
	}

}
