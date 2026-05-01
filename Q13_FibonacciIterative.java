import java.util.Scanner;

public class Q13_FibonacciIterative {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int k = sc.nextInt();
        int a = 0, b = 1;
        for (int i = 0; i < k; i++) {
            System.out.print(a + (i < k - 1 ? " " : "\n"));
            int temp = a + b;
            a = b;
            b = temp;
        }
        sc.close();
    }
}
