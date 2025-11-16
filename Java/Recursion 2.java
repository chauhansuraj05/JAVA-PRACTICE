public class Main {
    static void print(char ch) {
        if (ch <= 'A') {
            System.out.println(ch);
            print((--ch)); 
        }
    }

    public static void main(String[] args) {
        print('Z'); 
    }
}
