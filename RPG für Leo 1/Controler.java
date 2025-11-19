
/**
 * Beschreiben Sie hier die Klasse Controler.
 * 
 * @author (Ihr Name) 
 * @version (eine Versionsnummer oder ein Datum)
 */
public class Controler
{
    // Instanzvariablen - ersetzen Sie das folgende Beispiel mit Ihren Variablen
    private int x;
    private Hero player;
    private StartGui gui1;
    private int Race;
    private int Class;
    private Charcreation cc;
  
    private MaingameGUI game1;
    private World world;
        /**
     * Konstruktor für Objekte der Klasse Controler
     */
    public Controler()
    {
        // Instanzvariable initialisieren
        gui1= new StartGui(this);
        
    }
    public void getcc(Charcreation cc)
    {
     this.cc=cc;
    }
    public void creationfinished()
    {
     
    
     createNewChar();
     
     System.out.println("create char");
     game1=new MaingameGUI();
     world= new World();
     world.Event1();
    }
    public void createNewChar()
    {
        player= new Hero(cc.getname(),cc.getCharRace(),cc.getCharClass(),this );
        
        
    }
   
    /**
     * Ein Beispiel einer Methode - ersetzen Sie diesen Kommentar mit Ihrem eigenen
     * 
     * @param  y    ein Beispielparameter für eine Methode
     * @return        die Summe aus x und y
     */
    public int beispielMethode(int y)
    {
        // tragen Sie hier den Code ein
        return x + y;
    }
}
