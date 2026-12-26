const { Plugin } = require('obsidian')

/* ---------- Brüche und Matrizen ---------- */

const gcd = (a, b) => (b ? gcd(b, a % b) : a < 0n ? -a : a)

class Frac {
	constructor(n, d = 1n) {
		const g = gcd(n, d) * (d < 0n ? -1n : 1n)
		this.n = n / g
		this.d = d / g
	}
	static parse(s) {
		const m = /^([+-]?)(\d+)(?:\.(\d+))?(?:\/(\d+))?$/.exec(s.trim().replace('−', '-'))
		if (!m) throw Error(s.trim() ? `«${s.trim()}» ist keine Zahl.` : 'Ein Feld ist leer.')
		const [, sign, int, dec = '', den = '1'] = m
		if (!BigInt(den)) throw Error(`«${s}»: Division durch 0.`)
		return new Frac(BigInt(sign + int + dec), 10n ** BigInt(dec.length) * BigInt(den))
	}
	add(o) { return new Frac(this.n * o.d + o.n * this.d, this.d * o.d) }
	sub(o) { return this.add(o.neg()) }
	mul(o) { return new Frac(this.n * o.n, this.d * o.d) }
	div(o) { return new Frac(this.n * o.d, this.d * o.n) }
	neg() { return new Frac(-this.n, this.d) }
	get zero() { return this.n === 0n }
	get one() { return this.n === this.d }
	toString() { return this.d === 1n ? `${this.n}` : `${this.n}/${this.d}` }
}
const ZERO = new Frac(0n)
const ONE = new Frac(1n)
const total = (list) => list.reduce((a, b) => a.add(b), ZERO)
const paren = (f) => (f.n < 0n || f.d !== 1n ? `(${f})` : `${f}`)

// Erlaubt «A = 1 2; 3 4», Zeilen untereinander und eingefügte LaTeX-Matrizen.
function matrices(lines) {
	const out = {}
	let name = 'A'
	const text = lines
		.join('\n')
		.replace(/\\(begin|end)\{\w+\}(\{[^}]*\})?|\$/g, ' ')
		.replace(/\\\\/g, ';')
		.replace(/&/g, ' ')
	for (let line of text.split('\n')) {
		const m = /^\s*([A-Za-z]\w*)\s*[=:](.*)$/.exec(line)
		if (m) [, name, line] = m
		for (const row of line.split(';'))
			if (row.trim()) (out[name] ??= []).push(row.replace('|', ' | ').trim().split(/[\s,]+/))
	}
	return out
}

function checkRows(cells) {
	if (!cells?.length) throw Error('Es fehlt eine Matrix, zum Beispiel «A = 1 2; 3 4».')
	if (cells.some((r) => r.length !== cells[0].length))
		throw Error('Alle Zeilen brauchen gleich viele Einträge.')
	return cells
}
const toFracs = (cells) => checkRows(cells).map((r) => r.map((c) => Frac.parse(c)))

/* ---------- Gauss ---------- */

// n = Anzahl Spalten links vom Strich
function parseGauss(lines) {
	const rows = Object.values(matrices(lines))[0] ?? []
	const n = rows[0]?.indexOf('|')
	if (rows.some((r) => r.indexOf('|') !== n) || n === 0 || (n > 0 && n === rows[0].length - 1))
		throw Error('Der Strich «|» muss in jeder Zeile an derselben Stelle zwischen Zahlen stehen.')
	checkRows(rows)
	return { cells: rows.map((r) => r.filter((c) => c !== '|')), n: n < 0 ? rows[0].length : n }
}

function gauss(M, n, reduced) {
	const A = M.map((r) => [...r])
	const steps = [{ M, text: 'Ausgangsmatrix', rows: [], piv: [] }]
	const piv = []
	const push = (text, ...rows) => steps.push({ M: A.map((r) => [...r]), text, rows, piv: [...piv] })
	const clear = (i, r, c) => {
		const f = A[i][c].div(A[r][c])
		if (f.zero) return
		A[i] = A[i].map((x, j) => x.sub(f.mul(A[r][j])))
		const abs = f.n < 0n ? f.neg() : f
		push(`Z${i + 1} → Z${i + 1} ${f.n < 0n ? '+' : '−'} ${abs.one ? '' : paren(abs) + '·'}Z${r + 1}`, i)
	}
	for (let c = 0; c < n && piv.length < A.length; c++) {
		const r = piv.length
		const p = A.findIndex((row, i) => i >= r && !row[c].zero)
		if (p < 0) continue
		piv.push([r, c])
		if (p !== r) {
			;[A[r], A[p]] = [A[p], A[r]]
			push(`Z${r + 1} ↔ Z${p + 1}`, r, p)
		}
		for (let i = r + 1; i < A.length; i++) clear(i, r, c)
	}
	if (reduced)
		for (const [r, c] of [...piv].reverse()) {
			const p = A[r][c]
			if (!p.one) {
				A[r] = A[r].map((x) => x.div(p))
				push(`Z${r + 1} → Z${r + 1} : ${paren(p)}`, r)
			}
			for (let i = r - 1; i >= 0; i--) clear(i, r, c)
		}
	// Auch Pivots zählen, nach denen keine Umformung mehr nötig war
	steps.at(-1).piv = piv
	return steps
}

