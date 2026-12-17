import java.util.Scanner;
/* Il ciclo do/while è più adatto perché l'anno di nascita deve essere chiesto almeno una volta prima di poterlo controllare.
 * Usando un semplice while bisognerebbe chiedere l'anno due volte o dare un valore finto non valido */
public class ControlloAnnoNascita {
    public static void main(String[] args) throws Exception {
        Scanner tastiera = new Scanner (System.in);
        int annoNascita;
        int contatore = 0;
        System.out.println("inserire anno di nascita");
        do{
            annoNascita = tastiera.nextInt();
            if (annoNascita<1920 || annoNascita>2026){
            System.out.println("anno di nascita non valido, inserire un anno valido");}
            contatore++;
        }
        while (annoNascita<1920 || annoNascita>2026);
        System.out.println("anno accettato: " + annoNascita + "\nTentativi necessari: " + contatore);
            tastiera.close();

        }
        
    }

