import java.util.*;

public class Main {
    public static void main(String[] args) {

        // Create one list with numbers
        ArrayList<Integer> list = new ArrayList<>();
        list.add(18);
        list.add(13);
        list.add(16);
        list.add(19);
        list.add(21);
        list.add(22);

        // Create two empty lists for even and odd
        ArrayList<Integer> even = new ArrayList<>();
        ArrayList<Integer> odd = new ArrayList<>();

        // Start index at 0
        int i = 0;

        // Run while loop till the end of the list
        while (i < list.size()) {
            
            // Take current number
            int num = list.get(i);

            // Check even or odd
            if (num % 2 == 0)
                even.add(num);
            else
                odd.add(num);

            // Move to next number
            i++;
        }

        // Show results
        System.out.println("Numbers: " + list);
        System.out.println("Even: " + even);
        System.out.println("Odd: " + odd);
    }
}

//help me to remove the odd one 
//import java.util.*;

//public class Main {
//    public static void main(String[] args) {

//        // Create an ArrayList with some numbers
//        ArrayList<Integer> list = new ArrayList<>();
//        list.add(18);
//        list.add(13);
//        list.add(16);
//        list.add(19);
//        list.add(21);
//        list.add(22);

//        System.out.println("Before Removing Odd Numbers: " + list);

//        // Use while loop to remove odd numbers
//        int i = 0;
//        while (i < list.size()) {
//            int num = list.get(i);

//            if (num % 2 != 0) {  // check if number is odd
//                list.remove(i);  // remove odd number
//                // don't increase i here, because list shifts left
//            } else {
//                i++;  // move to next only if not removed
//            }
//        }

//        System.out.println("After Removing Odd Numbers (Only Even Left): " + list);
//    }
//}
