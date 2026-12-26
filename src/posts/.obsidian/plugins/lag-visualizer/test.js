import { test } from 'node:test'
import assert from 'node:assert/strict'
import { readFileSync } from 'node:fs'

// Obsidian lädt main.js als CommonJS, das Repo ist aber "type": "module".
const mod = { exports: {} }
new Function('require', 'module', readFileSync(new URL('./main.js', import.meta.url), 'utf8'))(
	() => ({ Plugin: class {} }),
	mod
)
const { matrices, toFracs, parseGauss, gauss, conclusion, product, det, sarrus, laplace, map2d, tween, scene, rat } =
	mod.exports.core

const M = (s) => toFracs(matrices([s]).A)
const str = (A) => A.map((r) => r.join(' ')).join('; ')
const run = (s, reduced) => {
	const { cells, n } = parseGauss(s.split('\n'))
	return gauss(toFracs(cells), n, reduced)
}
const fazit = (s) => {
	const { cells, n } = parseGauss([s])
	return conclusion(toFracs(cells), n).join('\n')
}
const last = (a) => a[a.length - 1]
const near = (a, b) => a.forEach((x, i) => assert.ok(Math.abs(x - b[i]) < 1e-9, `${a} statt ${b}`))

test('Matrizen lesen: mehrzeilig, Strichpunkt, Brüche, LaTeX', () => {
	assert.equal(str(toFracs(matrices(['A =', '1 2', '3 4']).A)), '1 2; 3 4')
	assert.equal(str(M('0.5, -6/4; −1 2')), '1/2 -3/2; -1 2')
	assert.equal(str(M('\\begin{pmatrix} 1 & 2 \\\\ 3 & 4 \\end{pmatrix}')), '1 2; 3 4')
	const { A, B } = matrices(['A = 1 2', 'B = 3; 4'])
	assert.deepEqual([A, B], [[['1', '2']], [['3'], ['4']]])
})

test('Matrizen: verständliche Fehler', () => {
	assert.throws(() => M('1 k; 2 3'), /«k» ist keine Zahl/)
	assert.throws(() => M('1/0'), /Division durch 0/)
	assert.throws(() => M('1 2; 3'), /gleich viele/)
	assert.throws(() => parseGauss([]), /Matrix/)
	assert.throws(() => parseGauss(['1 2 | 3', '4 5 6']), /«\|»/)
	assert.throws(() => parseGauss(['| 3']), /«\|»/)
})

test('Gauss: Stufenform, Zeilentausch, reduziert', () => {
	assert.equal(str(last(run('2 1 | 5\n1 -1 | 1')).M), '2 1 5; 0 -3/2 -3/2')
	const s = run('0 1\n1 0')
	assert.equal(s[1].text, 'Z1 ↔ Z2')
	assert.equal(str(last(run('2 1 | 5\n1 -1 | 1', true)).M), '1 0 2; 0 1 1')
	assert.equal(run('1 2\n-3 1')[1].text, 'Z2 → Z2 + 3·Z1')
})

test('Gauss: Fazit', () => {
	assert.match(fazit('2 1 | 5; 1 -1 | 1'), /genau eine Lösung[^]*x1 = 2, x2 = 1/)
	assert.match(fazit('1 1 | 1; 1 1 | 2'), /keine Lösung/)
	assert.match(fazit('1 2 -1 | 3; 2 4 -2 | 6'), /unendlich viele[^]*x1 = 3 − 2·t1 \+ t2, x2 = t1, x3 = t2/)
	assert.match(fazit('0 0 | 0'), /unendlich viele/)
	assert.match(fazit('1 2; 2 4'), /Rang\(A\) = 1/)
	assert.match(fazit('1 0; 0 1'), /Rang\(A\) = 2/)
	assert.match(fazit('1 0 | 4; 0 1 | 5'), /genau eine Lösung[^]*x1 = 4, x2 = 5/)
	assert.match(fazit('1 2 | 1 0; 3 4 | 0 1'), /A⁻¹ = \(-2 1; 3\/2 -1\/2\)/)
	assert.match(fazit('1 2 | 1 0; 2 4 | 0 1'), /nicht invertierbar/)
})

test('Matrixprodukt', () => {
	assert.equal(str(product(M('1 2 3; 4 5 6'), M('7 8; 9 10; 11 12'))), '58 64; 139 154')
	assert.throws(() => product(M('1 2'), M('1 2')), /nicht definiert/)
})

