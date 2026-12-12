---
title: "MGLI Lektion 8: Vollständige Induktion"
date: 2026-09-21
published: true
video:
  - https://tube.switch.ch/videos/Axa3UFZYD8
  - https://tube.switch.ch/videos/c587c187
sources:
Woche: "9"
übungs_serie:
schriftliche_notizen: "[[8-vollstaendige-induktion-übungen]]"
folien: "[[8-Induktion.pdf]]"
---

## [[Summenzeichen]]

![[Summenzeichen]]

## Produktzeichen

![[Produktzeichen]]

## Induktionsbeweise

Mit dieser Technik lassen sich Aussagen des Typs
$$
\forall n \in \mathbb{N} \text{ mit } n \ge n_0: A(n)
$$
beweisen.

> [!example]+ Beispiel
> Jeder Geldbetrag von Mindestens 4 Rappen lässt sich allein mit Zwei- und Fünfrappenstücken bezahlen.
>
> Es gilt z.b: $4 = 2 * 2$ oder $17 = 3 * 5 + 2$
>
> Wenn man den Geldbetrag $a$ nur mit Zwei- und Fünfrappenstücken dargestellt

### Vorgehen

1. **<span style='color: var(--custom-word-green, green)'>Induktionsverankerung (Induktionsbasis, Induktionsanfang)</span>**
   - Wir formulieren die zu zeigende Aussage $A(n_0)$ für den <u>kleinsten</u> Wert $n_0$ (oft $n_0 = 0$ oder $n_0 = 1$).
   - Wir zeigen, dass $A(n_0)$ tatsächlich gilt (durch direktes Einsetzen und Nachrechnen).
1. **<span style='color: var(--custom-word-green, green)'>Induktionsschritt</span>**
   - **Induktionsvoraussetzung (IV) / Induktionsannahme (IA):** Wir nehmen an, dass die Aussage $A(n)$ für ein beliebiges, aber festes $n \ge n_0$ gilt.
   - **Induktionsbehauptung (IB):** Wir formulieren, was für $n + 1$ gezeigt werden soll, also $A(n + 1)$.
   - **Beweis des Schritts:** Wir zeigen für ein allgemeines $n \ge n_0$ unter Verwendung der Induktionsannahme $A(n)$, dass auch $A(n + 1)$ gilt (typischerweise durch Umformen von $A(n+1)$, bis man $A(n)$ einsetzen kann).

### Beispiele

#### kleiner Gauss

![[kleiner Gauss]]

#### geometrische Summe

![[geometrische Summe]]

#### Bernoullische Ungleichung

![[Bernoullische Ungleichung]]

#### Weitere Beispiele

![[mgli/lektionen/8-vollstaendige-induktion/8-vollstaendige-induktion-übungen.md#^frame=gxSKlfYw]]

## [[Rekursion]]

```java
int fr(int n) {
	if (n == 1) return 1;
	else return n * fr(n - 1)
}
```

![[8-vollstaendige-induktion 2026-11-13 15.39.28.excalidraw||100%]]

Diese Funktion rechnet das Produkt der erste $n$ Natürlichen Zahlen aus (fakultät)

## Türme von Hanoi

![[Türme von Hanoi]]

## Lernziele

- [ ] Sie können die Laufzeit dieses Algorithmus für kleine Zahlenbeispiele berechnen und informell begründen, wie die Laufzeit für ein allgemeines n bestimmt werden kann.
- [ ] Sie können das [[Summenzeichen]] Σ einsetzen, um [[Summenzeichen|Summen]], in denen die Summanden eine gewisse Regelmässigkeit aufweisen, kompakt darzustellen.
- [ ] Sie kennen die wichtigsten Rechenregeln für das [[Summenzeichen]] und können damit [[Summenzeichen|Summen]] vereinfachen.
- [ ] Sie können das Produktzeichen Π einsetzen, um Produkte, in denen die Faktoren eine gewisse Regelmässigkeit aufweisen, kompakt darzustellen.
- [ ] Sie kennen die wichtigsten Rechenregeln für das Produktzeichen und können damit Produkte vereinfachen.
- [ ] Sie können einfache (verschachtelte) [[Summenzeichen|Summen]] und Produkte berechnen.
- [ ] Sie verstehen, wieso mit der vollständigen Induktion durch die Induktionsverankerung und den Induktionsschritt eine All-Aussage allgemein bewiesen wird.
- [ ] Sie können die vollständige Induktion anwenden, um All-Aussagen zu beweisen.
- [ ] Sie können erklären, wie der Algorithmus für die Türme von Hanoi funktioniert