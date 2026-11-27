import java.util.Scanner;

public class MonitoraggioTemperature {
    public static void main(String[] args) throws Exception {
        Scanner tastiera = new Scanner(System.in);
        System.out.println("inserire la soglia");
        int S = tastiera.nextInt();
        int somma = 0;
        int maggioreS = 0;
        double media;
        int temperatura;
        for (int contatore = 0; contatore <= 5; contatore++) {
            System.out.println("inserire temperatura");
            temperatura = tastiera.nextInt();
            somma = somma + temperatura;
            if (temperatura > S) {
                maggioreS++;
            }
        }
        media = somma / 6;
        System.out.println("media: " + media + "\nLetture maggiori della soglia: " + maggioreS);
        tastiera.close();
    }
}
