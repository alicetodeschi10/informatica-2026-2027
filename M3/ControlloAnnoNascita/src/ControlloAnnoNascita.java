import java.util.Scanner;
public class ControlloAnnoNascita {
    public static void main(String[] args) throws Exception {
        Scanner tastiera = new Scanner (System.in);
        int annoNascita;
        int contatore = 0;
        do{
            annoNascita = tastiera.nextInt();
            System.out.println("anno di nascita non valido, inserire un anno valido");
            contatore++;
        }
        while (annoNascita<1920 || annoNascita>2026);
        System.out.println("anno accettato: " + annoNascita + "\nTentativi necessari: " + contatore);
            tastiera.close();

        }
        
    }