test('Determinante: alle Verfahren stimmen überein', () => {
	for (const [s, d] of [['1 2 3; 0 4 5; 1 0 6', '22'], ['0 1; 1 0', '-1'], ['1 2; 2 4', '0'], ['2 0 1 3; 1 1 0 2; 0 5 1 1; 4 0 0 1', '-41']]) {
		const A = M(s)
		assert.equal(String(det(A)), d)
		if (A.length < 4) assert.equal(String(sarrus(A).reduce((x, t) => x.add(t.value), A[0][0].sub(A[0][0]))), d)
		A.forEach((_, k) => {
			for (const byRow of [true, false])
				assert.equal(String(laplace(A, byRow, k).reduce((x, t) => x.add(t.value), A[0][0].sub(A[0][0]))), d)
		})
	}
})

test('2D-Abbildungen', () => {
	near(map2d(['drehung 90']).A.flat(), [0, -1, 1, 0])
	near(map2d(['spiegelung 0']).A.flat(), [1, 0, 0, -1])
	near(map2d(['projektion 45']).A.flat(), [0.5, 0.5, 0.5, 0.5])
	near(map2d(['A = 1 2; 3 4', 'v = 5 6']).v, [5, 6])
	assert.throws(() => map2d(['1 2 3; 4 5 6']), /2 × 2/)
	assert.throws(() => map2d(['1 0; 0 1', 'v = 1 2 3']), /zwei Zahlen/)
	near(tween([[-1, 0], [0, -1]], 0.5).flat(), [0, -1, 1, 0])
	near(tween([[1, 0], [0, -1]], 1).flat(), [1, 0, 0, -1])
	near(tween([[1, 2], [3, 9]], 0).flat(), [1, 0, 0, 1])
})

test('3D: Objekte und Ergebnisse', () => {
	const r = (s) => last(scene(s.split('\n')))
	const E = 'E: x + 2y - z = 4\nP = (1, 2, 3)\n'
	near(r(E + 'lot P E').to, [4 / 3, 8 / 3, 8 / 3])
	assert.match(r(E + 'lot P E').text, /\(4\/3, 8\/3, 8\/3\)[^]*√\(2\/3\) ≈ 0.816/)
	near(r('a = (1,0,0)\nb = (0,1,0)\nkreuz a b').v, [0, 0, 1])
	assert.match(r('a = (1,0,0)\nb = (0,2,0)\nc = (1,1,-3)\nspat a b c').text, /Spatprodukt = -6, Volumen = 6/)
	assert.match(r('g: (0,0,0) + t(1,0,0)\nh: (0,0,2) + s(0,1,0)\nabstand g h').text, /= 2$/)
	assert.match(r('g: (0,0,0) + t(1,0,0)\nh: (0,3,4) + s(2,0,0)\nabstand g h').text, /= 5$/)
	const s = r('E: x = 1\nF: y = 2\nschnitt E F')
	near(s.p, [1, 2, 0]), near(s.u, [0, 0, 1])
	near(r('A = (1,0,0)\nB = (0,1,0)\nC = (0,0,1)\nE = ebene A B C').n, [1, 1, 1])
	near(r('E: (0,0,1) + s(1,0,0) + t(0,1,0)').n, [0, 0, 1])
	near(r('E: 2x = 3 - 1/2 y').n, [2, 0.5, 0])
})

test('3D: Fehler betreffen nur die eigene Zeile', () => {
	const errs = scene(['P = (1,2,3)', 'lot P E', 'E: 0x = 1', 'Q = (1,2)', 'g: (1,1,1) + t(0,0,0)', 'quatsch', 'P = (0,0,0)', 'E: x = 1', 'F: x = 2', 'schnitt E F']).map((o) => o.error)
	;[undefined, /«E» ist nicht definiert/, /Normalenvektor/, /drei Zahlen/, /Nullvektor/, /nicht verstanden/, /schon vergeben/, undefined, undefined, /schneiden sich nicht/].forEach((e, i) =>
		e ? assert.match(errs[i], e) : assert.equal(errs[i], undefined)
	)
})

test('Zahlen formatieren', () => {
	assert.deepEqual([0.5, -1 / 3, 2, -1e-15, Math.PI].map(rat), ['1/2', '-1/3', '2', '0', '3.142'])
})
