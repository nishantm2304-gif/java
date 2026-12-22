class PrimeNumber {
    public static void main(String args[]) {

        int num = Integer.parseInt(args[0]);
        int count = 0;

        for (int i = 1; i <= num; i++) {
            if (num % i == 0) {
                count++;
            }
        }

        if (num > 1 && count == 2) {
            System.out.println("Number is Prime");
        } else {
            System.out.println("Number is Not Prime");
        }
    }
}