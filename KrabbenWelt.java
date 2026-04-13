import greenfoot.*;
import java.util.HashMap;
import java.util.Map;

/**
 * 
 */
public class KrabbenWelt extends World {
  private static final int WELT_BREITE = 560;
  private static final int WELT_HOEHE = 560;
  private static final int ZELLENGROESSE = 1;
  private static final int ANZAHL_WUERMER = 10;
  private static final int ANZAHL_HUMMER = 3;
  private static final int PUNKTE_PRO_WURM = 10;
  private static final int RAND_ABSTAND = 40;
  private static final int MAX_PLATZIERUNGSVERSUCHE = 100;
  private static final int TEXT_WUERMER_X = 130;
  private static final int TEXT_WUERMER_Y = 30;
  private static final int TEXT_PUNKTE_X = 390;
  private static final int TEXT_PUNKTE_Y = 30;
  private static final int TEXT_ENDE_X = 280;
  private static final int TEXT_ENDE_Y = 55;
  private static final int TEXT_START_X = 280;
  private static final int TEXT_START_Y = 250;
  private static final int TEXT_PAUSE_X = 280;
  private static final int TEXT_PAUSE_Y = 85;
  private static final int TEXT_HINWEIS_X = 280;
  private static final int TEXT_HINWEIS_Y = 535;
  private static final Color TEXT_FARBE = new Color(14, 76, 49);
  private static final Color TEXT_KONTUR = new Color(17, 58, 117);

  private int gefresseneWuermer;
  private int punkte;
  private boolean spielLaeuft;
  private boolean spielVorbei;
  private boolean spielGestartet;
  private boolean spielPausiert;
  private final Map<String, TextAnzeige> textElemente = new HashMap<>();

  /**
   * 
   */
  public KrabbenWelt() {
    super(WELT_BREITE, WELT_HOEHE, ZELLENGROESSE);
    gefresseneWuermer = 0;
    punkte = 0;
    spielLaeuft = false;
    spielVorbei = false;
    spielGestartet = false;
    spielPausiert = false;
    prepare();
    aktualisiereAnzeige();
    zeigeStartmenue();
  }

  @Override
  public void act() {
    String taste = Greenfoot.getKey();
    if (taste == null) {
      return;
    }

    if (spielVorbei) {
      if (taste.equalsIgnoreCase("r")) {
        Greenfoot.setWorld(new KrabbenWelt());
      }
      return;
    }

    if (!spielGestartet) {
      if (istStarttaste(taste)) {
        spielGestartet = true;
        spielLaeuft = true;
        entferneStartmenue();
        setzeText("hinweis", "P: Pause/Fortsetzen", TEXT_HINWEIS_X, TEXT_HINWEIS_Y, 24);
      }
      return;
    }

    if (taste.equalsIgnoreCase("p")) {
      if (spielPausiert) {
        spielPausiert = false;
        spielLaeuft = true;
        entfernePausehinweis();
      } else {
        spielPausiert = true;
        spielLaeuft = false;
        zeigePausehinweis();
      }
    }
  }

  /**
   * Prepare the world for the start of the program.
   * That is: create the initial objects and add them to the world.
   */
  private void prepare() {
    Krabbe krabbe = new Krabbe();
    addObject(krabbe, WELT_BREITE / 2, WELT_HOEHE / 2);

    for (int i = 0; i < ANZAHL_WUERMER; i++) {
      addObjectZufaellig(new Wurm());
    }

    for (int i = 0; i < ANZAHL_HUMMER; i++) {
      addObjectZufaellig(new Hummer());
    }
  }

  public boolean isSpielLaeuft() {
    return spielLaeuft;
  }

