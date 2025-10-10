import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner in= new Scanner(System.in);
        double k;
        int n;

        System.out.println("inserisci un double:");
        k= in.nextDouble();
        System.out.println("inserisci un intero");
        n=in.nextInt();
        System.out.println((float)n*k);

    }
}