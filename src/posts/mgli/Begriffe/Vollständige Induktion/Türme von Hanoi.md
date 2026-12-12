Bewege $n$ Scheiben von 1 nach 3, so dass nie eine grössere auf einer kleineren Scheibe liegt und immer nur eine Scheibe auf einmal bewegt wird.

![[Türme von Hanoi 2026-11-13 15.52.40.excalidraw]]
Es ist leicht, eine Scheibe gemäss obigen Regeln zu bewegen.

Und wenn man $n$ Scheiben gemäss obigen Regeln bewegen kann, dann kann man auch eine weitere Scheibe gemäss obigen Regeln bewegen:
- Bewege die oberen $n$  Scheiben von 1 nach 2..
	- Bewege die unterste Scheibe von 1 nach 3.
- Bewege die $n$ Scheiben von 2 nach 3.

```java
public void hanoi(int a, int b, int c, int n) {
	if (n==1) System.out.println(a + " --> " + c);
	else {
		hanoi(a,c,b, n-1);
		System.out.println(a + " --> " + c);
		hanoi(b,a,c,n-1);
	}
}
```

So können wir nun zb. `hanoi(1,2,3,3)` für vier Scheiben ausführen unterhalten dann die Richtigen Anweisungen dazu.

```
1 --> 3
1 --> 2
3 --> 2
1 --> 3
2 --> 1
2 --> 3
1 --> 3
```