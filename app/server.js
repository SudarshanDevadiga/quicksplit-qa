const express = require('express');
const path = require('path');
const app = express();
app.use(express.json());
app.use(express.static(path.join(__dirname, 'public')));

let groups = [], gSeq = 1, eSeq = 1;
const getGroup = id => groups.find(g => g.id == id);

function validateExpense(b, g) {
  const amt = Number(b.amount);
  if (!b.description || !String(b.description).trim()) return 'Description is required';
  if (b.amount === '' || b.amount === undefined || !isFinite(amt)) return 'Amount must be a valid number';
  if (amt <= 0) return 'Amount must be greater than zero';
  if (!g.members.includes(b.paidBy)) return 'Payer must be a group member';
  return null;
}
function balances(g) {
  const b = {}; g.members.forEach(m => b[m] = 0);
  g.expenses.filter(e => !e.settled).forEach(e => {
    const share = e.amount / g.members.length;
    b[e.paidBy] += e.amount;
    g.members.forEach(m => b[m] -= share);
  });
  return b;
}

app.get('/api/health', (q, r) => r.json({ status: 'ok' }));
app.post('/api/login', (req, res) => {
  const { username, password } = req.body;
  if (username === 'demo' && password === 'demo123') return res.json({ token: 't-' + Date.now(), user: username });
  res.status(401).json({ error: 'Invalid credentials' });
});
app.get('/api/groups', (q, r) => r.json(groups));
app.post('/api/groups', (req, res) => {
  const { name, members } = req.body;
  if (!name || !name.trim() || !Array.isArray(members) || members.length < 2)
    return res.status(400).json({ error: 'Group name and at least 2 members are required' });
  const g = { id: gSeq++, name: name.trim(), members, expenses: [] };
  groups.push(g); res.status(201).json(g);
});
app.get('/api/groups/:id', (req, res) => {
  const g = getGroup(req.params.id); g ? res.json(g) : res.status(404).json({ error: 'Group not found' });
});
app.post('/api/groups/:id/expenses', (req, res) => {
  const g = getGroup(req.params.id); if (!g) return res.status(404).json({ error: 'Group not found' });
  const err = validateExpense(req.body, g); if (err) return res.status(400).json({ error: err });
  const e = { id: eSeq++, description: req.body.description.trim(), amount: Number(req.body.amount), paidBy: req.body.paidBy, settled: false };
  g.expenses.push(e); res.status(201).json(e);
});
app.put('/api/groups/:id/expenses/:eid', (req, res) => {
  const g = getGroup(req.params.id); if (!g) return res.status(404).json({ error: 'Group not found' });
  const e = g.expenses.find(x => x.id == req.params.eid); if (!e) return res.status(404).json({ error: 'Expense not found' });
  const err = validateExpense(req.body, g); if (err) return res.status(400).json({ error: err });
  Object.assign(e, { description: req.body.description.trim(), amount: Number(req.body.amount), paidBy: req.body.paidBy });
  res.json(e);
});
app.delete('/api/groups/:id/expenses/:eid', (req, res) => {
  const g = getGroup(req.params.id); if (!g) return res.status(404).json({ error: 'Group not found' });
  g.expenses = g.expenses.filter(x => x.id != req.params.eid); res.json({ deleted: true });
});
app.get('/api/groups/:id/balances', (req, res) => {
  const g = getGroup(req.params.id); g ? res.json(balances(g)) : res.status(404).json({ error: 'Group not found' });
});
app.post('/api/groups/:id/settle', (req, res) => {
  const g = getGroup(req.params.id); if (!g) return res.status(404).json({ error: 'Group not found' });
  g.expenses.forEach(e => e.settled = true); res.json({ settled: true });
});

app.listen(3000, () => console.log('QuickSplit running on http://localhost:3000'));
