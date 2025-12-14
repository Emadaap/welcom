import java.util.Scanner;
public class s82 {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.print("Please enter a n:");
        int n=scanner.nextInt();
        int a=0;
        int b=1;
        while (n>0){
            a=a+(n%2)*b;
            b=b*10;
            n=n/2;
        }
        System.out.println("a="+a);
    }
}
