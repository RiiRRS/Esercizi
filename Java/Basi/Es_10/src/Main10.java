import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner in= new Scanner(System.in);
        int n,k;
        System.out.println("inserisci due variabili intere con il valore compreso tra un miliardo e due miliardi");
        n= in.nextInt();
        k=in.nextInt();
        System.out.println(n+";"+k+";"+(n+k)+";"+(n/k)+";"+(n*k));
    }
}