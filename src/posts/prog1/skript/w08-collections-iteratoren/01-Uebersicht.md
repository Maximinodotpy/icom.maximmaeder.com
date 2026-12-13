# [Woche 8: Collections und Iteratoren](https://prog1.pages.fhnw.ch/2026hs/docs/w08-collections-iteratoren/)

[**](index.pdf)

Wenn ein Programm etwas mit allen Elementen in einem Array oder in einer `ArrayList` tun soll, kann es über die Indexwerte alle Elemente einzeln erhalten. Nicht alle Sammlungsobjekte bieten aber diese Möglichkeit an. Ein `HashSet` beispielsweise kennt keine Indizierung.

Für solche Anwendungsfälle gibt es in allen Sammlungsklassen *Iteratoren*. Die kannst Du je nach Bedarf direkt benutzen oder indirekt mit einer *for-each-Anweisung*.

## Lernziele

Nachdem Du das [Lernprogramm](lernprogramm.html), die [Basisaufgaben](basisaufgaben.html) und die [Vertiefungsaufgaben](vertiefungsaufgaben.html) dieser Woche bearbeitet hast, solltest Du …​

  - …​ die `toArray`-Methode von Sammlungs-Klassen kennen und situationsgerecht benutzen.

  - …​ das Konzept von *Iteratoren* und dessen Umsetzung in Java verstehen und nutzen, sowie Programme analysieren können, die das tun.

  - …​ die *for-each*-Form der `for`-Anweisung in Java situationsgerecht einsetzen.

  - …​ verstehen, wie *for-each*-Anweisungen basierend auf *Iteratoren* arbeiten und so Fallstricke vermeiden.

  - …​ die Datenstruktur `LinkedList` zusammen mit der asymptotischen Laufzeitkomplexität ihrer wichtigsten Operationen kennen.

  - …​ zwischen verschiedenen *Listen*- und *Mengen*-Datentypen mit geeigneten Kriterien begründet auswählen bzw. eine von anderen getroffene Wahl kritisch hinterfragen.

## Plan für den Gruppenanlass

1.  Quiz zum Inhalt des Lernprogramms und Restklärungen

2.  Individuelles Arbeiten an [Basisaufgaben](basisaufgaben.html) und [Vertiefungsaufgaben](vertiefungsaufgaben.html)

3.  Gemeinsame Diskussion von Lösungsansätzen zur [Vertiefungsaufgabe "Text-Analyse"](vertiefungsaufgaben.html#text-analysis)

## Zusätzliches Material

[Java-Projekt *Collections* auf GitLab](https://classrooms.autofeedback.apps.hsi.fhnw.ch/assignments/63e8bf94-054b-442b-817e-e3725a1c617c/accept)
