import java.util.*;

public class Main {
    public static void main(String[] args) {
        
        ArrayList<String> cities = new ArrayList<>();

       
        cities.add("Delhi");
        cities.add("Mumbai");
        cities.add("Chennai");
        cities.add("Kolkata");

        
        cities.add(2, "Bangalore");

        
        System.out.println("All cities:");
 for (int i = 0; i < cities.size(); i++) {
    System.out.println(cities.get(i));
}


       
        if (cities.contains("Mumbai")) {
            System.out.println("\nMumbai is present in the list.");
        } else {
            System.out.println("\nMumbai is not present in the list.");
        }

        
        Collections.sort(cities);
        System.out.println("\nSorted cities:");
    for (int i = 0; i < cities.size(); i++) {
    System.out.println(cities.get(i));
}


       
        cities.clear();
        System.out.println("\nAfter clearing, list size = " + cities.size());
    }
}