function conclusion(M, n) {
	const { M: R, piv } = gauss(M, n, true).at(-1)
	const rank = piv.length
	const rhs = M[0].length - n
	const pivCols = piv.map(([, c]) => c)
	const free = [...Array(n).keys()].filter((c) => !pivCols.includes(c))
	const out = [`Rang(A) = ${rank}`]
	if (!rhs) {
		out.push(`Pivotspalten: ${pivCols.map((c) => c + 1).join(', ') || 'keine'}, freie Spalten: ${free.map((c) => c + 1).join(', ') || 'keine'}`)
		return out
	}
	const isId = n === M.length && rhs === n && M.every((r, i) => r.slice(n).every((x, j) => (i === j ? x.one : x.zero)))
	if (isId) {
		out.push(rank === n ? `A⁻¹ = (${R.map((r) => r.slice(n).join(' ')).join('; ')})` : 'A ist nicht invertierbar.')
		return out
	}
	if (rhs > 1) return out
	if (R.slice(rank).some((r) => !r[n].zero)) {
		out.push(`Rang(A|b) = ${rank + 1} > Rang(A): keine Lösung`)
		return out
	}
	out.push(
		free.length
			? `Rang(A|b) = ${rank} < ${n} Unbekannte: unendlich viele Lösungen, ${free.length} frei wählbar`
			: `Rang(A|b) = ${rank} = Anzahl Unbekannte: genau eine Lösung`
	)
	const t = (c) => (free.length > 1 ? `t${free.indexOf(c) + 1}` : 't')
	const xs = [...Array(n).keys()].map((c) => {
		const r = pivCols.indexOf(c)
		if (r < 0) return `x${c + 1} = ${t(c)}`
		let s = R[r][n].zero ? '' : `${R[r][n]}`
		for (const k of free) {
			const f = R[r][k].neg()
			if (f.zero) continue
			const neg = f.n < 0n
			const abs = neg ? f.neg() : f
			s += (s ? (neg ? ' − ' : ' + ') : neg ? '−' : '') + (abs.one ? '' : `${paren(abs)}·`) + t(k)
		}
		return `x${c + 1} = ${s || 0}`
	})
	out.push(xs.join(', '))
	return out
}

/* ---------- Produkt und Determinante ---------- */

function product(A, B) {
	if (A[0].length !== B.length)
		throw Error(`A·B ist nicht definiert: Anzahl Spalten von A (${A[0].length}) und Zeilen von B (${B.length}) sind verschieden.`)
	return A.map((r) => B[0].map((_, j) => total(r.map((x, k) => x.mul(B[k][j])))))
}

const minor = (A, i, j) => A.filter((_, r) => r !== i).map((r) => r.filter((_, c) => c !== j))

function det(A) {
	const steps = gauss(A, A.length, false)
	const { M, piv } = steps.at(-1)
	if (piv.length < A.length) return ZERO
	const swaps = steps.filter((s) => s.text.includes('↔')).length
	const d = M.reduce((x, r, i) => x.mul(r[i]), ONE)
	return swaps % 2 ? d.neg() : d
}

// Diagonalen für 2 × 2 und 3 × 3, bei 3 × 3 mit den zwei angehängten Spalten
function sarrus(A) {
	const n = A.length
	const starts = n === 2 ? [0] : [0, 1, 2]
	return [1, -1].flatMap((sign) =>
		starts.map((s) => {
			const cells = A.map((_, i) => [i, sign > 0 ? s + i : s + n - 1 - i])
			const fs = cells.map(([i, j]) => A[i][j % n])
			const p = fs.reduce((x, y) => x.mul(y))
			return { cells, sign, value: sign > 0 ? p : p.neg(), text: `${sign > 0 ? '+' : '−'} ${fs.map(paren).join('·')}` }
		})
	)
}

function laplace(A, byRow, k) {
	return A.map((_, l) => {
		const [i, j] = byRow ? [k, l] : [l, k]
		const sub = minor(A, i, j)
		const d = det(sub)
		const sign = (i + j) % 2 ? -1 : 1
		const p = A[i][j].mul(d)
		return { i, j, sub, sign, value: sign > 0 ? p : p.neg(), text: `${sign > 0 ? '+' : '−'} ${paren(A[i][j])}·${paren(d)}` }
	})
}

/* ---------- Dezimalzahlen für 2D und 3D ---------- */

const num = (s) => {
	const f = Frac.parse(s)
	return Number(f.n) / Number(f.d)
}

// Als Bruch, falls der Nenner klein ist, sonst gerundet
function rat(x) {
	for (let q = 1; q <= 200; q++) {
		const p = Math.round(x * q)
		if (Math.abs(x * q - p) < 1e-9 * Math.max(1, Math.abs(x * q))) return q === 1 ? `${p || 0}` : `${p}/${q}`
	}
	return `${+x.toFixed(3)}`
}
const isRat = (x) => rat(x) !== `${+x.toFixed(3)}` || Math.abs(x - +x.toFixed(3)) < 1e-9
const root = (sq) => {
	const d = Math.sqrt(sq)
	return isRat(d) || !isRat(sq) ? rat(d) : `√(${rat(sq)}) ≈ ${+d.toFixed(3)}`
}

/* ---------- 2D-Abbildung ---------- */

const PRESETS = {
	drehung: (a) => [[Math.cos(a), -Math.sin(a)], [Math.sin(a), Math.cos(a)]],
	spiegelung: (a) => [[Math.cos(2 * a), Math.sin(2 * a)], [Math.sin(2 * a), -Math.cos(2 * a)]],
	projektion: (a) => [[Math.cos(a) ** 2, Math.cos(a) * Math.sin(a)], [Math.cos(a) * Math.sin(a), Math.sin(a) ** 2]]
}
const tidy = (x) => +x.toFixed(12) || 0

function map2d(lines) {
	const rest = []
	let preset
	for (const line of lines) {
		const m = /^\s*(?:A\s*[=:]\s*)?(drehung|spiegelung|projektion)\s+(\S+?)°?\s*$/i.exec(line)
		if (m) preset = PRESETS[m[1].toLowerCase()]((num(m[2]) * Math.PI) / 180)
		else rest.push(line)
	}
	const { A: cells, v: vec } = matrices(rest)
	const A = preset ? preset.map((r) => r.map(tidy)) : checkRows(cells).map((r) => r.map(num))
	if (A.length !== 2 || A[0].length !== 2) throw Error('Die Abbildung braucht eine 2 × 2-Matrix.')
	const v = vec?.flat().map(num)
	if (v && v.length !== 2) throw Error('Der Vektor v braucht zwei Zahlen, zum Beispiel «v = 2 1».')
	return { A, v }
}

const det2 = ([[a, b], [c, d]]) => a * d - b * c
const mul2 = (P, Q) => P.map((r) => [0, 1].map((j) => r[0] * Q[0][j] + r[1] * Q[1][j]))
const apply2 = (A, [x, y]) => A.map((r) => r[0] * x + r[1] * y)

