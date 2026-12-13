# [Woche 5: Asymptotische Komplexität & O-Notation](https://prog1.pages.fhnw.ch/2026hs/docs/w05-o-notation/)

[**](index.pdf)

Welche allgemeingültigen Aussagen kann man über die Laufzeit eines Programms machen, ohne die genauen Rahmenbedingungen kennen zu müssen? Wie kann man die Leistungsfähigkeit von Algorithmen einschätzen und ggf. vergleichen? Woran lässt sich erkennen, welche Probleme zu gross sind, um sie mit einem vorhandenen Lösungsansatz noch bearbeiten zu können?

Diese und ähnliche Fragen — auch der Bedarf an Speicher oder anderen Ressourcen kann wichtig sein — lassen sich in zwei Schritten beantworten:

1.  Modelliere den infragestehenden Aspekt durch eine mathematische Funktion.

2.  Klassifiziere das so erhaltene Modell gemäss der asymptotischen Komplexität, die sich mit der O-Notation ausdrücken lässt.

Aus der asymptotische Komplexitätsklasse, die beschreibt, wie sich ein Lösungsverfahren bei zunehmender Problemgrösse entwickelt, kann man charakteristische Eigenschaften ableiten und Fragen beantworten, wie: Wie viel mehr Daten können in der gleichen Zeit verarbeitet werden, wenn ein doppelt so schneller Computer verwendet wird?

## Lernziele

Nachdem Du das [Lernprogramm](lernprogramm.html), die [Basisaufgaben](basisaufgaben.html) und die [Vertiefungsaufgaben](vertiefungsaufgaben.html) dieser Woche bearbeitet hast, solltest Du …​

  - …​ das Konzept der *asymptotischen Komplexitätsklassen* verstehen und die Angaben solcher Klassen z. B. in der Dokumentation von Operationen in Bibliotheken korrekt interpretieren können.

  - …​ die häufigsten in der Informatik anzutreffenden Komplexitätsklassen kennen und wissen, in welchem Verhältnis sie zueinander stehen.

  - …​ die wichtigsten Rechenregeln, die helfen, die asymptotische Komplexitätsklasse einer Funktion zu ermitteln, kennen und anwenden.

  - …​ für einfache eigene Programme die asymptotische Komplexität von Laufzeit und Speicheraufwand angeben.

  - …​ die asymptotische Komplexitätsklasse der Laufzeit von Programmen, die aus mehreren ineinander geschachtelten Schleifen bestehen, systematisch berechnen.

  - …​ situativ sinnvoll zwischen *Best-Case*, *Average-Case* und *Worst-Case*-Szenarien unterscheiden und relevante Anwendungsfälle kennen.

## Plan für den Gruppenanlass

1.  Quiz zum Inhalt des Lernprogramms und Restklärungen

2.  Individuelles Arbeiten an [Basisaufgaben](basisaufgaben.html) und [Vertiefungsaufgaben](vertiefungsaufgaben.html)

3.  Gemeinsame Diskussion der Aufgabe [Vertiefungsaufgabe 2 "Laufzeitanalyse InsertionSort"](vertiefungsaufgaben.html#insertionsort_analysis)

## Zusätzliches Material

[Java-Projekt *Asymptotic-Complexity-and-O-Notation* auf GitLab](https://classrooms.autofeedback.apps.hsi.fhnw.ch/assignments/eee1a9dd-7621-46e5-9030-f995dcf4e96e/accept)
