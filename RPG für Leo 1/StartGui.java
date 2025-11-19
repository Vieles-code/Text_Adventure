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
    private Panel buttonpanel;
    private Button option1B;
    private Button option2B;
    private Button option3B;
    private Button option4B;
    private Button option[];
    /**
     * Konstruktor für Objekte der Klasse Gui
     */
    public StartGui(Controler c)
    {
        // Instanzvariable initialisieren
       
        super("RPG-Spiel");
        guistage= 1;
        cc= new Charcreation();
        option= new Button[5];
        this.c=c;
        setLayout(new BorderLayout());
        newCharB= new Button("Erzählen (Create a new Char)");
        Ausgabestart=new TextField();
        setText("Herzlich Willkommen zu diesem Abenteur. Bevor wir aufbrechen erzählt mir doch ein Wenig von euch");
        newCharB.addActionListener(this);
        add("Center",Ausgabestart);
        add("South",newCharB);
        setSize(500,500);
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
     
     validate();
     repaint();
     
     
    }
    public void guistage3()
    {
     if(cc.getname().equals("")){
     cc.setname("Niemand");
     setText("Ihr habt keinen Namen. Wer ist man den ohne Namen? Dann ist man Niemand. Ihr seid Niemand. Dennoch bleibt unverkennbar ihr seid ein...(Bitte Rasse eingeben. Elf oder Mensch oder Zwerg oder Dino. )");
     
    }
     else
     setText(cc.getname() +" heißt ihr also? Naja was haben sich eure Eltern nur dabei gedacht." + System.lineSeparator() +"Auf der anderen Seite garkein unpassender Name für ein...(Bitte Rasse eingeben. Elf oder Mensch oder Zwerg oder Dino. )");
     
     setTexteingabe("");
     guistage=3;
     validate();
     repaint();
     
    }
    public void guistage4()
    {
     remove(weiterB);
     buttonpanel= new Panel();
     buttonpanel.setLayout(new GridLayout());
     add(buttonpanel,BorderLayout.SOUTH);
     for(int i=1;i<=4;i++)
     {
      if (i==1)
      {
       option[i]= new Button("Magier");
      }
      if (i==2)
      {
       option[i]= new Button("Krieger");
      }
      if (i==3)
      {
       option[i]= new Button("Waldi");
      }
      if (i==4)
      {
       option[i]= new Button("Dieb");
      }
     }
        for(int i=1;i<=4;i++)
     {
        buttonpanel.add(option[i]);        
     
    
      }
      for(int i=1;i<=4;i++)
     {
        option[i].addActionListener(this);   
     
    
      }
     System.out.println("test");
     setText("Ein "+cc.getsCharRace()+". Eures Gleichen sieht man hier heute selten. Und dan auch noch in der Gewandung eines...");
     setTexteingabe("");
     guistage=4;
     validate();
     repaint();
     
    }
    public void guistage5()
    {
     setText("Ein"+ cc.getsCharClass()+ "seit ihr also? für mehr hats wohl nicht gereicht. Naja man muss sich mit dem Zufrieden geben das man kriegt.");
     remove(buttonpanel);
     add(weiterB);
     guistage=5;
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
        for(int i=1;i<=4;i++)
        {
            if(guistage==4)
        {
         if (e.getSource() == option[i])
         {
           cc.setClass(i);
           guistage5();
         }    
        } 
        }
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
            if(guistage==5)
            {
             setVisible(false);
             c.getcc(cc);
             c.creationfinished();
                
                
            }
        }
    }
}

