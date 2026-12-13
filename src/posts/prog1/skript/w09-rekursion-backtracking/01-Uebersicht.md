# [Woche 9: Rekursion](https://prog1.pages.fhnw.ch/2026hs/docs/w09-rekursion-backtracking/)

[**](index.pdf)

Rekursion ist ein grundlegendes Konzept der Informatik und Mathematik, bei dem ein Problem gelöst wird, indem es in kleinere, einfachere Teilprobleme derselben Art zerlegt wird. Ein rekursiver Vorgang zeichnet sich dadurch aus, dass eine Funktion sich selbst aufruft, um eine Teilaufgabe zu bearbeiten.

Was Rekursionen sind, wie man diese anwendet und welche Algorithmen sich damit elegant lösen lassen, schauen wir diese Woche an.

## Lernziele

Nachdem Du das [Lernprogramm](lernprogramm.html), die [Basisaufgaben](basisaufgaben.html) und die [Vertiefungsaufgaben](vertiefungsaufgaben.html) dieser Woche bearbeitet hast, solltest Du …​

  - …​ verstehen, dass Methoden "sich selbst aufrufen" können und was dabei mit lokalen Variablen passiert.

  - …​ wissen, dass eine Rekursion nicht nur bei fehlendem Basisfall mit einem *Stack Overflow* abbricht, sondern auch bei sehr grosser Rekursionstiefe, und für konkrete Programme einschätzen können, ob das realistischerweise droht.

  - …​ das Zusammenspiel der wesentlichen Aspekte eines rekursiven Programms (Basisfall mit Ende-Kriterium, Fortschritt durch Verkleinerung der zu lösenden Aufgabe, Startwerte mit Fassadenmethode) verstehen und darauf achten, dass jeweils alle davon programmiert sind.

  - …​ wichtige Anwendungsgebiete rekursiver Programmierung kennen, wie *Divide and Conquer*, *Backtracking-Algorithmen* sowie *Branch-and-Bound* und diese Lösungsstrategien in bestehenden Programmen erkennen sowie selbst situationsgerecht einsetzen.

  - …​ das *Rucksack-Problem* und den Lösungsansatz mit *Pruning* erläutern können.

## Plan für den Gruppenanlass

1.  Quiz zum Inhalt des Lernprogramms und Restklärungen

2.  Gemeinsame Diskussion von Lösungsansätzen zur [Vertiefungsaufgabe "Türme von Hanoi"](vertiefungsaufgaben.html#_türme_von_hanoi)

3.  Individuelles Arbeiten an [Basisaufgaben](basisaufgaben.html) und [Vertiefungsaufgaben](vertiefungsaufgaben.html)

4.  Kick-Off zur [Vertiefungsaufgabe "Sudoku"](vertiefungsaufgaben.html#_sudoku)

## Zusätzliches Material

[Java-Projekt *Recursion* auf GitLab](https://classrooms.autofeedback.apps.hsi.fhnw.ch/assignments/36345c19-2d93-469b-9bfa-8d1bee44d6f2/accept)
