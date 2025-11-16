class Mogembo {
    static int a;
    static String s;

    static {
        System.out.println(s);
        s = "QSP";
        test(a + 5);
        System.out.println(a);
    }

    public static void test(int a) {
        System.out.println(Mogembo.a);
        a = Mogembo.a + 10;
        System.out.println(Mogembo.a);
        Mogembo.a = 25 - a;
    }

    public static void test(String s) {
        System.out.println(s);
        s = "Hello";
        System.out.println(s);
        System.out.println(Mogembo.a);
    }

    public static void main(String[] args) {
        System.out.println("main start");
        System.out.println(a);
        a = 4;
        Mogembo.s = "Bye";
        test(s);
        System.out.println(a);
        test(a);
        System.out.println("main end");
    }
}
