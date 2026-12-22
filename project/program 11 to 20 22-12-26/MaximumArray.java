class MaximumArray {

    static int maximum(int a[], int n) {
        if (n == 1) {
            return a[0];
        }

        int max = maximum(a, n - 1);

        if (a[n - 1] > max) {
            return a[n - 1];
        }

        return max;
    }

    public static void main(String args[]) {
        int a[] = {10, 50, 30, 80, 20};

        int max = maximum(a, a.length);

        System.out.println("Maximum Number: " + max);
    }
}