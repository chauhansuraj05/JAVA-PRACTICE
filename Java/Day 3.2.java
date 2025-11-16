class Calculator {

    public static int subtract(int a, int b, int c) {
        return a - b - c;
    }
    public static int subtract(int a, int b, int c, int d) {
        return a - b - c - d;
    }
    public static int subtract(int a, int b, int c, int d, int e) {
        return a - b - c - d - e;
    }
     public static int subtract(int a, int b) {
        return a - b ;
    }

    public static int multiply(int a, int b) {
        return a * b;
    }
    public static int multiply(int a, int b, int c) {
        return a * b * c;
    }
    public static int multiply(int a, int b, int c, int d) {
        return a * b * c * d;
    }
    public static int multiply(int a, int b, int c, int d, int e) {
        return a * b * c * d * e;
    }

    public static int divide(int a, int b) {
        return a / b;
    }

    public static void main(String[] args) {

        System.out.println(subtract(10, 3, 2));
        System.out.println(subtract(20, 5, 3, 2));
        System.out.println(subtract(50, 10, 5, 3, 2));
        System.out.println(subtract(50, 2));

        System.out.println(multiply(2, 3));
        System.out.println(multiply(2, 3, 4));
        System.out.println(multiply(2, 3, 4, 5));
        System.out.println(multiply(2, 3, 4, 5, 6));

        System.out.println(divide(20, 4));
    }
}
