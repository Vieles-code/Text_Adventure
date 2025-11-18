
/**
 * Beschreiben Sie hier die Klasse Hero.
 * 
 * @author (Ihr Name) 
 * @version (eine Versionsnummer oder ein Datum)
 */
public class Hero
{
    // Instanzvariablen - ersetzen Sie das folgende Beispiel mit Ihren Variablen
    private int maxhealth;
    private int health;
    private int strength;
    private int dex;
    private int con;
    private int wisdom;
    private int intelligence;
    private int charisma;
    private int goodness;
    private int evil;
    private String name;
    /**
     * Konstruktor für Objekte der Klasse Hero
     */
    public Hero(String name,int Race, int Class)
    {
        
        
        health= 8 +con;
        strength=1;
        dex=1;
        con=1;
        wisdom=1;
        intelligence=1;
        charisma= 1;
        maxhealth= 8 +con;
        health= maxhealth;
        goodness=0;
        evil=0;

    }

    /**
     * Ein Beispiel einer Methode - ersetzen Sie diesen Kommentar mit Ihrem eigenen
     * 
     * @param  y    ein Beispielparameter für eine Methode
     * @return        die Summe aus x und y
     */
    public void heal(int x)
    {
     health=health+x;
     if(health>maxhealth)
     {
      health=maxhealth;   
     }
        
    }
    public int gethealth()
    {
     return health;
    }
}