// Zwischenbild von der Einheitsmatrix zu A. Bei det > 0 wird gedreht,
// sonst würde eine Drehung um 180° das Gitter auf einen Punkt zusammenziehen.
function tween(A, t) {
	const a = det2(A) > 0 ? Math.atan2(A[1][0] - A[0][1], A[0][0] + A[1][1]) : 0
	const S = mul2(PRESETS.drehung(-a), A)
	const mix = S.map((r, i) => r.map((x, j) => (i === j ? 1 - t : 0) + t * x))
	return mul2(PRESETS.drehung(t * a), mix)
}

/* ---------- 3D-Geometrie ---------- */

const dot = (a, b) => a[0] * b[0] + a[1] * b[1] + a[2] * b[2]
const add = (a, b, k = 1) => a.map((x, i) => x + k * b[i])
const scale = (a, k) => a.map((x) => x * k)
const cross = (a, b) => [a[1] * b[2] - a[2] * b[1], a[2] * b[0] - a[0] * b[2], a[0] * b[1] - a[1] * b[0]]
const isNull = (a) => dot(a, a) < 1e-18
const show = (p) => `(${p.map(rat).join(', ')})`

const footLine = (p, g) => add(g.p, g.u, dot(add(p, g.p, -1), g.u) / dot(g.u, g.u))
const footPlane = (p, E) => add(p, E.n, (E.d - dot(E.n, p)) / dot(E.n, E.n))
const lineAt = (g, E) => add(g.p, g.u, (E.d - dot(E.n, g.p)) / dot(E.n, g.u))
const parallel = (a, b) => dot(cross(a, b), cross(a, b)) < 1e-18 * dot(a, a) * dot(b, b)
const normal = (a, b) => Math.abs(dot(a, b)) < 1e-9 * Math.sqrt(dot(a, a) * dot(b, b))

function meetPlanes(E, F) {
	const u = cross(E.n, F.n)
	const p = scale(add(scale(cross(F.n, u), E.d), cross(u, E.n), F.d), 1 / dot(u, u))
	return { p, u }
}

const ORDER = ['punkt', 'gerade', 'ebene']

// Nächste Punkte zweier Objekte, in der Reihenfolge der Argumente
function closest(a, b) {
	if (ORDER.indexOf(a.kind) > ORDER.indexOf(b.kind)) return closest(b, a).reverse()
	if (a.kind === 'punkt') return [a.p, b.kind === 'punkt' ? b.p : b.kind === 'gerade' ? footLine(a.p, b) : footPlane(a.p, b)]
	if (a.kind === 'gerade' && b.kind === 'gerade') {
		if (parallel(a.u, b.u)) return [a.p, footLine(a.p, b)]
		const n = cross(a.u, b.u)
		const w = add(b.p, a.p, -1)
		return [
			add(a.p, a.u, dot(cross(w, b.u), n) / dot(n, n)),
			add(b.p, b.u, dot(cross(w, a.u), n) / dot(n, n))
		]
	}
	if (a.kind === 'gerade') {
		if (normal(a.u, b.n)) return [a.p, footPlane(a.p, b)]
		const p = lineAt(a, b)
		return [p, p]
	}
	const p = parallel(a.n, b.n) ? scale(a.n, a.d / dot(a.n, a.n)) : meetPlanes(a, b).p
	return [p, footPlane(p, b)]
}

const V = '(\\([^()]*\\))'
const PARAM = '\\s*\\+\\s*[a-zA-Z]?\\w*\\s*[*·]?\\s*'
const LINE = new RegExp(`^${V}${PARAM}${V}$`)
const PLANE = new RegExp(`^${V}${PARAM}${V}${PARAM}${V}$`)

function triple(s) {
	const parts = s.slice(1, -1).split(/[\s,;|]+/).filter(Boolean)
	if (parts.length !== 3) throw Error(`${s} braucht drei Zahlen.`)
	return parts.map(num)
}

function mkPlane(n, d) {
	if (isNull(n)) throw Error('Das ist keine Ebene: Der Normalenvektor ist der Nullvektor.')
	return { kind: 'ebene', n, d }
}
function mkLine(p, u) {
	if (isNull(u)) throw Error('Das ist keine Gerade: Der Richtungsvektor ist der Nullvektor.')
	return { kind: 'gerade', p, u }
}

function coordPlane(s) {
	const coef = [0, 0, 0, 0]
	const sides = s.replace(/[\s*·]/g, '').replace(/−/g, '-').split('=')
	if (sides.length !== 2) throw Error(`«${s}» wurde nicht verstanden.`)
	sides.forEach((side, k) => {
		if (!/^([+-]?(\d+(\.\d+)?(\/\d+)?[xyz]?|[xyz]))([+-](\d+(\.\d+)?(\/\d+)?[xyz]?|[xyz]))*$/.test(side))
			throw Error(`«${s}» wurde nicht verstanden.`)
		for (const [, sign, c, v] of side.matchAll(/([+-]?)([\d./]*)([xyz]?)/g))
			if (c || v) coef['xyz'.indexOf(v || '?') & 3] += (k ? -1 : 1) * num(sign + (c || '1'))
	})
	return mkPlane(coef.slice(0, 3), -coef[3])
}

