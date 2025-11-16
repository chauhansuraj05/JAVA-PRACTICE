import java.util.*;

public class UnionOfArrays {
    public static void main(String[] args) {
        // Input arrays
        int[] arr1 = {1, 2, 3, 4};
        int[] arr2 = {3, 4, 5, 6};

        // Use HashSet to store unique elements (no duplicates)
        Set<Integer> unionSet = new HashSet<>();

        // Add elements of first array
        for (int num : arr1) {
            unionSet.add(num);
        }

        // Add elements of second array
        for (int num : arr2) {
            unionSet.add(num);
        }

        // Convert set to list for printing in array-like format
        System.out.println("Union of two arrays (no duplicates): " + unionSet);
    }
}
