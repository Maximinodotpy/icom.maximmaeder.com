# [Woche 6: Listen, Sets & Maps](https://prog1.pages.fhnw.ch/2026hs/docs/w06-listen-sets-maps/)

[**](index.pdf)

## Motivation

Es werden immer wieder Objekte gebraucht, die eine *Ansammlung* mehrerer einzelner Objekte darstellen bzw. eine Anzahl anderer Objekte *enthalten* können. Bei verschiedenen objektorientierten Entwürfen haben wir *Arrays* verwendet, wenn ein Objekt auf mehrere andere Objekte verweisen sollte.

*Arrays* sind sehr hardwarenahe Datenstrukturen und die darauf möglichen Operationen selbst sind sehr schnell. Sie sind aber auch eher elementar. Sobald die Datenverwaltung etwas anspruchsvoller wird und beispielsweise Elemente dazukommen oder entfernt werden müssen, musst Du Dir leistungsfähigere Operationen selbst programmieren.

Alle Programmiersprachen bieten daher auf irgendeine Art Datenstrukturen auf höherem Abstraktionsniveau an. *Listen* sind im Wesentlichen eine komfortabler zu benutzende Variante von Arrays, *Mengen* und *Maps* bieten hingegen schnelle Operationen, falls Du auf Dinge wie eine definierte Reihenfolge von Elementen oder nummerierte Plätze verzichten kannst.

## Lernziele

Nachdem Du das [Lernprogramm](lernprogramm.html), die [Basisaufgaben](basisaufgaben.html) und die [Vertiefungsaufgaben](vertiefungsaufgaben.html) dieser Woche bearbeitet hast, solltest Du …​

  - …​ die Unterschiede und Gemeinsamkeiten der Datenstrukturen *Array* und *ArrayList* verstehen und erklären können.

  - …​ die Notwendigkeit und die Funktionsweise der Wrapper-Klassen für elementare Datentypen in Java verstehen und erklären können.

  - …​ die spezifischen Eigenschaften der Datenstrukturen für *Listen* und für *Mengen* kennen, insbesondere die jeweils für diese Datenstrukturen definierten Operationen.

  - …​ die asymptotische Komplexität der Laufzeit der Operationen auf *ArrayList* kennen und begründen können und die der Operationen auf *HashSet* kennen.

  - …​ die spezifischen Eigenschaften, Operationen und deren asymptotischer Laufzeitkomplexität der Datenstruktur *HashMap* kennen.

  - …​ im Kontext konkreter Aufgaben zwischen *Array*, *ArrayList*, *HashSet* und *HashMap* begründet auswählen und die entsprechenden Datenstrukturen situationsgerecht einsetzen sowie in vorhandenen Programmen den Einsatz dieser Datenstrukturen kritisch beurteilen.

## Plan für den Gruppenanlass

1.  Quiz zum Inhalt des Lernprogramms und Restklärungen

2.  Kurze Rekapitulation zur [Vertiefungsaufgabe *The Wolf of While Street* in Woche 5](../w05-o-notation/vertiefungsaufgaben.html#wolf_of_while_street)

3.  Individuelles Arbeiten an [Basisaufgaben](basisaufgaben.html) und [Vertiefungsaufgaben](vertiefungsaufgaben.html)

4.  Gemeinsame Diskussion von Lösungsansätzen zur [Vertiefungsaufgabe "Sieb des Eratosthenes"](vertiefungsaufgaben.html#sieb_des_eratosthenes)

## Zusätzliches Material

[Java Project *Lists-Sets-Maps* auf GitLab](https://classrooms.autofeedback.apps.hsi.fhnw.ch/assignments/d4c09d20-70c7-4850-bf5f-e113b08aa153/accept)
