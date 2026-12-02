import java.util.Scanner;

public class CassaAutomatica {
    public static void main(String[] args) throws Exception {
        Scanner tastiera = new Scanner(System.in);
        int numAcquisti, importo;
        double totaleScontato;

        numAcquisti = 0;
        totaleScontato = 0;
        
        System.out.println("inserire importo");
        importo = tastiera.nextInt();
        
        while (importo != 0) {
            if (importo < 0) {
                System.out.println("Importo non valido");
                System.out.println("inserire un importo valido");
                importo = tastiera.nextInt();
            } else {
                
                double prezzoScontato = importo;
                
                if (importo >= 100) {
                    prezzoScontato = importo * 0.8;
                } else if (importo >= 50) {
                    prezzoScontato = importo * 0.9;
                }
                
                numAcquisti = numAcquisti + 1;
                totaleScontato = totaleScontato + prezzoScontato;
                
                System.out.println("inserire importo");
                importo = tastiera.nextInt();
            }
        }
        
        System.out.println("acquisti: " + numAcquisti);
        System.out.println("totale: " + totaleScontato);
        
        tastiera.close();
    } 
} 