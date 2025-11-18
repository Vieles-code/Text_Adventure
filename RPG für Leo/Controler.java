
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
    private World world;
    private StartGui gui1;
    private int Race;
    private int Class;
    
    /**
     * Konstruktor für Objekte der Klasse Controler
     */
    public Controler()
    {
        // Instanzvariable initialisieren
        gui1= new StartGui(this);
    }
    public void createNewChar(String name,int Race, int Class)
    {
        player= new Hero(name,Race,Class);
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
