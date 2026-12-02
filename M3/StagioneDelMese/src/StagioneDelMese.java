import java.util.Scanner;

public class StagioneDelMese {
    public static void main(String[] args) {
        Scanner tastiera = new Scanner(System.in);
        System.out.print("Inserisci il numero del mese (1-12): ");
        int mese = tastiera.nextInt();

        switch (mese) {
            case 12, 1, 2 -> System.out.println("Il mese " + mese + " appartiene all'inverno.");
            case 3, 4, 5 -> System.out.println("Il mese " + mese + " appartiene alla primavera.");
            case 6, 7, 8 -> System.out.println("Il mese " + mese + " appartiene all'estate.");
            case 9, 10, 11 -> System.out.println("Il mese " + mese + " appartiene all'autunno.");
            default -> System.out.println("Il mese " + mese + " non esiste.");
        }

        tastiera.close();
    }
}
