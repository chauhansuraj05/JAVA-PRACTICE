public class Main {
    static void print(char chr) {
        if (chr >= 'A') {             
            System.out.println(chr);
            print(--chr);   
        }
    }

    public static void main(String[] args) {
        print('Z');  
    }
}
