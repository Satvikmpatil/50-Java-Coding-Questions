import java.util.Scanner;

public class Q05_TypeConversion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float f = sc.nextFloat();
        int i = sc.nextInt();
        System.out.println((int) f);
        System.out.println((float) i);
        sc.close();
    }
}
