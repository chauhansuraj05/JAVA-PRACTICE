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

        System.out.println("Before Removing Odd Numbers: " + numbers);

       
        Iterator<Integer> it = numbers.iterator();
        while (it.hasNext()) {
            int n = it.next();
            if (n % 2 != 0) { 
                it.remove();  
            }
        }

        System.out.println("After Removing Odd Numbers : " + numbers);
    }
}
