import java.util.Scanner;
public class s48 {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter number=");
        int n=scanner.nextInt();
        int a=1;
        while (n>0){
            a=a*(n%10);
            n=n/10;
        }
        System.out.print("a="+a);
    }
}
