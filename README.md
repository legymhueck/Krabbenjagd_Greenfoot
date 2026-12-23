# Krabbenjagd (Greenfoot)

Dieses Projekt ist ein kleines Greenfoot-Spiel: Du steuerst eine Krabbe ueber ein Sandfeld, sammelst Wuermer und weichst gleichzeitig Hummern aus.

## Spielidee

- Ziel: Alle Wuermer fressen, ohne von einem Hummer erwischt zu werden.
- Punkte: Jeder gefressene Wurm bringt 10 Punkte.
- Sieg: Sobald alle 10 Wuermer gefressen sind, ist das Spiel gewonnen.
- Niederlage: Beruehrt ein Hummer die Krabbe, ist das Spiel verloren.

## Steuerung

- Pfeiltasten: Bewegung der Krabbe (rechts, links, oben, unten)
- Leertaste: Spiel starten
- P: Pause ein/aus
- R: Nach Spielende neu starten

## Spiellogik (kurz erklaert)

### Welt und Startzustand

Beim Erzeugen der Welt werden folgende Objekte platziert:

- 1 Krabbe (Start in der Mitte)
- 10 Wuermer (zufaellig verteilt)
- 3 Hummer (zufaellig verteilt)

Zusatzregeln der Welt:

- Das Spiel startet nicht sofort, sondern zeigt zuerst ein Startmenue.
- Erst mit der Leertaste wird das Spiel aktiv.
- In der Pause bewegen sich weder Krabbe noch Hummer.

### Krabbe

- Die Krabbe reagiert auf Pfeiltasten und bewegt sich pro Eingabe um eine feste Schrittweite.
- Bei Bewegung wechselt das Krabbenbild (kleine Laufanimation).
- Beruehrt die Krabbe einen Wurm, wird der Wurm entfernt und als gefressen gezaehlt.

### Wuermer

- Wuermer sind unbewegliche Sammelobjekte.
- Jeder gefressene Wurm erhoeht den Punktestand um 10.

### Hummer

- Hummer bewegen sich staendig ueber das Feld.
- Am Rand drehen sie sich, damit sie nicht am Bildschirmrand haengen bleiben.
- Zusaetzlich drehen sie sich mit 10% Wahrscheinlichkeit zufaellig um 40 Grad nach links oder rechts.
- Beruehrt ein Hummer die Krabbe, wird die Krabbe entfernt und das Spiel endet mit Niederlage.

### Anzeige und Spielzustaende

Es werden waehrend des Spiels Texte eingeblendet:

- Gefressene Wuermer (z. B. 3 / 10)
- Punkte
- Start-Hinweise
- Pause-Hinweis
- Endmeldung (Gewonnen/Verloren) mit Neustart-Hinweis

## Starten des Projekts

1. Projekt in Greenfoot oeffnen.
2. Die Welt KrabbenWelt auswaehlen (falls nicht bereits aktiv).
3. Simulation mit "Run" starten und mit Leertaste beginnen.

## Dateien (Ueberblick)

- KrabbenWelt.java: Weltverwaltung, UI-Texte, Start/Pause/Ende, Punkte
- Krabbe.java: Spielerfigur und Wurm-Sammellogik
- Hummer.java: Gegnerbewegung und Verlustbedingung
- Wurm.java: Sammelobjekt
- TextAnzeige.java: Darstellung von Texten als Actor

## Lizenz

Die originalen Java-Quelldateien von MicLeh sind unter MIT lizenziert
(siehe [LICENSE-CODE](LICENSE-CODE)). Bilder, Sounds und Drittanbieter-Assets
sind davon ausgeschlossen und behalten ihre jeweiligen Rechte.