const P = 'punkt', G = 'gerade', E = 'ebene', W = 'vektor'
const COMMANDS = {
	vektor: [[[P, P]], (a, b) => {
		const v = add(b.p, a.p, -1)
		return { kind: W, v, from: a.p, text: `${show(v)}, Betrag = ${root(dot(v, v))}` }
	}],
	gerade: [[[P, P]], (a, b) => mkLine(a.p, add(b.p, a.p, -1))],
	ebene: [[[P, P, P]], (a, b, c) => {
		const n = cross(add(b.p, a.p, -1), add(c.p, a.p, -1))
		return mkPlane(n, dot(n, a.p))
	}],
	kreuz: [[[W, W]], (a, b) => {
		const v = cross(a.v, b.v)
		return { kind: W, v, area: [a.v, b.v], text: `${show(v)}, Fläche des Parallelogramms = ${root(dot(v, v))}` }
	}],
	spat: [[[W, W, W]], (a, b, c) => {
		const s = dot(cross(a.v, b.v), c.v)
		return { kind: 'spat', edges: [a.v, b.v, c.v], text: `Spatprodukt = ${rat(s)}, Volumen = ${rat(Math.abs(s))}` }
	}],
	lot: [[[P, G], [P, E]], (a, b) => {
		const [from, to] = closest(a, b)
		const w = add(to, from, -1)
		return { kind: P, p: to, from, to, text: `Lotfusspunkt ${show(to)}, Abstand = ${root(dot(w, w))}` }
	}],
	abstand: [[P, G, E].flatMap((a) => [P, G, E].map((b) => [a, b])), (a, b) => {
		const [from, to] = closest(a, b)
		const w = add(to, from, -1)
		return { kind: 'abstand', from, to, text: `Abstand = ${root(isNull(w) ? 0 : dot(w, w))}` }
	}],
	schnitt: [[[E, E], [G, E], [E, G], [G, G]], (a, b) => {
		const no = () => { throw Error('Die beiden schneiden sich nicht in genau einem Objekt (parallel, identisch oder windschief).') }
		if (a.kind === E && b.kind === E) return parallel(a.n, b.n) ? no() : { kind: G, ...meetPlanes(a, b) }
		const [p, q] = closest(a, b)
		const flat = a.kind === b.kind ? parallel(a.u, b.u) : normal((a.u ?? b.u), (a.n ?? b.n))
		if (flat || Math.hypot(...add(p, q, -1)) > 1e-9 * Math.max(1, Math.hypot(...p))) no()
		return { kind: P, p }
	}]
}

function describe(o) {
	if (o.kind === P) return `Punkt ${show(o.p)}`
	if (o.kind === W) return `Vektor ${show(o.v)}, Betrag = ${root(dot(o.v, o.v))}`
	if (o.kind === G) return `Gerade ${show(o.p)} + t·${show(o.u)}`
	const lhs = o.n.map((c, i) => [c, 'xyz'[i]]).filter(([c]) => Math.abs(c) > 1e-12)
		.map(([c, v], i) => (c < 0 ? (i ? ' − ' : '−') : i ? ' + ' : '') + (Math.abs(c) === 1 ? '' : rat(Math.abs(c)).replace(/.*\/.*/, '($&)')) + v)
	return `Ebene ${lhs.join('')} = ${rat(o.d)}`
}

function parse3d(name, s, known) {
	const words = s.split(/\s+/)
	const cmd = COMMANDS[words[0].toLowerCase()]
	if (cmd) {
		const args = words.slice(1).map((w) => {
			if (!known.has(w)) throw Error(`«${w}» ist nicht definiert.`)
			return known.get(w)
		})
		if (!cmd[0].some((sig) => sig.join() === args.map((a) => a.kind).join()))
			throw Error(`«${words[0]}» erwartet: ${cmd[0].map((sig) => sig.join(' ')).join(' oder ')}.`)
		return cmd[1](...args)
	}
	let m = PLANE.exec(s)
	if (m) {
		const [p, u, w] = m.slice(1).map(triple)
		const n = cross(u, w)
		return mkPlane(n, dot(n, p))
	}
	m = LINE.exec(s)
	if (m) return mkLine(triple(m[1]), triple(m[2]))
	if (/^\([^()]*\)$/.test(s)) return /^[a-z]/.test(name) ? { kind: W, v: triple(s) } : { kind: P, p: triple(s) }
	return coordPlane(s)
}

// Kleinbuchstabe = Vektor, Grossbuchstabe = Punkt. Fehler gelten nur für die eigene Zeile.
function scene(lines) {
	const known = new Map()
	return lines.map((src) => {
		const m = /^\s*([A-Za-z]\w*)\s*[:=]\s*(.+?)\s*$/.exec(src)
		const [name, def] = m ? [m[1], m[2]] : ['', src.trim()]
		try {
			if (known.has(name)) throw Error(`«${name}» ist schon vergeben.`)
			const o = parse3d(name, def, known)
			o.text ??= describe(o)
			if (name) known.set(name, o)
			return { ...o, name }
		} catch (e) {
			return { name, error: e.message }
		}
	})
}

/* ---------- Oberfläche ---------- */

function add_(parent, tag, cls, text) {
	const el = document.createElement(tag)
	if (cls) el.className = cls.split(' ').map((c) => (c.startsWith('is-') ? c : `lag-viz__${c}`)).join(' ')
	if (text !== undefined) el.textContent = text
	parent.append(el)
	return el
}

function svgEl(parent, tag, attrs, text) {
	const el = document.createElementNS('http://www.w3.org/2000/svg', tag)
	for (const k in attrs) el.setAttribute(k, attrs[k])
	if (text) el.textContent = text
	parent.append(el)
	return el
}

function button(parent, text, onclick) {
	const el = add_(parent, 'button', 'btn', text)
	el.type = 'button'
	el.onclick = onclick
	return el
}

function select(parent, label, options, onchange) {
	const wrap = add_(parent, 'label', 'option', label)
	const el = add_(wrap, 'select', 'select')
	el.classList.add('dropdown')
	options.forEach((o, i) => { add_(el, 'option', '', o).value = i })
	el.onchange = () => onchange(+el.value)
	return el
}

// cls(i, j) liefert Zusatzklassen, bar = Spalte mit Trennstrich davor
function matrix(parent, rows, { cls = () => '', bar, label } = {}) {
	const wrap = add_(parent, 'div', 'matrix-wrap')
	if (label) add_(wrap, 'span', 'label', `${label} =`)
	const box = add_(wrap, 'div', 'matrix')
	box.style.gridTemplateColumns = `repeat(${rows[0].length}, auto)`
	rows.forEach((r, i) => r.forEach((x, j) => {
		add_(box, 'span', `cell ${cls(i, j)}`.trim(), `${x}`).classList.toggle('is-bar', j === bar)
	}))
	return wrap
}

