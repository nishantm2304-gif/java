import java.util.Scanner;

class Max3 {
    public static void main(String args[]) {
        int n;
        int max1 = 0, max2 = 0, max3 = 0;
        Scanner in = new Scanner(System.in);

        System.out.println("enter 10 values : ");
        for (int i = 1; i <= 10; i++) {
            System.out.print("value no." + i + " : ");
            n = in.nextInt();
            if (n > max1) {
                max3 = max2;
                max2 = max1;
                max1 = n;
            } else if (n > max2) {
                max3 = max2;
                max2 = n;
            } else if (n > max3) {
                max3 = n;
            }
        }
        System.out.println("Maximum 1 = " + max1);
        System.out.println("Maximum 2 = " + max2);
        System.out.println("Maximum 3 = " + max3);
    }
}
