import java.util.*;

public class IntersectionOfArrays {
    public static void main(String[] args) {
        // Input arrays
        int[] arr1 = {1, 2, 3, 4};
        int[] arr2 = {3, 4, 5, 6};

        // Use HashSet to store unique elements of arr1
        Set<Integer> set1 = new HashSet<>();
        for (int num : arr1) {
            set1.add(num);
        }

        // Use another HashSet to store intersection elements
        Set<Integer> intersectionSet = new HashSet<>();
        for (int num : arr2) {
            if (set1.contains(num)) {
                intersectionSet.add(num);
            }
        }

        // Print intersection
        System.out.println("Intersection of two arrays: " + intersectionSet);
    }
}
