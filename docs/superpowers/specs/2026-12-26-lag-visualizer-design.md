# LAG Visualizer: Entwurf und Plan

**Ziel:** Interaktive Grafiken zur linearen Algebra direkt in den Obsidian-Notizen, zum Verstehen und für die Prüfungsvorbereitung.

## Ansätze
- **Eigenes Plugin (gewählt):** in den Notizen, offline, passt zum Theme. Der Code muss selbst gepflegt werden.
- Desmos/GeoGebra: kein eigener Code, aber Gauss-Schritte und Falk-Schema passen schlecht hinein.
- Separate HTML-Seite: schnell gebaut, aber losgelöst von den Notizen.

## Rahmen
- Codeblock `lag`, erste Zeile ist der Typ: `gauss`, `falk`, `abbildung`, `3d`, `det`.
- Gauss, Falk und Determinante rechnen mit exakten Brüchen.
- Werte sind in der Grafik änderbar, die Notiz bleibt unverändert.
- Fehler erscheinen als verständliche Meldung im Block.
- Läuft auch auf dem Handy: reines JavaScript und SVG, keine Abhängigkeiten, kein Build.
- Nicht dabei: Darstellung auf der Website, Parameter wie `k` in Matrizen.

## Dateien (`src/posts/.obsidian/plugins/lag-visualizer/`)
- `main.js`: Rechenkern (als `core` exportiert), Ansichten, Plugin-Klasse
- `styles.css`, `manifest.json`
- `test.js`: Tests des Rechenkerns, `node --test test.js`

## Reihenfolge
1. Rechenkern mit Tests
2. Gauss-Stepper, Falk-Schema
3. 2D-Abbildung, 3D-Szene
4. Determinante
5. Prüfung im Browser (Desktop, 375px, Fehlerfälle), Beispielnotiz, Installation
