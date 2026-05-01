import java.util.Scanner;

public class Q29_ReplaceSubstring {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        String oldStr = sc.nextLine();
        String newStr = sc.nextLine();
        System.out.println(str.replace(oldStr, newStr));
        sc.close();
    }
}
