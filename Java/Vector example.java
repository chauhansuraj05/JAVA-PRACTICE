import java.util.*;  // Import all utility classes

public class Main {
    public static void main(String[] args) {

        // Create a vector to store numbers
        Vector<Integer> numbers = new Vector<>();

        // Add some numbers
        numbers.add(30);
        numbers.add(10);
        numbers.add(50);
        numbers.add(40);
        numbers.add(20);

        // ------------------------------
        // 1. Print using get() method
        // ------------------------------
        System.out.println("1️⃣ Using get() method:");
        for (int i = 0; i < numbers.size(); i++) {
            System.out.println(numbers.get(i));
        }

        // ------------------------------
        // 2. Print using for-each loop
        // ------------------------------
        System.out.println("\n2️⃣ Using for-each loop:");
        for (int num : numbers) {
            System.out.println(num);
        }

        // ------------------------------
        // 3. Print using Iterator
        // ------------------------------
        System.out.println("\n3️⃣ Using Iterator:");
        Iterator<Integer> itr = numbers.iterator();
        while (itr.hasNext()) {
            System.out.println(itr.next());
        }

        // ------------------------------
        // 4. Print using ListIterator (forward)
        // ------------------------------
        System.out.println("\n4️⃣ Using ListIterator (forward):");
        ListIterator<Integer> listItr = numbers.listIterator();
        while (listItr.hasNext()) {
            System.out.println(listItr.next());
        }

        // ------------------------------
        // 5. Print using ListIterator (backward)
        // ------------------------------
        System.out.println("\n5️⃣ Using ListIterator (backward):");
        while (listItr.hasPrevious()) {
            System.out.println(listItr.previous());
        }

        // ------------------------------
        // 6. Sort in Ascending Order
        // ------------------------------
        Collections.sort(numbers);
        System.out.println("\n6️⃣ Sorted in Ascending Order:");
        for (int num : numbers) {
            System.out.println(num);
        }

        // ------------------------------
        // 7. Sort in Descending Order
        // ------------------------------
        Collections.sort(numbers, Collections.reverseOrder());
        System.out.println("\n7️⃣ Sorted in Descending Order:");
        for (int num : numbers) {
            System.out.println(num);
        }

        // Done!
        System.out.println("\n✅ Program Finished Successfully!");
    }
}
