public class s40 {
    public static void main(String[] args) {
        int a=0;
        int b=1;
        while(a<50){
            int c=0;
            for(int d=1;d<=b;d++)
                if(b%d==0)
                    c++;
        if(c==2)
            a++;
        b++;
        }
    System.out.println("b="+(b-1));
    }
}