function inputs(parent, cells, { bar, label, onchange }) {
	const wrap = matrix(parent, cells.map((r) => r.map(() => '')), { bar, label })
	wrap.querySelectorAll('.lag-viz__cell').forEach((cell, k) => {
		const i = Math.floor(k / cells[0].length)
		const j = k % cells[0].length
		const el = add_(cell, 'input', 'input')
		el.type = 'text'
		el.size = 1
		el.value = cells[i][j]
		const fit = () => { el.style.minWidth = `${el.value.length + 2}ch` }
		fit()
		el.setAttribute('aria-label', `${label ?? 'Matrix'} Zeile ${i + 1}, Spalte ${j + 1}`)
		el.oninput = () => {
			cells[i][j] = el.value
			fit()
			try { Frac.parse(el.value); el.classList.remove('is-invalid') } catch { el.classList.add('is-invalid') }
			onchange()
		}
	})
	return wrap
}

// Zeichnet in out und zeigt Fehler dort statt der Grafik
function guarded(out, draw) {
	out.replaceChildren()
	try {
		draw()
		return true
	} catch (e) {
		out.replaceChildren()
		add_(out, 'div', 'error', e.message)
		return false
	}
}

function stepper(parent, draw) {
	const nav = add_(parent, 'div', 'nav')
	let i = 0
	let n = 1
	const go = (k) => {
		i = Math.max(0, Math.min(n - 1, k))
		count.textContent = `Schritt ${i} von ${n - 1}`
		back.disabled = i === 0
		next.disabled = i === n - 1
		draw(i)
	}
	const back = button(nav, 'Zurück', () => go(i - 1))
	const next = button(nav, 'Weiter', () => go(i + 1))
	const count = add_(nav, 'span', 'count')
	return { nav, reset(steps, k = 0) { n = steps; go(k) } }
}

function viewGauss(root, lines) {
	const { cells, n } = parseGauss(lines)
	const bar = n < cells[0].length ? n : undefined
	const edit = inputs(root, cells, { bar, onchange: () => update() })
	const out = add_(root, 'div', 'out')
	let steps, M
	let reduced = false
	const nav = stepper(root, (k) => {
		out.replaceChildren()
		edit.hidden = k > 0
		if (!steps) return
		const s = steps[k]
		add_(out, 'div', 'text', s.text)
		if (k)
			matrix(out, s.M, {
				bar,
				cls: (i, j) => (s.piv.some(([r, c]) => r === i && c === j) ? 'is-pivot' : s.rows.includes(i) ? 'is-active' : '')
			})
		if (k === steps.length - 1) conclusion(M, n).forEach((t) => add_(out, 'div', 'result', t))
	})
	select(nav.nav, 'Ziel', ['Zeilenstufenform', 'reduzierte Zeilenstufenform'], (v) => { reduced = !!v; update() })
	function update() {
		steps = null
		let msg
		try { M = toFracs(cells); steps = gauss(M, n, reduced) } catch (e) { msg = e.message }
		nav.reset(steps?.length ?? 1)
		if (msg) add_(out, 'div', 'error', msg)
	}
	update()
}

function viewFalk(root, lines) {
	const { A, B } = matrices(lines)
	if (!A || !B) throw Error('Das Falk-Schema braucht zwei Matrizen «A = …» und «B = …».')
	checkRows(A)
	checkRows(B)
	const box = add_(root, 'div', 'falk')
	add_(box, 'div')
	const elB = inputs(box, B, { label: 'B', onchange: () => update() })
	const elA = inputs(box, A, { label: 'A', onchange: () => update() })
	const elC = add_(box, 'div', 'product')
	const out = add_(root, 'div', 'out')
	let sel = [0, 0]
	const mark = (el, cols, test) =>
		el.querySelectorAll('.lag-viz__cell').forEach((c, k) => c.classList.toggle('is-active', test(Math.floor(k / cols), k % cols)))
	function update() {
		let a, b, C
		elC.replaceChildren()
		const ok = guarded(out, () => { a = toFracs(A); b = toFracs(B); C = product(a, b) })
		if (!ok) {
			mark(elA, A[0].length, () => false)
			mark(elB, B[0].length, () => false)
			return
		}
		const wrap = matrix(elC, C.map((r) => r.map(() => '')))
		wrap.querySelectorAll('.lag-viz__cell').forEach((cell, k) => {
			const i = Math.floor(k / C[0].length)
			const j = k % C[0].length
			const btn = button(cell, `${C[i][j]}`, () => pick(i, j))
			btn.setAttribute('aria-label', `Eintrag Zeile ${i + 1}, Spalte ${j + 1}: ${C[i][j]}`)
		})
		function pick(i, j) {
			sel = [i, j]
			mark(elA, A[0].length, (r) => r === i)
			mark(elB, B[0].length, (_, c) => c === j)
			mark(wrap, C[0].length, (r, c) => r === i && c === j)
			out.replaceChildren()
			add_(out, 'div', 'result', `Zeile ${i + 1} mal Spalte ${j + 1}: ${a[i].map((x, k) => `${paren(x)}·${paren(b[k][j])}`).join(' + ')} = ${C[i][j]}`)
		}
		pick(...sel)
	}
	update()
}

