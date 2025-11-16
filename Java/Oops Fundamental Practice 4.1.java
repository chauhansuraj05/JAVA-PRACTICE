class DemoClass {

    // Static Initialization Blocks (SIB)
    static {
        System.out.println("Static Block 1 executed");
    }
    static {
        System.out.println("Static Block 2 executed");
    }

    // Instance Initialization Block (IIB)
    {
        System.out.println("Instance Block executed");
    }

    // Constructor
    DemoClass() {
        System.out.println("Constructor executed");
    }

    // Non-static method
    void displayMessage() {
        System.out.println("This is a non-static method.");
    }

    // Static methods
    static void staticMethodOne() {
        System.out.println("Static Method One called");
    }

    static void staticMethodTwo() {
        System.out.println("Static Method Two called");
    }

    // Main Method
    public static void main(String[] args) {
        // Call static methods directly
        staticMethodOne();
        staticMethodTwo();

        // Create object (executes SIB → IIB → Constructor)
        DemoClass obj = new DemoClass();

        // Call non-static method
        obj.displayMessage();
    }
}
