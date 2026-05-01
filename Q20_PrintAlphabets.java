public class Q20_PrintAlphabets {
    public static void main(String[] args) {
        for (char c = 'a'; c <= 'z'; c++) {
            System.out.print(c + (c < 'z' ? " " : "\n"));
        }
        for (char c = 'A'; c <= 'Z'; c++) {
            System.out.print(c + (c < 'Z' ? " " : "\n"));
        }
    }
}
