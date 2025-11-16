class OverloadingExample {

    
    static void display(int x) {
        System.out.println("Static method: int = " + x);
    }

    static void display(String msg) {
        System.out.println("Static method: String = " + msg);
    }

    
    void display(int a, double b) {
        System.out.println("Non-static method: int = " + a + ", double = " + b);
    }

    void display() {
        System.out.println("Non-static method: Default message");
    }

    public static void main(String[] args) {
        // Call static methods
        display(10);
        display("Hello Java");

        // Create object for non-static methods
        OverloadingExample obj = new OverloadingExample();
        obj.display(5, 3.5);
        obj.display();
    }
}
