import java.util.Scanner;

class Max {
    public static void main(String args[]) {
        int a, b, c;
        Scanner in = new Scanner(System.in);

        System.out.print("enter value of a : ");
        a = in.nextInt();
        System.out.print("enter value of b : ");
        b = in.nextInt();
        System.out.print("enter value of c : ");
        c = in.nextInt();

        if (a >= b && a >= c) {
            System.out.println("a is biggest number");
        } else if (b >= a && b >= c) {
            System.out.println("b is biggest number");
        } else {
            System.out.println("c is biggest number");
        }
    }
}
