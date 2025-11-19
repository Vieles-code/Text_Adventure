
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
    private int Race;
    private int Class;
    private String name;
    private Controler c;
    private Zauber z;
    private Items item;
    /**
     * Konstruktor für Objekte der Klasse Hero
     */
    public Hero(String name,int Race, int Class,Controler c)
    {
        this.c=c;
        z=new Zauber();
        item= new Items();
        health= 8 +con;
        strength=1;
        dex=1;
        con=1;
        wisdom=1;
        intelligence=1;
        charisma= 1;
        
        goodness=0;
        evil=0;
    
      if (Class==1)
      {
       intelligence=intelligence++;
       enablespell(1);
      }
      if (Class==2)
      {
       strength++;
       con++;
      }
      if (Class==3)
      {
       dex++;
       item.gainitem(1);
      }
      if (Class==4)
      {
       dex++;
       charisma++;
      }
      if (Race==1)
      {
       intelligence=intelligence++;
       dex++;
      }
      if (Race==2)
      {
       strength++;
       charisma++;
      }
      if (Class==3)
      {
       con++;
       strength++;
      }
      if (Race==4)
      {
       con=con+3;
       strength=strength+3;
       intelligence--;
      }
      maxhealth= 8 +con;
        health= maxhealth;
    }
      public void enablespell(int i)
    {
     z.enablespell(i);
    }
    public int getstrenth()
    {
     return strength;
    }
    public int getcon()
    {
     return con;
    }
    public int getdex()
    {
     return dex;
    }
    public int getwintelligence()
    {
     return intelligence;
    }
    public int gewisdom()
    {
     return wisdom;
    }public int getcharisma()
    {
     return charisma;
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
