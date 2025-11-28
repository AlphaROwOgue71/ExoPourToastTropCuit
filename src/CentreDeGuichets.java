import java.util.ArrayList;

public class CentreDeGuichets {

    private Horloge horloge;

    private ArrayList<Guichet> guichets;

    private int nbGuichets;

    public CentreDeGuichets(int n){
        this.guichets = new ArrayList<Guichet>();
        for(int i = 0; i < n; i++){
            this.guichets.add(new Guichet());
        }
        this.nbGuichets = n;
        this.horloge = Horloge.getHorloge();
    }

    public ArrayList<Guichet> getGuichets(){
        return this.guichets;
    }

    public void commencerGuichetage() {
        while(this.horloge.getValue() < 100000){
            for(Guichet guichet : this.guichets){
                guichet.nouveauClientEnAttente(horloge);
                guichet.setNewDispo(nbGuichets);
                if (guichet.getDispo() == 0){
                    guichet.terminerServiceClient();
                    System.out.println("Client Servi au Guichet n°" + (this.guichets.indexOf(guichet)+1));
                    guichet.setNewDispo(nbGuichets);
                }else {
                    guichet.updateDispo();
                }
            }
            horloge.updateHorloge();
        }
    }
}
