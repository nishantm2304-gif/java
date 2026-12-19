import java.util.Scanner;

class EvenOdd {
    public static void main(String args[]) {
        int num;
        Scanner input = new Scanner(System.in);

        System.out.print("enter a number : ");
        num = input.nextInt();

        if (num % 2 == 0) {
            System.out.println("entered number is even number");
        } else {
            System.out.println("entered number is odd number");
        }
    }
}
