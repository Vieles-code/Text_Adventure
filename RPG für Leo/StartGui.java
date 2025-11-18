import java.awt.Frame;
import java.awt.Button;
import java.awt.TextField;
import java.awt.BorderLayout;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.GridLayout;
import java.awt.Color;
/**
 * Beschreiben Sie hier die Klasse Gui.
 * 
 * @author (Ihr Name) 
 * @version (eine Versionsnummer oder ein Datum)
 */
public class StartGui extends Frame implements ActionListener
{
    // Instanzvariablen - ersetzen Sie das folgende Beispiel mit Ihren Variablen
    private Controler c;
    private Button newCharB;
    private TextField Ausgabestart;
    private Charcreation cc;
    private TextField eingabe;
    private Button weiterB;
    private int guistage;
     /**
     * Konstruktor für Objekte der Klasse Gui
     */
    public StartGui(Controler c)
    {
        // Instanzvariable initialisieren
       
        super("RPG-Spiel");
        guistage= 1;
        cc= new Charcreation();
        this.c=c;
        newCharB= new Button("Erzählen (Create a new Char)");
        Ausgabestart=new TextField();
        setText("Herzlich Willkommen zu diesem Abenteur. Bevor wir aufbrechen erzählt mir doch ein Wenig von euch");
        newCharB.addActionListener(this);
        add("Center",Ausgabestart);
        add("South",newCharB);
        setSize(300,300);
        setVisible(true);
    }
    public void guistage2()
    {
     remove(newCharB);
     weiterB= new Button("Weiter");
     setText("Wie heißt ihr den wertes Wesen?(bitte ins andere Textfeld eintippen. Dann Weiter klicken.)");
     add("South",weiterB);
     eingabe= new TextField();
     add("North",eingabe);
     guistage=2;
     weiterB.addActionListener(this);
     
     
     repaint();
     
     
    }
    public void guistage3()
    {
     setText(cc.getname() +"heißt ihr also? Naja was haben sich eure Eltern nur dabei gedacht.Auf der anderen Seite garkein unpassender Name für ein...(Bitte Rasse eingeben. Elf oder Mensch oder Zwerg oder Dino. )");
     setTexteingabe("");
     guistage=3;
     
     
    }
    public void guistage4()
    {
     setText("Ein "+cc.getsCharRace()+". Eures Gleichen sieht man hier heute selten.");
     setTexteingabe("");
     guistage=4;
     validate();
     repaint();
     
    }
    public void setText(String Inhalt)
    {
     Ausgabestart.setText(Inhalt);
    
    }
    public void setTexteingabe(String Inhalt)
    {
     eingabe.setText(Inhalt);
    
    }
    public void actionPerformed(ActionEvent e)
    {
         if (e.getSource() == newCharB)
        {
            
            guistage2();
            
        
        }
         if (e.getSource() == weiterB)
        { 
             if(guistage==2)
             {
                if(eingabe.getText()!= null){
                cc.setname(eingabe.getText());
                guistage3();
               }
            }
              else{
                   if(guistage==3)
                   {
                     if (eingabe.getText().equals("Elf"))
                     {
                       cc.setRace(1); 
                     }
                     if (eingabe.getText().equals("Mensch"))
                     {
                       cc.setRace(2); 
                     }
                     if (eingabe.getText().equals("Zwerg"))
                     {
                       cc.setRace(3); 
                     }
                     if (eingabe.getText().equals("Dino"))
                     {
                       cc.setRace(4); 
                     }
                     if(cc.getCharRace()==0)
                     { setText("Naja unter der Kleidung erkennt mans nicht. würdet ihr bitte den Mantel ablegen(Einabe ungültig bitte propiere es nochmal. achte auf die exakte schreibweise.)");
                     
                    }else
                        {
                         guistage4();   
                        }
                     } 
                  }
        }
    }
}

