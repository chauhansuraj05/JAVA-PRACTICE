import java.util.ArrayList;
import java.util.List;

class Codechef
{
    public static void main (String[] args) 
    {
        List al = new ArrayList();
        al.add(10);
        al.add(15.5);
        al.add('a');
        al.add("Qsp");
        al.add(false);
        al.add(null);

        
        System.out.println(al.get(0));
        System.out.println(al.get(1));
        System.out.println(al.get(2));
        System.out.println(al.get(3));
        System.out.println(al.get(4));
        System.out.println(al.get(5));

        System.out.println();

        
        for (int i = 0; i < al.size(); i++) {
            System.out.println(al.get(i));
        }
    }
}
