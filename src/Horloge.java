public class Horloge {

    private int Value;
    private static Horloge INSTANCE;

    private Horloge (){
        this.Value = 0;
    }

    public static synchronized Horloge getHorloge(){
        if (INSTANCE == null){
            INSTANCE = new Horloge();
        }
        return INSTANCE;
    }

    public int getValue() {
        return Value;
    }

    public void updateHorloge(){
        this.Value++;
    }
}
