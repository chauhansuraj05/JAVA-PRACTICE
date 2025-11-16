class Mogambo {
    public static void main(String[] args) {
        System.out.println("Main start");
        test(1);
        System.out.println("Main end");
    }

    public static void test(int n) {
        if (n <= 4) {
            System.out.println("Hello");
            test(++n);
        }
        System.out.println("Bye");
    }
}
