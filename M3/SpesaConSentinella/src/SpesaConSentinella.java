import java.util.Scanner;

public class SpesaConSentinella {
    public static void main(String[] args) throws Exception {
        Scanner tastiera = new Scanner(System.in);

        int importo;
        int contatore = 0;
        int totale = 0;
        int maggioreVenti = 0;
        do {
            
            System.out.println("inserire importo in centesimi");
            importo = tastiera.nextInt();

            if (importo == 0) {
                continue;
            }

            if (importo > 2000) {
                maggioreVenti++;
            }

            totale = totale + importo;
            contatore++;

        } while (importo != 0);
        if (contatore == 0) {
            System.out.println("sono state registrate zero spese");
        } else {
            System.out.println("spese registrate: " + contatore + "\nTotale:" + (totale / 100)
                    + "\nSpese sopra i 20 euro: " + maggioreVenti);
        }
    }
}
