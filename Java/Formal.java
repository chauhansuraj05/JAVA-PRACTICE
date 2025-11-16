public class Main {
	public static void main(String[] args) {
		add();
		toAdd(2,1);
		System.out.println(forAdd(2,3,1,1));
			System.out.println(str("Suraj"," Chauhan"));
		
	}
		public static void add() {
		    int a= 2,b= 3;
		    int ans= a+ b;
		    System.out.println(ans);
		
	}
		public static void toAdd(int a, int b) {
		    int ans = a+b;
		    
		System.out.println(ans);
	}
		public static int forAdd(int a, int b, int c ,int d) {
		    int ans = a+b+c+d;
		    
		    return ans;
		
	}
		public static String str(String a, String b) {
		    
		    String ans = a+ b;
		    return ans;
		
	}
	
}