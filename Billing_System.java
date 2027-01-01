
import java.util.Scanner;

public class Billing_System
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("_________Billing System________");

        String name;
        int Quantity;
        double Discount = 0, Rate, Total_Amount, Final_Amount;

        System.out.println("Enter Product Name :");
        name = sc.nextLine();

        System.out.println("Enter Product Quantity :");
        Quantity = sc.nextInt();

        System.out.println("Enter Product Rate :");
        Rate = sc.nextDouble();

        Total_Amount = Rate * Quantity;

        if (Total_Amount >= 2000)
        {
            Discount = Total_Amount * 0.10;
        }

        Final_Amount = Total_Amount - Discount;

        System.out.println("____Final Bill____");
        System.out.println("Product Name : " + name);
        System.out.println("Product Quantity : " + Quantity);
        System.out.println("Product Rate : Rs." + Rate);
        System.out.println("Total Amount : Rs." + Total_Amount);
        System.out.println("Discount Amount : Rs." + Discount);
        System.out.println("Final Bill Amount : Rs." + Final_Amount);

        System.out.println("Thank you for Visiting!");

        sc.close();
    }
}
