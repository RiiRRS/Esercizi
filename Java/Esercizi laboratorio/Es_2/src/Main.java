import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner in= new Scanner(System.in);
        int a,b,c;
        a= in.nextInt();
        b= in.nextInt();
        c= in.nextInt();
        int magg=0;
        if (a>magg){
            magg=a;
        }
        if (b>magg) {
            magg=b;
        }
        if (c>magg){
            magg=c;
        }
        System.out.println(magg);

    }
}