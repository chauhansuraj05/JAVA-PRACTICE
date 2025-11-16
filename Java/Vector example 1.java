import java.util.*;

public class Main {
    public static void main(String[] args) {
        
        // Create a Vector and add names
        Vector<String> v = new Vector<>();
        v.add("Sohil");
        v.add("Yash");
        v.add("Himanshu");
        v.add("Harsh");
        v.add("Ganesh");
        v.add("Chinmay");

        // Take a name to search
        String searchName = "Himanshu";  // Try also "Suraj"

        // Check if the name is present
        if (v.contains(searchName)) {
            int index = v.indexOf(searchName);
            System.out.println(searchName + " is present at index " + index);
        } else {
            System.out.println(searchName + " is not found in the Vector.");
        }
    }
}
