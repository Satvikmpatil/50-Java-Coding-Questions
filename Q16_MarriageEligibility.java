import java.util.Scanner;

public class Q16_MarriageEligibility {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char gender = sc.next().charAt(0);
        int age = sc.nextInt();
        boolean eligible = (gender == 'M' || gender == 'm') ? age >= 21 : age >= 18;
        System.out.println(eligible ? "Eligible for Marriage" : "Not Eligible for Marriage");
        sc.close();
    }
}
