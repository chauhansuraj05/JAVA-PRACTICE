class Codechef
{
	public static void rec(int i)
	{
	    if(i<=10){
	    System.out.println(i);
	    i++;
	    rec(i);
	    }
	}
	public static void main (String[] args)
	{
		System.out.println("Main Start");
		rec(1);
		System.out.println("Main End");
	}
}