class DemoClass {

   
    static {
        System.out.println("Static Block 1 executed");
    }
    static {
        System.out.println("Static Block 2 executed");
    }
    
       {
        System.out.println("Instance Block executed");
    }
    
    DemoClass() {
        System.out.println("Constructor executed");
    }
    
    