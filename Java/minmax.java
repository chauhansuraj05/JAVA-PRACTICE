class MathOperations {


    public static double power(int a, int b) {
        return Math.pow(a, b);
    }

    
    public static long factorial(int n) {
        long fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }

    
    public static String checkEvenOdd(int n) {
        return (n % 2 == 0) ? "Even" : "Odd";
    }

   
    public static int findMax(int a, int b, int c) {
        return Math.max(a, Math.max(b, c));
    }

    
    public static int findMin(int a, int b, int c) {
        return Math.min(a, Math.min(b, c));
    }

    public static void main(String[] args) {
        
        System.out.println("Power(2, 3): " + power(2, 3));
        System.out.println("Factorial(5): " + factorial(5));
        System.out.println("Check 7: " + checkEvenOdd(7));
        System.out.println("Max(3, 8, 5): " + findMax(3, 8, 5));
        System.out.println("Min(3, 8, 5): " + findMin(3, 8, 5));
    }
}