function viewDet(root, lines) {
	const cells = checkRows(Object.values(matrices(lines))[0])
	const n = cells.length
	if (n !== cells[0].length || n < 2 || n > 6) throw Error('Die Determinante braucht eine quadratische Matrix von 2 × 2 bis 6 × 6.')
	const edit = inputs(root, cells, { onchange: () => update() })
	const out = add_(root, 'div', 'out')
	const index = [...Array(n).keys()]
	const modes = [
		...(n < 4 ? [{ name: n === 2 ? 'Diagonalen' : 'Sarrus' }] : []),
		...index.map((k) => ({ name: `Laplace, Zeile ${k + 1}`, byRow: true, k })),
		...index.map((k) => ({ name: `Laplace, Spalte ${k + 1}`, byRow: false, k }))
	]
	let mode = modes[0]
	let A, terms
	const nav = stepper(root, (step) => {
		out.replaceChildren()
		edit.hidden = step > 0
		if (!terms) return
		if (!step) return void add_(out, 'div', 'text', `Verfahren: ${mode.name}`)
		const done = step > terms.length
		const t = terms[Math.min(step, terms.length) - 1]
		const row = add_(out, 'div', 'row')
		if (t.cells) {
			const wide = n === 3 ? A.map((r) => [...r, r[0], r[1]]) : A
			matrix(row, wide, {
				bar: n === 3 ? 3 : undefined,
				cls: (i, j) => (!done && t.cells.some(([r, c]) => r === i && c === j) ? (t.sign > 0 ? 'is-pivot' : 'is-minus') : '')
			})
		} else {
			matrix(row, A, {
				cls: (i, j) => (done ? '' : i === t.i && j === t.j ? (t.sign > 0 ? 'is-pivot' : 'is-minus') : i === t.i || j === t.j ? 'is-struck' : '')
			})
			if (!done) matrix(row, t.sub, { label: 'Untermatrix' })
		}
		if (done) return void add_(out, 'div', 'result', `det(A) = ${terms.map((x) => x.text).join(' ').replace(/^\+ /, '')} = ${total(terms.map((x) => x.value))}`)
		add_(out, 'div', 'text', `${t.text} = ${t.value}`)
		add_(out, 'div', 'text', `Zwischensumme: ${total(terms.slice(0, step).map((x) => x.value))}`)
	})
	select(nav.nav, 'Verfahren', modes.map((m) => m.name), (v) => { mode = modes[v]; update() })
	function update() {
		terms = null
		let msg
		try { A = toFracs(cells); terms = mode.k === undefined ? sarrus(A) : laplace(A, mode.byRow, mode.k) } catch (e) { msg = e.message }
		nav.reset(terms ? terms.length + 2 : 1)
		if (msg) add_(out, 'div', 'error', msg)
	}
	update()
}

/* ---------- Zeichnen ---------- */

const W_ = 400
const H_ = 320

function canvas(root, label) {
	const svg = svgEl(root, 'svg', { viewBox: `${-W_ / 2} ${-H_ / 2} ${W_} ${H_}`, class: 'lag-viz__svg', role: 'img', 'aria-label': label })
	return svg
}

const path = (pts, close) => 'M' + pts.map((p) => p.map((x) => x.toFixed(2)).join(' ')).join('L') + (close ? 'Z' : '')

function arrow(svg, a, b, color, label) {
	const len = Math.hypot(b[0] - a[0], b[1] - a[1])
	if (len > 0.5) {
		const [x, y] = [(b[0] - a[0]) / len, (b[1] - a[1]) / len]
		const h = Math.min(9, len)
		const m = [b[0] - x * h, b[1] - y * h]
		svgEl(svg, 'path', { d: path([a, m]), class: `lag-viz__line is-${color}` })
		svgEl(svg, 'path', { d: path([b, [m[0] - y * h * 0.4, m[1] + x * h * 0.4], [m[0] + y * h * 0.4, m[1] - x * h * 0.4]], true), class: `lag-viz__fill is-${color}` })
	} else dotAt(svg, b, color)
	if (label) text(svg, b, label, color)
}
const dotAt = (svg, [x, y], color) => svgEl(svg, 'circle', { cx: x, cy: y, r: 3.5, class: `lag-viz__fill is-${color}` })
// Beschriftung nach aussen versetzt und im Bild gehalten
function text(svg, [x, y], label, color) {
	const half = label.length * 3.5
	const px = Math.max(half - W_ / 2, Math.min(W_ / 2 - half, x + (x < 0 ? -1 : 1) * (half + 6)))
	const py = Math.max(14 - H_ / 2, Math.min(H_ / 2 - 6, y + (y < 0 ? -6 : 14)))
	svgEl(svg, 'text', { x: px, y: py, class: `lag-viz__caption is-${color}` }, label)
}

function niceStep(range) {
	if (range <= 8) return 1
	const p = 10 ** Math.floor(Math.log10(range / 5))
	return [1, 2, 5, 10].map((k) => k * p).find((s) => range / s <= 8)
}

