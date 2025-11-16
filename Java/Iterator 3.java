import java.util.*;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> fruits = new ArrayList<>();

        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Mango");
        fruits.add("Orange");

        // Using ListIterator to print all elements
        ListIterator<String> itr = fruits.listIterator();

        while (itr.hasNext()) {
            System.out.println(itr.next());
        }
    }
}
