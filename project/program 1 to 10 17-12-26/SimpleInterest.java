import java.util.Scanner;

class SimpleInterest {
    public static void main(String args[]) {
        float p, r, t, si;
        Scanner in = new Scanner(System.in);

        System.out.print("Enter Principal amount : ");
        p = in.nextFloat();
        System.out.print("Enter Rate of interest : ");
        r = in.nextFloat();
        System.out.print("Enter Time (in years) : ");
        t = in.nextFloat();

        si = (p * r * t) / 100;
        System.out.println("Simple Interest = " + si);
    }
}
