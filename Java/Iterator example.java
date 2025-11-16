import java.util.*;

public class Main {
    public static void main(String[] args) {
        
        
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(18);
        numbers.add(13);
        numbers.add(16);
        numbers.add(19);
        numbers.add(21);
        numbers.add(22);
        
      
        ArrayList<Integer> even = new ArrayList<>();
        ArrayList<Integer> odd = new ArrayList<>();
        
       
        for (int n : numbers) {
            if (n % 2 == 0) {
                even.add(n);
            } else {
                odd.add(n);
            }
        }
        
      
        System.out.println("All Numbers: " + numbers);
        System.out.println("Even Numbers: " + even);
        System.out.println("Odd Numbers: " + odd);
    }
}
