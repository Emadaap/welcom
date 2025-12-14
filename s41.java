public class s41 {
    public static void main(String[] args) {
        long a=2;
        long b=0;
        long c=1;
        long d=0;
        System.out.println("a1="+b);
        System.out.println("a2="+c);
        while(a<50) {
            d=b+c;
            b=c;
            c=d;
            a++;
            System.out.println("a"+a+"="+d);
        }
    }
}
