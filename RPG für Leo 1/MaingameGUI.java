
import java.awt.Frame;
import java.awt.Button;
import java.awt.TextField;
import java.awt.BorderLayout;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.GridLayout;
import java.awt.Color;
import java.awt.Panel;
/**
 * Beschreiben Sie hier die Klasse MaingameGui.
 * 
 * @author (Ihr Name) 
 * @version (eine Versionsnummer oder ein Datum)
 */
public class MaingameGUI extends Frame implements ActionListener
{
    // Instanzvariablen - ersetzen Sie das folgende Beispiel mit Ihren Variablen
    private TextField gametext;
    private Button inventory;
    private Button stats;
    private Panel Buttonpanel;
    private Button optionsB[];
    private InventoryGui inventorygui;
    /**
     * Konstruktor für Objekte der Klasse MaingameGui
     */
    public MaingameGUI()
    {
        // Instanzvariable initialisieren
        super("RPG-Spiel");
        setLayout(new BorderLayout());
        inventory= new Button("Inventory");
        stats = new Button("Stats");
        gametext= new TextField();
        add("Center",gametext);
        add("East",stats);
        add("West",inventory);
        setVisible(true);
        setSize(300,300);
        inventorygui=new InventoryGui();
    }
    public void actionPerformed(ActionEvent e)
    {
         if (e.getSource() == inventory)
         {
           inventory.enable(); 
         }
    
    }
}
