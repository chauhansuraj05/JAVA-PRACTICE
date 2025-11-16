public class Laptop {
	
	String brand;
	int ramSize;
	double price ;
	
	public Laptop (){
	    this.brand = "Unknown";
	    this.ramSize = 8;
	    this.price = 50000.0;
	}
	
	public Laptop (String brand){
	    this();
	    this.brand = brand ;
	}
	
	public Laptop (String brand, int ramSize ){
	    this(brand);
	    this.ramSize = ramSize;
	}
	
 	public Laptop (String brand, int ramSize , double price){
	    this(brand, ramSize);
	    this.price = price;
	}
	
	public void display (){
	    System.out.println("______________");
	    System.out.println("Brand: " + this.brand);
	    System.out.println("ramSize: " + this.ramSize);
	    System.out.println("Price: "+ this.price);
	}
	public static void main(String[] args) {
		Laptop l1= new Laptop ( "Lenovo " , 8 ,50000);
		l1.display();
	}
}