  public void wurmGefressen() {
    if (!spielLaeuft) {
      return;
    }

    Greenfoot.playSound("slurp.wav");
    gefresseneWuermer++;
    punkte += PUNKTE_PRO_WURM;
    aktualisiereAnzeige();

    if (gefresseneWuermer >= ANZAHL_WUERMER) {
      Greenfoot.playSound("fanfare.wav");
      spielLaeuft = false;
      spielVorbei = true;
      spielPausiert = false;
      entfernePausehinweis();
      setzeText("ende1", "Gewonnen! Alle Wuermer gefressen.", TEXT_ENDE_X, TEXT_ENDE_Y, 26);
      setzeText("ende2", "Druecke R zum Neustart.", TEXT_ENDE_X, TEXT_ENDE_Y + 30, 24);
    }
  }

  public void spielVerloren() {
    if (!spielLaeuft) {
      return;
    }

    spielLaeuft = false;
    spielVorbei = true;
    spielPausiert = false;
    entfernePausehinweis();
    setzeText("ende1", "Verloren! Ein Hummer hat dich erwischt.", TEXT_ENDE_X, TEXT_ENDE_Y, 26);
    setzeText("ende2", "Druecke R zum Neustart.", TEXT_ENDE_X, TEXT_ENDE_Y + 30, 24);
  }

  private void aktualisiereAnzeige() {
    setzeText("wuermer", "Gefressene Wuermer: " + gefresseneWuermer + " / " + ANZAHL_WUERMER, TEXT_WUERMER_X,
        TEXT_WUERMER_Y, 24);
    setzeText("punkte", "Punkte: " + punkte, TEXT_PUNKTE_X, TEXT_PUNKTE_Y, 24);
  }

  private void zeigeStartmenue() {
    setzeText("start1", "Krabbenjagd", TEXT_START_X, TEXT_START_Y, 34);
    setzeText("start2", "Pfeiltasten: Bewegung", TEXT_START_X, TEXT_START_Y + 35, 24);
    setzeText("start3", "Leertaste: Spiel starten", TEXT_START_X, TEXT_START_Y + 65, 24);
    setzeText("start4", "P: Pause/Fortsetzen", TEXT_START_X, TEXT_START_Y + 95, 24);
  }

  private void entferneStartmenue() {
    entferneText("start1");
    entferneText("start2");
    entferneText("start3");
    entferneText("start4");
  }

  private void zeigePausehinweis() {
    setzeText("pause", "Pausiert - druecke P zum Fortsetzen", TEXT_PAUSE_X, TEXT_PAUSE_Y, 24);
  }

  private void entfernePausehinweis() {
    entferneText("pause");
  }

  private boolean istStarttaste(String taste) {
    return taste.equalsIgnoreCase("space") || taste.equals(" ");
  }

  private void setzeText(String id, String text, int x, int y, int groesse) {
    if (text == null || text.length() == 0) {
      entferneText(id);
      return;
    }

    TextAnzeige textAnzeige = textElemente.get(id);
    if (textAnzeige == null) {
      textAnzeige = new TextAnzeige(text, groesse, TEXT_FARBE, TEXT_KONTUR);
      textElemente.put(id, textAnzeige);
      addObject(textAnzeige, x, y);
      return;
    }

    textAnzeige.aktualisiereText(text, groesse, TEXT_FARBE, TEXT_KONTUR);
    textAnzeige.setLocation(x, y);
  }

  private void entferneText(String id) {
    TextAnzeige textAnzeige = textElemente.remove(id);
    if (textAnzeige != null) {
      removeObject(textAnzeige);
    }
  }

  private void addObjectZufaellig(Actor actor) {
    for (int versuch = 0; versuch < MAX_PLATZIERUNGSVERSUCHE; versuch++) {
      int x = Greenfoot.getRandomNumber(WELT_BREITE - 2 * RAND_ABSTAND) + RAND_ABSTAND;
      int y = Greenfoot.getRandomNumber(WELT_HOEHE - 2 * RAND_ABSTAND) + RAND_ABSTAND;

      if (getObjectsAt(x, y, Actor.class).isEmpty()) {
        addObject(actor, x, y);
        return;
      }
    }

    // Falls kein freier Platz gefunden wird, wird das Objekt trotzdem gesetzt.
    addObject(actor, Greenfoot.getRandomNumber(WELT_BREITE), Greenfoot.getRandomNumber(WELT_HOEHE));
  }
}
