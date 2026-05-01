import java.util.Scanner;

public class Q18_VowelChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine().toLowerCase();
        boolean hasA = false, hasE = false, hasI = false, hasO = false, hasU = false;
        for (char c : str.toCharArray()) {
            if (c == 'a') hasA = true;
            else if (c == 'e') hasE = true;
            else if (c == 'i') hasI = true;
            else if (c == 'o') hasO = true;
            else if (c == 'u') hasU = true;
        }
        System.out.println(hasA && hasE && hasI && hasO && hasU
            ? "Contains all five vowels"
            : "Does not contain all five vowels");
        sc.close();
    }
}
