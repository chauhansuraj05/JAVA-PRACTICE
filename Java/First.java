public class Main {
	public static void main(String[] args) {
		
		System.out.println("main start");
		div(10,2);
		add(2,2,2,2);
		sub(4,2,1);
		mul(2,2,2,1,1);
		System.out.println("main end");
	}
	
	public static void div (int a, int b){
	    int ans = a/b;
	    
		System.out.println(ans);
	}
		public static void add (int a, int b, int c,int d){
	    int ans = a+b+c+d;
	    
		System.out.println(ans);
	}
		public static void sub (int a, int b,int c){
	    int ans = a-b-c;
	    
		System.out.println(ans);
	}
		public static void mul (int a, int b,int c,int d,int e){
	    int ans = a*b*c*d*e;
	    
		System.out.println(ans);
	}
}