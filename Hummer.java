import greenfoot.*;

/**
 * Aufgabe:
 * 6. Die roten Hummer sollen sich über das Feld bewegen.
 * Sie drehen sich mit einer 10%igen Wahrscheinlichkeit um 40 Grad nach links
 * und rechts.
 * 7. Berührt ein Hummer die Krabbe, endet das Spiel.
 */
public class Hummer extends Actor {
  private static final int GESCHWINDIGKEIT = 5;
  private static final int RAND_DREHUNG = 17;
  private static final int ZUFALLS_CHANCE_PROZENT = 10;
  private static final int ZUFALLS_DREHUNG = 40;

  /**
   * Bewegen und nach Krabben Ausschau halten.
   */
  public void act() {
    if (!getKrabbenWelt().isSpielLaeuft()) {
      return;
    }

    move(GESCHWINDIGKEIT);
    turnAtEdge();
    zufaelligeDrehung();
    lookForCrab();
  }

  public void turnAtEdge() {
    if (isAtEdge()) {
      turn(RAND_DREHUNG);
    }
  }

  /**
   * In 10% der Faelle um 40 Grad nach links und rechts drehen
   */
  public void zufaelligeDrehung() {
    if (Greenfoot.getRandomNumber(100) < ZUFALLS_CHANCE_PROZENT) {
      if (Greenfoot.getRandomNumber(2) == 0) {
        turn(-ZUFALLS_DREHUNG);
      } else {
        turn(ZUFALLS_DREHUNG);
      }
    }
  }

  /**
   * Bei Beruehrung die Krabbe fressen und das Spiel stoppen.
   */
  public void lookForCrab() {
    if (isTouching(Krabbe.class)) {
      removeTouching(Krabbe.class);
      Greenfoot.playSound("au.wav");
      getKrabbenWelt().spielVerloren();
    }
  }

  private KrabbenWelt getKrabbenWelt() {
    return (KrabbenWelt) getWorld();
  }
}
