import java.util.*;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>(Arrays.asList("Sahil", "Yash", "Harshal", "Sanket", "Suraj"));
        int i = 0;

        while (i < names.size()) {
            if (names.get(i).startsWith("S")) {
                names.remove(i);
            } else {
                i++;
            }
        }

        System.out.println("After Removing Names Starting with S: " + names);
    }
}
