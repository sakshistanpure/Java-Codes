public class Assignment_Operator
{
	public static void main(String[] args)
	{
		int a = 20;
		
		System.out.println("Addition = " + (a += 10));
		System.out.println("Subtraction = " + (a -= 10));
		System.out.println("Multiplication = " + (a *= 10));
		System.out.println("Division = " + (a /= 10));
		System.out.println("Modulus = " + (a %= 10));
	}
}