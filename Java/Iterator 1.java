//import java.util.*;

//public class Main {
//    public static void main(String[] args) {
//        ArrayList<Integer> numbers = new ArrayList<>();

//        numbers.add(10);
//        numbers.add(20);
//        numbers.add(30);
//        numbers.add(40);

//        
//        for (Iterator<Integer> it = numbers.iterator(); it.hasNext();) {
//            System.out.println(it.next());
//        }
//    }
//}
import java.util.*;  // Import all utility classes

public class Main {
    public static void main(String[] args) {

        // Create ArrayList
        ArrayList<Integer> numbers = new ArrayList<>();

        // Add elements
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);

        // Using for loop with Iterator
        for (Iterator<Integer> it = numbers.iterator(); it.hasNext(); ) {
            int num = it.next();        // Get next element
            System.out.println(num);    // Print the element
            it.remove();                // Remove the element
        }

        // Show that all elements are removed
        System.out.println("After removing: " + numbers);
    }
}
