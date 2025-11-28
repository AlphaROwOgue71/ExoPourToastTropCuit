import java.util.ArrayList;
import java.util.concurrent.ThreadLocalRandom;

public class Guichet {

    private int dispo;

    private ArrayList<Client> clientEnAttente;

    private ArrayList<Client> clientServi;

    public Guichet(){
        this.dispo = 0;
        this.clientEnAttente = new ArrayList<Client>();
        this.clientServi = new ArrayList<Client>();
    }

    public int getDispo() {
        return dispo;
    }
    public void updateDispo() {
        this.dispo--;
    }

    public void setNewDispo(int nbGuichet) {
        this.dispo = ThreadLocalRandom.current().nextInt(0, nbGuichet+1);
    }

    public void nouveauClientEnAttente(Horloge horloge) {
        this.clientEnAttente.add(new Client(horloge));
    }

    public void terminerServiceClient(){
        if(this.clientEnAttente.size()>0){
            Client client = clientEnAttente.getFirst();
            this.clientEnAttente.removeFirst();
            client.Servir();
            this.clientServi.add(client);
        }
    }

    public ArrayList<Client> getClientServi() {
        return clientServi;
    }


}