function viewMap(root, lines) {
	const start = map2d(lines)
	const cells = start.A.map((r) => r.map(rat))
	// Exakter Wert, solange das Feld nicht geändert wurde, z. B. cos 45° statt 0.707
	const value = (s, i, j) => (s === rat(start.A[i][j]) ? start.A[i][j] : num(s))
	const vec = start.v?.map((x) => [rat(x)])
	const row = add_(root, 'div', 'row')
	inputs(row, cells, { label: 'A', onchange: () => update() })
	if (vec) inputs(row, vec, { label: 'v', onchange: () => update() })
	const svg = canvas(root, 'Gitter vor und nach der Abbildung')
	const nav = add_(root, 'div', 'nav')
	const play = button(nav, 'Abspielen', () => {
		if (matchMedia('(prefers-reduced-motion: reduce)').matches) return set(t < 1 ? 1 : 0)
		const run = ++anim
		const t0 = performance.now()
		const frame = (now) => {
			if (run !== anim || !svg.isConnected) return
			const k = Math.max(0, Math.min(1, (now - t0) / 1500))
			set(k * k * (3 - 2 * k))
			if (k < 1) requestAnimationFrame(frame)
		}
		requestAnimationFrame(frame)
	})
	const slider = add_(nav, 'input', 'slider')
	Object.assign(slider, { type: 'range', min: 0, max: 1, step: 0.01, value: 1 })
	slider.setAttribute('aria-label', 'Vom Ausgangsgitter zum Bild')
	slider.oninput = () => { anim++; set(+slider.value) }
	const out = add_(root, 'div', 'out')
	let anim = 0
	let t = 1
	let A, v
	const set = (k) => { t = k; slider.value = k; draw() }

	function draw() {
		svg.replaceChildren()
		if (!A) return
		const T = tween(A, t)
		const pts = [[1, 0], [0, 1], [1, 1], ...(v ? [v] : [])]
		const range = 1.3 * Math.max(1.5, ...pts.flat().map(Math.abs), ...pts.flatMap((p) => apply2(A, p)).map(Math.abs))
		const s = H_ / 2 / range
		const px = ([x, y]) => [x * s, -y * s]
		const step = niceStep(range)
		const N = 20
		const grid = (B, cls) => {
			for (let k = -N; k <= N; k++)
				for (const [a, b] of [[[k, -N], [k, N]], [[-N, k], [N, k]]])
					svgEl(svg, 'path', { d: path([a, b].map((p) => px(apply2(B, p.map((x) => x * step))))), class: `lag-viz__${cls}` })
		}
		grid([[1, 0], [0, 1]], 'grid')
		svgEl(svg, 'path', { d: path([[-W_, 0], [W_, 0]]) + path([[0, -H_], [0, H_]]), class: 'lag-viz__axis' })
		grid(T, 'grid is-image')
		const [e1, e2, sum] = pts.map((p) => px(apply2(T, p)))
		svgEl(svg, 'path', { d: path([[0, 0], e1, sum, e2], true), class: 'lag-viz__area' })
		const at = (name, img) => (t === 0 ? name : t === 1 ? img : '')
		arrow(svg, [0, 0], e1, 'red', at('e₁', 'A·e₁'))
		arrow(svg, [0, 0], e2, 'green', at('e₂', 'A·e₂'))
		if (v) {
			if (t > 0) arrow(svg, [0, 0], px(v), 'muted', 'v')
			arrow(svg, [0, 0], px(apply2(T, v)), 'purple', at('v', 'A·v'))
		}
	}

	function update() {
		anim++
		const ok = guarded(out, () => {
			A = null
			A = cells.map((r, i) => r.map((c, j) => value(c, i, j)))
			try { v = vec?.map(([c]) => num(c)) } catch (e) { A = null; throw e }
			const d = +det2(A).toFixed(9)
			const area = d === 0 ? 'Die Fläche fällt auf eine Gerade oder einen Punkt zusammen, A ist nicht invertierbar.'
				: `${Math.abs(d) === 1 ? 'Flächen bleiben gleich gross' : `Flächen werden mit ${rat(Math.abs(d))} multipliziert`}${d < 0 ? ', die Orientierung kehrt sich um' : ''}.`
			add_(out, 'div', 'result', `det(A) = ${rat(d)}`)
			add_(out, 'div', 'text', area)
			if (v) add_(out, 'div', 'text', `A·v = ${show(apply2(A, v))}`)
		})
		play.disabled = slider.disabled = !ok
		draw()
	}
	update()
}

const COLORS = ['blue', 'orange', 'green', 'purple', 'red']

function view3d(root, lines) {
	const src = lines.filter((l) => l.trim())
	if (!src.length) throw Error('Es fehlen Objekte, zum Beispiel «P = (1, 2, 3)» oder «E: x + 2y - z = 4».')
	const svg = canvas(root, 'Drehbare 3D-Szene, Pfeiltasten drehen die Ansicht')
	svg.setAttribute('tabindex', 0)
	const nav = add_(root, 'div', 'nav')
	const zoomBy = (f) => { zoom = Math.max(0.3, Math.min(6, zoom * f)); draw() }
	button(nav, '−', () => zoomBy(1 / 1.25)).setAttribute('aria-label', 'Verkleinern')
	button(nav, '+', () => zoomBy(1.25)).setAttribute('aria-label', 'Vergrössern')
	button(nav, 'Ansicht zurücksetzen', () => { [az, el, zoom] = HOME; draw() })
	add_(nav, 'span', 'count', 'Ziehen zum Drehen')
	const list = add_(root, 'div', 'list')
	const HOME = [0.5, 0.35, 1]
	let [az, el, zoom] = HOME
	let objs

	const rows = src.map((line, i) => {
		const row = add_(list, 'div', 'item')
		add_(row, 'span', `mark is-${COLORS[i % COLORS.length]}`)
		const input = add_(row, 'input', 'def')
		input.type = 'text'
		input.value = line.trim()
		input.setAttribute('aria-label', `Objekt ${i + 1}`)
		input.oninput = () => { src[i] = input.value; update() }
		return { input, info: add_(row, 'span', 'info') }
	})

	const turn = (dx, dy) => {
		az -= dx
		el = Math.max(-1.55, Math.min(1.55, el + dy))
		draw()
	}
	svg.onpointerdown = (e) => {
		if (e.button) return
		svg.setPointerCapture(e.pointerId)
		let [x, y] = [e.clientX, e.clientY]
		svg.onpointermove = (m) => {
			turn((m.clientX - x) * 0.01, (m.clientY - y) * 0.01)
			;[x, y] = [m.clientX, m.clientY]
		}
	}
	svg.onpointerup = svg.onpointercancel = () => { svg.onpointermove = null }
	// Sonst öffnet Obsidian auf dem Handy beim Drehen die Seitenleiste
	svg.addEventListener('touchmove', (e) => e.stopPropagation(), { passive: true })
	svg.onkeydown = (e) => {
		const d = { ArrowLeft: [-0.1, 0], ArrowRight: [0.1, 0], ArrowUp: [0, -0.1], ArrowDown: [0, 0.1] }[e.key]
		if (!d) return
		e.preventDefault()
		e.stopPropagation()
		turn(...d)
	}

	function draw() {
		svg.replaceChildren()
		const ok = objs.filter((o) => !o.error)
		const pts = ok.flatMap((o) => [
			...(o.p ? [o.u ? footLine([0, 0, 0], o) : o.p] : []),
			...(o.v ? [add(o.from ?? [0, 0, 0], o.v)] : []),
			...(o.n ? [footPlane([0, 0, 0], o)] : []),
			...(o.from ? [o.from] : []),
			...(o.to ? [o.to] : []),
			...(o.area ? [add(...o.area)] : []),
			...(o.edges ? corners(o.edges) : [])
		])
		const R = (ok.some((o) => o.kind === G) ? 1.7 : 1.15) * Math.max(...pts.flat().map(Math.abs), 2)
		const s = (zoom * H_) / 2 / (R * 1.45)
		const [ca, sa, ce, se] = [Math.cos(az), Math.sin(az), Math.cos(el), Math.sin(el)]
		const px = ([x, y, z]) => [(-sa * x + ca * y) * s, -(-se * ca * x - se * sa * y + ce * z) * s]
		const line = (a, b, cls) => svgEl(svg, 'path', { d: path([px(a), px(b)]), class: `lag-viz__${cls}` })
		const O = [0, 0, 0]

		const step = niceStep(R)
		for (let k = -Math.floor(R / step); k <= R / step; k++) {
			line([k * step, -R, 0], [k * step, R, 0], 'grid')
			line([-R, k * step, 0], [R, k * step, 0], 'grid')
		}
		;['x', 'y', 'z'].forEach((name, i) => {
			const tip = [0, 0, 0]
			tip[i] = R
			line(scale(tip, -1), tip, 'axis')
			arrow(svg, px(scale(tip, 0.97)), px(tip), 'muted', name)
		})
		text(svg, px([step, 0, 0]), rat(step), 'muted')

		objs.forEach((o, i) => {
			if (o.kind !== E) return
			const c = COLORS[i % COLORS.length]
			const poly = planeInCube(o, R).map(px)
			if (poly.length < 3) return
			svgEl(svg, 'path', { d: path(poly, true), class: `lag-viz__plane is-${c}` })
			if (o.name) text(svg, poly.reduce((a, b) => (b[1] < a[1] ? b : a)), o.name, c)
		})
		objs.forEach((o, i) => {
			const c = COLORS[i % COLORS.length]
			if (o.area) svgEl(svg, 'path', { d: path([O, o.area[0], add(...o.area), o.area[1]].map(px), true), class: `lag-viz__plane is-${c}` })
			if (o.edges) {
				const cs = corners(o.edges)
				for (let a = 0; a < 8; a++)
					for (const bit of [1, 2, 4]) if (!(a & bit)) line(cs[a], cs[a | bit], `line is-${c}`)
			}
			if (o.kind === G) {
				const seg = lineInCube(o, R)
				if (!seg) return
				line(...seg, `line is-${c}`)
				if (o.name) text(svg, px(seg[1]), o.name, c)
			}
			if (o.kind === W) arrow(svg, px(o.from ?? O), px(add(o.from ?? O, o.v)), c, o.name)
			if (o.to) {
				line(o.from, o.to, `line is-dashed is-${c}`)
				if (o.kind !== P) dotAt(svg, px(o.from), c)
				dotAt(svg, px(o.to), c)
			}
			if (o.kind === P) {
				dotAt(svg, px(o.p), c)
				if (o.name) text(svg, px(o.p), o.name, c)
			}
		})
	}

	function update() {
		objs = scene(src)
		objs.forEach((o, i) => {
			rows[i].info.textContent = o.error ?? o.text
			rows[i].info.classList.toggle('is-error', !!o.error)
			rows[i].input.classList.toggle('is-invalid', !!o.error)
		})
		draw()
	}
	update()
}

