import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);


        LampadinaIntelligente l = new LampadinaIntelligente(50);
        System.out.println("\n--- MENU LAMPADINA ---");
        System.out.println("1. Imposta nome");
        System.out.println("2. Imposta colore");
        System.out.println("3. Accendi lampadina");
        System.out.println("4. Spegni lampadina");
        System.out.println("5. Aumenta illuminazione");
        System.out.println("6. Diminuisci illuminazione");
        System.out.println("7. Mostra stato lampadina");
        System.out.println("0. Esci");
        System.out.print("Scelta: ");
        int scelta = in.nextInt();

        switch (scelta)\
    }

}