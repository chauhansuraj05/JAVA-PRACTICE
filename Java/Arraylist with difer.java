import java.util.*;

public class Main {
    public static void main(String[] args) {

        
        int[] id = {1, 2, 3, 4, 5};
        String[] name = {"Aman", "Riya", "Tushar", "Neha", "Vikram"};
        double[] percentage = {72.5, 88.0, 34.0, 29.5, 91.2};

        
        System.out.println("All Students:");
        for (int i = 0; i < id.length; i++) {
            System.out.println(id[i] + " " + name[i] + " " + percentage[i]);
        }

        
        double max = percentage[0];
        int pos = 0;
        for (int i = 1; i < percentage.length; i++) {
            if (percentage[i] > max) {
                max = percentage[i];
                pos = i;
            }
        }
        System.out.println("\nTop Student: " + name[pos] + " " + max);

       
        System.out.println("\nFailed Students:");
        for (int i = 0; i < percentage.length; i++) {
            if (percentage[i] < 35) {
                System.out.println(name[i] + " " + percentage[i]);
            }
        }
    }
}
