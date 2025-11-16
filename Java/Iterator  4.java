import java.util.*;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();

        names.add("Suraj");
        names.add("Aman");
        names.add("Ravi");
        names.add("Neha");

        // Using forEachRemaining method
        Iterator<String> it = names.iterator();
        it.forEachRemaining(name -> System.out.println(name));
    }
}
