package day2;

public class Employee1 extends Person {
          public int empid;
          public String dept;
	public Employee1(String name, int age,int empid,String dept){
		super(name, age);
		this.empid=empid;
		this.dept=dept;
		// TODO Auto-generated constructor stub
	}
	  void display() {
	        System.out.println("Name: " + name);
	        System.out.println("Age: " + age);
	        System.out.println("Employee ID: " + empid);
	        System.out.println("Department: " + dept);
		
	}

        public static void main(String[] args) {
        	Employee1 e=new Employee1("Anu",19,101,"IT");
        	e.display();
	}
}	// TODO Auto-generated method stub

	


