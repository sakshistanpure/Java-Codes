public class Logical_Operator
{
	public static void main(String[] args)
	{
		int a = 20;
		int b = 10;

		System.out.println("Logical AND =" + (a>b && b<a));
		System.out.println("Logical OR =" + (a>b || b>a));
		System.out.println("Logical NOT =" + !(b>a));
	}
}