import java.util.Scanner;

public class Q12_PrimesInRange {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        for (int num = n; num <= m; num++) {
            if (isPrime(num)) {
                System.out.println(num);
            }
        }
        sc.close();
    }

    static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }
}
