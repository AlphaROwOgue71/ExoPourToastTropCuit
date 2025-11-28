import java.util.ArrayList;

public class StatisticReader {

    public static float getStatsFileIndividuelle(Guichet guichet) {
        ArrayList<Client> clients = guichet.getClientServi();
        if (clients.size() == 0) {
            return -1;
        }
        float x = 0;

        for( Client client : clients){
            x += client.getTempsAttente();
        }

        return x/clients.size();
    }

    public static float getStatsAll(ArrayList<Guichet> guichets) {

        if (guichets.size() == 0) {
            return -1;
        }
        float y = 0;
        for( Guichet guichet : guichets){
            ArrayList<Client> clients = guichet.getClientServi();
            if (clients.size() == 0) {
                return -1;
            }
            float x = 0;

            for( Client client : clients){
                x += client.getTempsAttente();
            }
            y += x/clients.size();
        }
        return y/guichets.size();
    }
}
