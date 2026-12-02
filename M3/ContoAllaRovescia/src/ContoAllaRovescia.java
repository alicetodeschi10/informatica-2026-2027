import java.util.Scanner;
public class ContoAllaRovescia {
    public static void main(String[] args) throws Exception {
        Scanner tastiera = new Scanner (System.in);
        System.out.println("inserire i secondi mancanti");
        int numero = tastiera.nextInt();
        System.out.println("secondi mancanti");
        while (numero > 0 ){
            System.out.println(numero);
            numero --;
        }
    tastiera.close();
    }
}
