import java.util.*;

public class HashSetExample {
    public static void main(String[] args) {
        
        // Create a HashSet
        HashSet<Integer> set = new HashSet<>();
        
        // Add elements
        set.add(25);
        set.add(10);
        set.add(5);
        set.add(30);
        set.add(15);
        
        // Display HashSet (unordered)
        System.out.println("Original HashSet: " + set);
        
        // -------------------------------
        // Forward direction
        // -------------------------------
        System.out.println("\nElements in forward direction:");
        for (int num : set) {
            System.out.println(num);
        }

        // -------------------------------
        // Backward direction
        // -------------------------------
        // Convert HashSet to List for reverse traversal
        List<Integer> list = new ArrayList<>(set);
        Collections.reverse(list);
        
        System.out.println("\nElements in backward direction:");
        for (int num : list) {
            System.out.println(num);
        }

        // -------------------------------
        // Sorting in ascending order
        // -------------------------------
        List<Integer> ascendingList = new ArrayList<>(set);
        Collections.sort(ascendingList);
        
        System.out.println("\nSorted in Ascending Order:");
        for (int num : ascendingList) {
            System.out.println(num);
        }

        // -------------------------------
        // Sorting in descending order
        // -------------------------------
        List<Integer> descendingList = new ArrayList<>(set);
        Collections.sort(descendingList, Collections.reverseOrder());
        
        System.out.println("\nSorted in Descending Order:");
        for (int num : descendingList) {
            System.out.println(num);
        }
    }
}
    