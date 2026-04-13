import greenfoot.*;

/**
 * Aufgabe:
 * 1. Die Krabbe soll sich mit den Pfeiltasten („up“, „down“, „left“ „right“)
 * in die entsprechende Richtung bewegen.
 * 2. Berührt die Krabbe einen Wurm, frisst sie diesen.
 * 3. Für jeden gefressenen Wurm erhält die Krabbe 10 Punkte.
 * 4. Hat die Krabbe alle 10 Würmer gefressen, ist das Spiel gewonnen und
 * stoppt.
 * 5. Die gefressenen Würmer sollen auf dem Bildschirm angezeigt werden.
 * private int gefresseneWuermer;
 */

public class Krabbe extends Actor {
  private static final int SCHRITTWEITE = 5;
  private final GreenfootImage objektKrabbeBild1 = new GreenfootImage("crab1.png");
  private final GreenfootImage objektKrabbeBild2 = new GreenfootImage("crab2.png");
  private boolean tastendruck = false;

  // Initialisierung der Krabbe
  public Krabbe() {
    setImage(objektKrabbeBild1);
  }

  public void act() {
    if (!getKrabbenWelt().isSpielLaeuft()) {
      return;
    }

    kontrolleTastendruck();

    if (tastendruck == true) {
      if (getImage() == objektKrabbeBild1) {
        setImage(objektKrabbeBild2);
        sucheNachWurm();
      } else {
        setImage(objektKrabbeBild1);
        sucheNachWurm();
      }
    }
  }

  // Ueberpruefe, ob eine Taste zur Steuerung der Krabbe gedrueckt wurde.
  public void kontrolleTastendruck() {
    tastendruck = false;
    if (Greenfoot.isKeyDown("right")) {
      setLocation(getX() + SCHRITTWEITE, getY());
      tastendruck = true;
    } else if (Greenfoot.isKeyDown("left")) {
      setLocation(getX() - SCHRITTWEITE, getY());
      tastendruck = true;
    } else if (Greenfoot.isKeyDown("up")) {
      setLocation(getX(), getY() - SCHRITTWEITE);
      tastendruck = true;
    } else if (Greenfoot.isKeyDown("down")) {
      setLocation(getX(), getY() + SCHRITTWEITE);
      tastendruck = true;
    }

  }

  /**
   * Kontrolle, ob ein Wurm beruehrt wurde.
   * Bei Beruehrung: fressen.
   * Wurden 10 Wuermer gefressen, endet das Spiel.
   */
  public void sucheNachWurm() {
    if (isTouching(Wurm.class)) {
      removeTouching(Wurm.class);
      getKrabbenWelt().wurmGefressen();
    }
  }

  private KrabbenWelt getKrabbenWelt() {
    return (KrabbenWelt) getWorld();
  }
}