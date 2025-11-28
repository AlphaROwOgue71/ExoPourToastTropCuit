import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int nbGuichets = sc.nextInt();
        CentreDeGuichets Centre = new CentreDeGuichets(nbGuichets);
        Centre.commencerGuichetage();

        System.out.println("Fin du service : Affichage Statistique");
        System.out.println("---------------------------");

        ArrayList<Guichet> guichets = Centre.getGuichets();
        System.out.println(" Stats Générales : " + StatisticReader.getStatsAll(guichets));
        System.out.println("---------------------------");
        for (Guichet guichet : guichets) {
            System.out.println("Stats Guichet n°"+ (guichets.indexOf(guichet)+1) +" : " + StatisticReader.getStatsFileIndividuelle(guichet));
        }
        System.out.println("---------------------------");
    }
}