public class Main {
    static void printEven(int n) {
        if (n <= 20) {
            System.out.println(n);
            printEven(n + 2); 
        }
    }

    public static void main(String[] args) {
        printEven(2); 
    }
}
