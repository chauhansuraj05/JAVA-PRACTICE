class Calculator {
    
  public  void add(int a, int b) {
        System.out.println(a + b);
    }

    public void add(int a, int b, int c) {
        System.out.println(a + b + c);
    }
}

public class Main {
    public static void main(String[] args) {
      
        Calculator calc = new Calculator();

        
        calc.add(5, 10);       
        calc.add(2, 4, 6);      
    }
}
