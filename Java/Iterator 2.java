import java.util.*;  // Import all utility classes

public class Main {
    public static void main(String[] args) {
        // Create an ArrayList
        ArrayList<String> list = new ArrayList<>();

        // Add elements to ArrayList
        list.add("Apple");
        list.add("Banana");
        list.add("Mango");
        list.add("Orange");

        // Create an iterator for the ArrayList
        Iterator<String> it = list.iterator();

        // Print elements one by one using iterator
        while(it.hasNext()) {
            System.out.println(it.next());
        }
    }
}
