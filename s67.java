import java.util.Scanner;
public class s67 {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.print("Enter a number:");
        int a=0;
        for(int b=1;b<=5;b++){
            int n=scanner.nextInt();
            int c=n;
            int d=0;
            while(n>0){
                int e=n%10;
                d=(d*10)+e;
                n=n/10;
            }
            if(d==c){
                a++;
            }
        }
        System.out.println(a);
    }
}
