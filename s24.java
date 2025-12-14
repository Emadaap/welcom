import java.util.Scanner;
public class s24 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("please enter n: ");
        int n = input.nextInt();
        int count = 0;
        for (int a = 1; a <= n; a++)
            if (n % a == 0) {
                count++;
                System.out.println(count);
            }
        if (count == 2) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
    }
}
