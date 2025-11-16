public class Main {
	public static void main(String[] args) {
		System.out.println(power(2,3));
			System.out.println(factorial (5));
				System.out.println(evenOdd(7));	
				System.out.println(findMax(7,3,2));
				System.out.println(findMin(7,3,2));	
	}		
		public static double power(int a, int b) {
        double result = 1;
        for (int i = 1; i <= b; i++) {
            result= result *a;
        }
        return result;
    }
	
	public static long factorial (int n) { 
	 long ans = 1;
	 for (int i=1; i<=n;i++)
	 {
	ans=  ans *i;
	 }
	 return ans;
	
	}
	 public static String evenOdd(int n) {
        return (n % 2 == 0) ? "Even" : "Odd";
    }
    
   public static int findMax(int a, int b, int c) {
        int max = a;
        if (b > max) max = b;
        if (c > max) max = c;
        return max;
    }
    
   public static int findMin(int a, int b, int c) {
        int max = a;
        if (b < max) max = b;
        if (c < max) max = c;
        return max;
    }

}