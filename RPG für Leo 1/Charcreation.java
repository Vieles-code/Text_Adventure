
/**
 * Beschreiben Sie hier die Klasse Charcreation.
 * 
 * @author (Ihr Name) 
 * @version (eine Versionsnummer oder ein Datum)
 */
public class Charcreation
{
    // Instanzvariablen - ersetzen Sie das folgende Beispiel mit Ihren Variablen
    private int Class;
    private int Race;
    private String name;
    private String sClass;
    private String sRace;
    /**
     * Konstruktor für Objekte der Klasse Charcreation
     */
    public Charcreation() 
    {
        // Instanzvariable initialisieren
        Race=0;
        
    }
    
    public void setClass(int Class)
    {
     this.Class=Class;
    }
    
    public void setRace(int Race){
    this.Race=Race;
    }
    
    public void setname(String name)
    {
     this.name=name;
    
    }
    
    public int getCharClass()
    {
     return Class;
    }
    
    public int getCharRace()
    {
     return Race;
    }
    
    public String getname()
    {
     return name;
    }
    
    public String getsCharRace()
    {
      if (getCharRace()==1)
      {
       sRace="Elf"; 
      }
      if (getCharRace()==2)
      {
       sRace="Mensch"; 
      }
      if (getCharRace()==3)
      {
       sRace="Zwerg"; 
      }
      if (getCharRace()==4 )
      {
       sRace="Dino"; 
      }
      return sRace;
    }
    public String getsCharClass()
    {
      if (getCharClass()==1)
      {
       sRace="Magier"; 
      }
      if (getCharClass()==2)
      {
       sRace="Krieger"; 
      }
      if (getCharClass()==3)
      {
       sRace="Waldläufer"; 
      }
      if (getCharClass()==4 )
      {
       sRace="Dieb"; 
      }
      return sRace;
    }
    }
