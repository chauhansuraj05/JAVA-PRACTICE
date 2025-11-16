public class Main {
    public static void printEven(int n) {
        if (n <= 20) { 
        if(n% 2 == 0){
            System.out.println(n);
        }
            printEven(++n); 
        }
    }

    public static void main(String[] args) {
        printEven(1); 
    }
}
