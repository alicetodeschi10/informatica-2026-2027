import java.util.Scanner;
public class MediaDelleAssenze {
    public static void main(String[] args) throws Exception {
        Scanner tastiera = new Scanner (System.in);
        int studenti;
        int contatore;
        int oreAssenza = 0;
        int media = 0;
        int totaleOre = 0;
        System.out.println("inserire numero di studenti");
        studenti = tastiera.nextInt();
        contatore= studenti;
        while (studenti< 0){
            System.out.println("il numero di studenti non può essere minore di 0, inserire un numero valido");
            studenti = tastiera.nextInt();
        }
        while (contatore>0){
        System.out.println("inserire ore di assenza");
        oreAssenza=tastiera.nextInt();
        totaleOre = totaleOre + oreAssenza;
        contatore--;
    }
    if (studenti == 0){
        System.out.println("gli studenti sono 0, media non calcolata");
    }
    else {
    media= totaleOre/studenti;
    System.out.println("totale ore di assenza: " + totaleOre +"\nmedia per studente: " + media);}
    tastiera.close();
    }
}
