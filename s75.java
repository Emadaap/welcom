public class s75 {
    public static void main(String[] args) {
        for(int a=1;a<=8;a++){
            int b=0;
            for(int c=1;c<=8;c++){
             b=a*c;
             int d=0;
             int e=1;
             while(b>0){
                 d=d+(b%8)*e;
                 e=e*10;
                 b=b/8;
             }
             System.out.println(a+"*"+b+"="+d+" ");
            }
            System.out.print("\b");
        }
    }
}
