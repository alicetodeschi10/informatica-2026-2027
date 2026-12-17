import java.util.Scanner;

public class TemperatureDellaSettimana {
    public static void main(String[] args) throws Exception {
        Scanner tastiera = new Scanner(System.in);
        int temperature;
        int max = Integer.MAX_VALUE ;
        int min = Integer.MIN_VALUE;
        double media;
        int giornoMin = 0;
        int giornoMax = 0;
        int escursione;
        int totaleTemp = 0;
        int giorniSotto = 0;
        for (int i = 1; i <= 7; i++) {
            System.out.println("inserire temperatura");
            temperature = tastiera.nextInt();
            if (i ==1 ){
                max = temperature;
                min = temperature;
            }
            if (temperature > max) {
                max = temperature;
                giornoMax = i;
            }
            if (temperature < min) {
                min = temperature;
                giornoMin = i;
            }
            if (temperature < 0) {
                giorniSotto++;
            }
            totaleTemp = totaleTemp + temperature;
        }

        media = (double) totaleTemp / 7;
        escursione = max - min;
        System.out.printf("temperatura media: %.2f gradi", media);
        System.out.println("\nMinima: " + min + " gradi" + " registrata il giorno: " + giornoMin + "\nmassima: " + max
                + " gradi" + " registrata il giorno: " + giornoMax + "\nEscursione: " + escursione + " gradi"
                + "\nGiorni sotto zero: " + giorniSotto);
        tastiera.close();

    }
}
