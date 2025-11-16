class MathOperations {
    
    static double power(int a, int b) {
        double result = 1;
        for (int i = 1; i <= b; i++) {
            result *= a;
        }
        return result;
    }

    static long factorial(int n) {
        long fact = 1;
        for (int i = 1; i <= n; i++) {
            fact = fact * i;
        }
        return fact;
    }

    
    static String checkEvenOdd(int n) {
        if (n % 2 == 0)
            return "Even";
        else
            return "Odd";
    }

    
    static int findMax(int a, int b, int c) {
        int max = a;
        if (b > max) max = b;
        if (c > max) max = c;
        return max;
    }

    
    static int findMin(int a, int b, int c) {
        int min = a;
        if (b < min) min = b;
        if (c < min) min = c;
        return min;
    }

    public static void main(String[] args) {
        System.out.println("Power(2, 3): " + power(2, 3));
        System.out.println("Factorial(5): " + factorial(5));
        System.out.println("Check 7: " + checkEvenOdd(7));
        System.out.println("Max(3, 8, 5): " + findMax(3, 8, 5));
        System.out.println("Min(3, 8, 5): " + findMin(3, 8, 5));
    }
}
