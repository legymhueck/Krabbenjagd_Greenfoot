import greenfoot.*;

public class TextAnzeige extends Actor {
  public TextAnzeige(String text, int groesse, Color farbe, Color kontur) {
    aktualisiereText(text, groesse, farbe, kontur);
  }

  public void aktualisiereText(String text, int groesse, Color farbe, Color kontur) {
    // Text mit eigener Farbe und Kontur zeichnen.
    GreenfootImage textBild = new GreenfootImage(text, groesse, farbe, new Color(0, 0, 0, 0), kontur);
    setImage(textBild);
  }
}
