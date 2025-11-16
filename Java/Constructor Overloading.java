public class Emp{
	int id;
	String name;
	double sal;
	
	public Emp(){ 
	this.id = 0;
	this.name = "Unknown";
	this.sal = 0;
	}
	
	public Emp(int id){
	    this.id = id;
	}
	public Emp(String name){
	    this.name = name;
	}
	
	public Emp(double sal){
	    this.sal = sal;
	}
	
	public Emp (int id , String name){ 
	 this.id = id;
	 this.name = name;
	}
	
	public Emp (int id , double sal){ 
	 this.id = id;
	 this.sal = sal;
	}
	
	public Emp (String name , double sal){ 
	 this.name = name;
	 this.sal = sal;
	}
		
	public Emp (int id ,String name , double sal){ 
	this.id = id;
	 this.name = name;
	 this.sal = sal;
	}
	

	 public void updateEmp(int id, String name, double sal) {
        this.id = id;
        this.name = name;
        this.sal = sal;
        System.out.println("Updated ID: " + id + ", Name: " + name + ", Salary: " + sal);
	 }
	 
     public static void printEmp(Emp e) {
        System.out.println("Emp ID: " + e.id + ", Name: " + e.name + ", Salary: " + e.sal);
    }
    
     public static void main(String[] args) {
        
        Emp e1 = new Emp(101, "Suraj", 50000);
        Emp e2 = new Emp(102, "Amit");
        Emp e3 = new Emp("Ravi", 25000);

        
        Emp.printEmp(e1);
        Emp.printEmp(e2);
        Emp.printEmp(e3);

        e2.updateEmp(102, "Amit Kumar", 30000);
        Emp.printEmp(e2);
    }
}