
/**
 * Beschreiben Sie hier die Klasse Items.
 * 
 * @author (Ihr Name) 
 * @version (eine Versionsnummer oder ein Datum)
 */
public class Items
{
    // Instanzvariablen - ersetzen Sie das folgende Beispiel mit Ihren Variablen
    private int x;
    private boolean items[];
    /**
     * Konstruktor für Objekte der Klasse Items
     */
    public Items()
    {
        // Instanzvariable initialisieren
        x = 0;
    }
    public void gainitem(int i)
    {
     items[i]=true;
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
