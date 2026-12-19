import java.util.Scanner;

class UsdToInr {
    public static void main(String args[]) {
        double usd, inr;
        Scanner in = new Scanner(System.in);

        System.out.print("Enter amount in US$ : ");
        usd = in.nextDouble();

        inr = usd * 85.0;
        System.out.println("Amount in Indian Rupee = " + inr);
    }
}
