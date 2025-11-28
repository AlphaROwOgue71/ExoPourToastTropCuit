public class Client {

    private Horloge horloge;

    private int HeureEntreeAttente;

    private int HeureSortieAttente;


    public Client(Horloge horloge) {
        this.horloge = horloge;
        this.HeureEntreeAttente = horloge.getValue();
    }

    public void Servir() {
        HeureSortieAttente = horloge.getValue();
    }

    public int getTempsAttente() {

        int attente = this.HeureSortieAttente - this.HeureEntreeAttente;
        return attente;
    }
}
