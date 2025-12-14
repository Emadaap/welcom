import java.util.Scanner;
public class s59 {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.print("Please enter a number: ");
        int n=scanner.nextInt();
        int a=2;
        while(n>1){
            int b=0;
            while(n%a==0){
                n=n/a;
                b++;
            }
            if(b>0)
                System.out.println(a+"^"+b+"*");
        }
    }
}
