import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
    String nome,cognome,provider,indirizzo="",indirizzoPrec="";
        for (int i = 0; i < 2; i++) {
            System.out.println("inserisci nome");
            nome=in.next();
            System.out.println("inserisci cognome");
            cognome=in.next();
            System.out.println("inserisci nome del provider");
            provider=in.next();
            indirizzo=nome+"."+cognome+"@"+provider+".it";
            if (i==0){
                indirizzoPrec=indirizzo;
            }
            if (indirizzoPrec.equals(indirizzo)) {
                System.out.println("uguali");       
            }
        }
    }
}