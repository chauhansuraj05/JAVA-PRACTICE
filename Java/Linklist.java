import java.util.*;

public class Main {
    public static void main(String[] args) {
        // Step 1: Create LinkedList
        LinkedList<Integer> list = new LinkedList<>();

        // Step 2: Add elements
        list.add(10);
        list.add(50);
        list.add(20);
        list.add(40);
        list.add(30);

        System.out.println("Original LinkedList: " + list);
        System.out.println("----------------------------------");

        // 1️⃣ Print using ListIterator
        System.out.println("Using ListIterator:");
        ListIterator<Integer> li = list.listIterator();
        while (li.hasNext()) {
            System.out.println(li.next());
        }

        System.out.println("----------------------------------");

        // 2️⃣ Print using get() method
        System.out.println("Using get() method:");
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }

        System.out.println("----------------------------------");

        // 3️⃣ Print using Iterator
        System.out.println("Using Iterator:");
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }

        System.out.println("----------------------------------");

        // 4️⃣ Print using for-each loop
        System.out.println("Using for-each loop:");
        for (int num : list) {
            System.out.println(num);
        }

        System.out.println("----------------------------------");

        // Step 3: Remove all elements one by one using Iterator
        Iterator<Integer> removeIt = list.iterator();
        while (removeIt.hasNext()) {
            removeIt.next();
            removeIt.remove();
        }

        System.out.println("LinkedList after removing all elements: " + list);

        System.out.println("----------------------------------");

        // Step 4: Add elements again for sorting
        list.add(10);
        list.add(50);
        list.add(20);
        list.add(40);
        list.add(30);

        // Step 5: Sort in descending order
        Collections.sort(list, Collections.reverseOrder());

        System.out.println("LinkedList in descending order: " + list);
    }
}
