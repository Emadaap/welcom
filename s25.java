import java.util.Scanner;
public class s25 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter number=");
        int n = scanner.nextInt();
        int s=1;
        for (int a = 1; a <= n; a++)
            s=s*a;
        System.out.print("s="+s);
    }
}
