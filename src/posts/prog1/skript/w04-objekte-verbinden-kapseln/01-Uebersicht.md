# [Woche 4: Objekte verbinden & kapseln](https://prog1.pages.fhnw.ch/2026hs/docs/w04-objekte-verbinden-kapseln/)

[**](index.pdf)

Diese Woche lernst Du, Objekte zu grösseren Strukturen zu verbinden. Das ist eine mächtige Technik, aber sie kann schnell zu komplexen Programmen führen. Um diese Komplexität zu beherrschen, wendest Du das bekannte Konzept von Invarianten an, aber dieses Mal auf Daten statt auf Schleifen. Indem Du Deine Objekte *kapselst*, das heisst Verhaltens- und Zugriffsregeln definierst, kannst Du Invarianten unmissverständlich im Klassen-Code ausdrücken, und Objekte zuversichtlich kombinieren.

## Lernziele

Nachdem Du das [Lernprogramm](lernprogramm.html), die [Basisaufgaben](basisaufgaben.html) und die [Vertiefungsaufgaben](vertiefungsaufgaben.html) dieser Woche bearbeitet hast, solltest Du …​

  - …​ ein Programm, dass mehrere verknüpfte Objekte verschiedener Klassen erzeugt, lesen und die entstandenen Objekte samt ihren Verknüpfungen in einem Objektdiagramm zeichnen können.

  - …​ das Verhalten eines Programms, das auf verknüpften Objekten arbeitet, mithilfe eines Objektdiagramms nachvollziehen und die erzeugten Resultate angeben können.

  - …​ ein Programm in Java notieren können, das in einem Objektdiagramm dargestellte Objekte und deren Verknüpfung im Speicher erzeugt.

  - …​ selbst zu einfachen konkreten Aufgaben objektorientierte Entwürfe machen und Entwürfe anderer analysieren können.

  - …​ verstehen, was der Begriff *Komposition* speziell im Zusammenhang mit verknüpften Objekten meint und Komposition situationsgerecht in eigenen Entwürfen einsetzen.

  - …​ verstehen, was der Begriff *Aliasing* meint und zu welchen Problemen Aliasing führen kann, sowie Programme auf negative Effekte von Aliasing überprüfen und *Defensive Copying* oder *Immutability* als Strategien zur Vermeidung situationsgerecht anwenden.

  - …​ *Klasseninvarianten*, *Pre-* und *Postconditions* nutzen, um über das Verhalten von Objekten und mögliche Fehlerquellen zu argumentieren, sowie Fehlerquellen zu reduzieren.

  - …​ Datenkapselung als Mittel nutzen, um Klasseninvarianten durchzusetzen bzw. zu schützen und dabei die in Java wichtigen Sichtbarkeitsmodifikatoren `private` und `public` verwenden.

  - …​ wo vorteilhaft Objekte als unveränderlich entwerfen und programmieren.

  - …​ Grundzüge der Dokumentation mit *Javadoc* kennen, die Dokumentation von Bibliotheken nutzen und wo sinnvoll Deine eigenen Programme dokumentieren.

## Plan für den Gruppenanlass

1.  Quiz zum Inhalt des Lernprogramms und Restklärungen

2.  Individuelles Arbeiten an [Basisaufgaben](basisaufgaben.html) und [Vertiefungsaufgaben](vertiefungsaufgaben.html)

3.  Gemeinsame Diskussion von Lösungsansätzen zu Teilen der [Vertiefungsaufgabe 1 "Smart Home"](vertiefungsaufgaben.html#_smart_home)

## Zusätzliches Material

[Java-Projekt *Linking and Encapsulation* auf GitLab](https://classrooms.autofeedback.apps.hsi.fhnw.ch/assignments/c3274689-a16d-4c6b-bc46-10caba6cd73e/accept)
