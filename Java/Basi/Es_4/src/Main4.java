import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner in= new Scanner(System.in);
        double n;
        int k;
        float j;
        System.out.println("inserisci un numero reale");
        n=in.nextDouble();
        System.out.println("inserisci un numero reale");
        j=in.nextFloat();
        System.out.println("inserisci un numero intero");
        k=in.nextInt();
        System.out.println("i numer inseriti sono:"+k+", "+j+", "+n);

    }
}