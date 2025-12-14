import java.util.Scanner;
public class s81 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Please enter a n:");
        int n = scanner.nextInt();
        int a = 0;
        int b = 1;
        while (n > 0) {
            if (n % 10 != 0) {
                a = a + (n % 10) + b;
                b = b * 10;
            }
            n = n / 10;
        }
        System.out.println("a=" + a);
    }
}