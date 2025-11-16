class OverloadingExample {

    
    public static void display(int x) {
        System.out.println("int = " + x);
    }

    public static void display(String msg) {
        System.out.println("String = " + msg);
    }
    
    
    public void display(int a, double b) {
        System.out.println("int = " + a + ", double = " + b);
    }

    public void display() {
        System.out.println("Default message");
    }
    
        public static void main(String[] args) {
       
        display(10);
        display("Hello  Suraj ");

        
        OverloadingExample obj = new OverloadingExample();
        obj.display(5, 3.5);
        obj.display();
    }
    
}