const corners = (e) => [...Array(8).keys()].map((k) => e.reduce((p, v, i) => (k & (1 << i) ? add(p, v) : p), [0, 0, 0]))

// Schnittvieleck der Ebene mit dem Würfel [-R, R]³, nach Winkel sortiert
function planeInCube({ n, d }, R) {
	const cs = corners([[2 * R, 0, 0], [0, 2 * R, 0], [0, 0, 2 * R]]).map((c) => c.map((x) => x - R))
	const pts = []
	for (let a = 0; a < 8; a++)
		for (const bit of [1, 2, 4]) {
			if (a & bit) continue
			const [p, q] = [cs[a], cs[a | bit]]
			const [fp, fq] = [dot(n, p) - d, dot(n, q) - d]
			if (fp * fq <= 0 && fp !== fq) pts.push(add(p, add(q, p, -1), fp / (fp - fq)))
		}
	if (pts.length < 3) return []
	const mid = scale(pts.reduce((a, b) => add(a, b)), 1 / pts.length)
	const e1 = add(pts.reduce((a, b) => (Math.hypot(...add(b, mid, -1)) > Math.hypot(...add(a, mid, -1)) ? b : a)), mid, -1)
	const e2 = scale(cross(n, e1), 1 / Math.hypot(...n))
	const ang = (p) => Math.atan2(dot(add(p, mid, -1), e2), dot(add(p, mid, -1), e1))
	return pts.sort((a, b) => ang(a) - ang(b))
}

function lineInCube({ p, u }, R) {
	let [lo, hi] = [-Infinity, Infinity]
	for (let i = 0; i < 3; i++) {
		if (Math.abs(u[i]) < 1e-12) {
			if (Math.abs(p[i]) > R) return null
			continue
		}
		const ts = [(-R - p[i]) / u[i], (R - p[i]) / u[i]]
		lo = Math.max(lo, Math.min(...ts))
		hi = Math.min(hi, Math.max(...ts))
	}
	return lo < hi ? [add(p, u, lo), add(p, u, hi)] : null
}

/* ---------- Plugin ---------- */

const VIEWS = { gauss: viewGauss, falk: viewFalk, abbildung: viewMap, '3d': view3d, det: viewDet }

function render(source, el) {
	const lines = source.split('\n').map((l) => l.replace(/\/\/.*/, '')).filter((l) => l.trim())
	const type = lines.shift()?.trim().toLowerCase()
	const root = document.createElement('div')
	root.className = 'lag-viz'
	el.append(root)
	guarded(root, () => {
		if (!Object.hasOwn(VIEWS, type ?? '')) throw Error(`Die erste Zeile muss eines davon sein: ${Object.keys(VIEWS).join(', ')}.`)
		VIEWS[type](root, lines)
	})
}

module.exports = class LagVisualizer extends Plugin {
	onload() {
		this.registerMarkdownCodeBlockProcessor('lag', render)
	}
}
module.exports.core = { matrices, toFracs, parseGauss, gauss, conclusion, product, det, sarrus, laplace, map2d, tween, scene, rat, render }
