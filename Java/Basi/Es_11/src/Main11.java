import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner in= new Scanner(System.in);
        double n,k;
        System.out.println("inserisci due variabili double con il valore compreso tra un miliardo e due miliardi");
        n= in.nextDouble();
        k=in.nextDouble();
        System.out.println(n+";"+k+";"+(n+k)+";"+(n/k)+";"+(n*k));
    }
} 