public class Main {
    public static void main(String[] args) {

       
        int id1 = 1, id2 = 2, id3 = 3, id4 = 4, id5 = 5;
        String n1 = "Aman", n2 = "Riya", n3 = "Tushar", n4 = "Neha", n5 = "Vikram";
        double p1 = 72.5, p2 = 88.0, p3 = 34.0, p4 = 29.5, p5 = 91.2;

        
        System.out.println("All Students:");
        System.out.println(id1 + " " + n1 + " " + p1);
        System.out.println(id2 + " " + n2 + " " + p2);
        System.out.println(id3 + " " + n3 + " " + p3);
        System.out.println(id4 + " " + n4 + " " + p4);
        System.out.println(id5 + " " + n5 + " " + p5);

        
        double highest = p1;
        String topName = n1;
        if (p2 > highest) { highest = p2; topName = n2; }
        if (p3 > highest) { highest = p3; topName = n3; }
        if (p4 > highest) { highest = p4; topName = n4; }
        if (p5 > highest) { highest = p5; topName = n5; }

        System.out.println("\nTop Student: " + topName + " " + highest);

      
        System.out.println("\nFailed Students:");
        if (p1 < 35) System.out.println(n1 + " " + p1);
        if (p2 < 35) System.out.println(n2 + " " + p2);
        if (p3 < 35) System.out.println(n3 + " " + p3);
        if (p4 < 35) System.out.println(n4 + " " + p4);
        if (p5 < 35) System.out.println(n5 + " " + p5);
    }
}
