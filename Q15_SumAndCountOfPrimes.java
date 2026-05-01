public class Q15_SumAndCountOfPrimes {
    public static void main(String[] args) {
        int sum = 0, count = 0;
        for (int i = 2; i <= 10; i++) {
            if (isPrime(i)) {
                sum += i;
                count++;
            }
        }
        System.out.println("Sum: " + sum);
        System.out.println("Count: " + count);
    }

    static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }
}
