import { useEffect, useState } from 'react';
import {
  BarChart, Bar, XAxis, YAxis, Tooltip, ResponsiveContainer, Legend,
  PieChart, Pie, Cell
} from 'recharts';
import { api, formatRupees } from './api.js';

const PAGES = ['Dashboard', 'Accounts', 'Transactions', 'Loans', 'Cards', 'Budget & Goals', 'Reports', 'How It Works'];
const PIE_COLORS = ['#22c55e', '#38bdf8', '#f59e0b', '#f472b6', '#a78bfa', '#34d399', '#fb7185'];

export default function App() {
  const [page, setPage] = useState('Dashboard');
  const [data, setData] = useState({
    dashboard: null, customers: [], accounts: [], transactions: [],
    loans: [], cards: [], budgets: [], goals: []
  });
  const [error, setError] = useState('');
  const [notice, setNotice] = useState('');

  async function loadAll() {
    try {
      const [dashboard, customers, accounts, transactions, loans, cards, budgets, goals] =
        await Promise.all([
          api.dashboard(), api.customers(), api.accounts(), api.transactions(),
          api.loans(), api.cards(), api.budgets(), api.goals()
        ]);
      setData({ dashboard, customers, accounts, transactions, loans, cards, budgets, goals });
      setError('');
    } catch (e) {
      setError('Backend se connect nahi ho raha. Pehle backend start karo: backend folder me "mvn spring-boot:run" chalao, phir page refresh karo. (' + e.message + ')');
    }
  }

  useEffect(() => { loadAll(); }, []);

  async function run(action, successMessage) {
    try {
      await action();
      setNotice(successMessage);
      setError('');
      await loadAll();
    } catch (e) {
      setError(e.message);
      setNotice('');
    }
  }

  return (
    <div className="layout">
      <aside className="sidebar">
        <div className="brand">
          <div className="brand-mark">₹</div>
          <div>
            <h1>Banking &amp; Financial<br />Management System</h1>
            <p>Individual Capstone Project</p>
            <p className="author">Aryan Singh · 2300030048</p>
          </div>
        </div>
        <nav>
          {PAGES.map((p) => (
            <button key={p} className={page === p ? 'nav active' : 'nav'} onClick={() => setPage(p)}>
              {p}
            </button>
          ))}
        </nav>
        <p className="sample-note">Sample demo data only. Not a real bank.</p>
      </aside>

      <main className="main">
        <header className="topbar">
          <h2>{page}</h2>
          <button className="ghost" onClick={loadAll}>Refresh data</button>
        </header>

        {error && <div className="alert error">{error}</div>}
        {notice && <div className="alert success">{notice}</div>}

        {page === 'Dashboard' && <Dashboard data={data} />}
        {page === 'Accounts' && <Accounts data={data} run={run} />}
        {page === 'Transactions' && <Transactions data={data} run={run} />}
        {page === 'Loans' && <Loans data={data} run={run} />}
        {page === 'Cards' && <Cards data={data} run={run} />}
        {page === 'Budget & Goals' && <BudgetGoals data={data} run={run} />}
        {page === 'Reports' && <Reports data={data} />}
        {page === 'How It Works' && <HowItWorks />}
      </main>
    </div>
  );
}

function Dashboard({ data }) {
  const d = data.dashboard;
  if (!d) return <p className="muted">Loading dashboard…</p>;
  return (
    <section>
      <div className="cards-grid">
        <StatCard label="Total Balance" value={formatRupees(d.totalBalance)} />
        <StatCard label="Total Income" value={formatRupees(d.totalIncome)} tone="green" />
        <StatCard label="Total Expenses" value={formatRupees(d.totalExpenses)} tone="red" />
        <StatCard label="Savings Rate" value={d.savingsRate.toFixed(1) + '%'} tone="blue" />
        <StatCard label="Accounts" value={d.totalAccounts} />
        <StatCard label="Customers" value={d.totalCustomers} />
        <StatCard label="Active Loans" value={d.activeLoans} />
      </div>

      <div className="two-col">
        <div className="panel">
          <h3>Monthly Cashflow (Income vs Expenses)</h3>
          <ResponsiveContainer width="100%" height={280}>
            <BarChart data={d.monthlyCashflow}>
              <XAxis dataKey="month" stroke="#94a3b8" fontSize={12} />
              <YAxis stroke="#94a3b8" fontSize={12} />
              <Tooltip formatter={(v) => formatRupees(v)} />
              <Legend />
              <Bar dataKey="income" fill="#22c55e" radius={[6, 6, 0, 0]} />
              <Bar dataKey="expenses" fill="#f43f5e" radius={[6, 6, 0, 0]} />
            </BarChart>
          </ResponsiveContainer>
        </div>

        <div className="panel">
          <h3>Spending by Category</h3>
          <ResponsiveContainer width="100%" height={280}>
            <PieChart>
              <Pie data={d.spendingByCategory} dataKey="amount" nameKey="category"
                   innerRadius={55} outerRadius={95} paddingAngle={2}>
                {d.spendingByCategory.map((entry, i) => (
                  <Cell key={entry.category} fill={PIE_COLORS[i % PIE_COLORS.length]} />
                ))}
              </Pie>
              <Tooltip formatter={(v) => formatRupees(v)} />
              <Legend />
            </PieChart>
          </ResponsiveContainer>
        </div>
      </div>

      <div className="panel">
        <h3>Recent Transactions</h3>
        <TransactionTable transactions={data.transactions.slice(0, 8)} />
      </div>
    </section>
  );
}

function StatCard({ label, value, tone }) {
  return (
    <div className={'stat ' + (tone || '')}>
      <span>{label}</span>
      <strong>{value}</strong>
    </div>
  );
}

function Accounts({ data, run }) {
  const [form, setForm] = useState({ customerId: '', accountType: 'SAVINGS', openingBalance: 1000 });
  const [customer, setCustomer] = useState({ name: '', email: '', phone: '', city: '' });

  return (
    <section>
      <div className="two-col">
        <form className="panel form" onSubmit={(e) => {
          e.preventDefault();
          run(() => api.createAccount({
            customerId: Number(form.customerId || data.customers[0]?.id),
            accountType: form.accountType,
            openingBalance: Number(form.openingBalance)
          }), 'Account created successfully.');
        }}>
          <h3>Open New Account</h3>
          <label>Customer
            <select value={form.customerId} onChange={(e) => setForm({ ...form, customerId: e.target.value })}>
              <option value="">Select customer</option>
              {data.customers.map((c) => <option key={c.id} value={c.id}>{c.name}</option>)}
            </select>
          </label>
          <label>Account Type
            <select value={form.accountType} onChange={(e) => setForm({ ...form, accountType: e.target.value })}>
              <option value="SAVINGS">Savings</option>
              <option value="CURRENT">Current</option>
            </select>
          </label>
          <label>Opening Balance (₹)
            <input type="number" min="0" value={form.openingBalance}
                   onChange={(e) => setForm({ ...form, openingBalance: e.target.value })} />
          </label>
          <button className="primary">Create Account</button>
        </form>

        <form className="panel form" onSubmit={(e) => {
          e.preventDefault();
          run(() => api.createCustomer(customer), 'Customer added successfully.');
          setCustomer({ name: '', email: '', phone: '', city: '' });
        }}>
          <h3>Add Customer</h3>
          <label>Name<input required value={customer.name}
            onChange={(e) => setCustomer({ ...customer, name: e.target.value })} /></label>
          <label>Email<input type="email" value={customer.email}
            onChange={(e) => setCustomer({ ...customer, email: e.target.value })} /></label>
          <label>Phone<input value={customer.phone}
            onChange={(e) => setCustomer({ ...customer, phone: e.target.value })} /></label>
          <label>City<input value={customer.city}
            onChange={(e) => setCustomer({ ...customer, city: e.target.value })} /></label>
          <button className="primary">Add Customer</button>
        </form>
      </div>

      <div className="panel">
        <h3>All Accounts</h3>
        <table>
          <thead><tr><th>Account Number</th><th>Customer</th><th>Type</th><th>Status</th><th>Balance</th></tr></thead>
          <tbody>
            {data.accounts.map((a) => (
              <tr key={a.id}>
                <td>{a.accountNumber}</td>
                <td>{a.customer?.name}</td>
                <td>{a.accountType}</td>
                <td><span className="badge">{a.status}</span></td>
                <td className="money">{formatRupees(a.balance)}</td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    </section>
  );
}

function Transactions({ data, run }) {
  const [money, setMoney] = useState({ accountId: '', amount: 1000, category: 'Food', description: '' });
  const [transfer, setTransfer] = useState({ fromAccountId: '', toAccountId: '', amount: 1000, description: '' });
  const [search, setSearch] = useState('');

  const filtered = data.transactions.filter((t) =>
    (t.description + t.category + t.type + (t.account?.accountNumber || ''))
      .toLowerCase().includes(search.toLowerCase()));

  const accountOptions = data.accounts.map((a) => (
    <option key={a.id} value={a.id}>{a.accountNumber} · {a.customer?.name} · {formatRupees(a.balance)}</option>
  ));

  return (
    <section>
      <div className="two-col">
        <form className="panel form" onSubmit={(e) => e.preventDefault()}>
          <h3>Deposit / Withdraw</h3>
          <label>Account
            <select value={money.accountId} onChange={(e) => setMoney({ ...money, accountId: e.target.value })}>
              <option value="">Select account</option>{accountOptions}
            </select>
          </label>
          <label>Amount (₹)<input type="number" min="1" value={money.amount}
            onChange={(e) => setMoney({ ...money, amount: e.target.value })} /></label>
          <label>Category
            <select value={money.category} onChange={(e) => setMoney({ ...money, category: e.target.value })}>
              {['Salary', 'Food', 'Rent', 'Travel', 'Shopping', 'Bills', 'Business', 'Other']
                .map((c) => <option key={c}>{c}</option>)}
            </select>
          </label>
          <label>Description<input value={money.description}
            onChange={(e) => setMoney({ ...money, description: e.target.value })} /></label>
          <div className="row">
            <button className="primary" onClick={() => run(() => api.deposit(
              Number(money.accountId || data.accounts[0]?.id),
              { amount: Number(money.amount), category: money.category, description: money.description }),
              'Deposit successful.')}>Deposit</button>
            <button className="danger" onClick={() => run(() => api.withdraw(
              Number(money.accountId || data.accounts[0]?.id),
              { amount: Number(money.amount), category: money.category, description: money.description }),
              'Withdrawal successful.')}>Withdraw</button>
          </div>
        </form>

        <form className="panel form" onSubmit={(e) => {
          e.preventDefault();
          run(() => api.transfer({
            fromAccountId: Number(transfer.fromAccountId || data.accounts[0]?.id),
            toAccountId: Number(transfer.toAccountId || data.accounts[1]?.id),
            amount: Number(transfer.amount),
            description: transfer.description
          }), 'Transfer successful.');
        }}>
          <h3>Transfer Money</h3>
          <label>From Account
            <select value={transfer.fromAccountId}
              onChange={(e) => setTransfer({ ...transfer, fromAccountId: e.target.value })}>
              <option value="">Select account</option>{accountOptions}
            </select>
          </label>
          <label>To Account
            <select value={transfer.toAccountId}
              onChange={(e) => setTransfer({ ...transfer, toAccountId: e.target.value })}>
              <option value="">Select account</option>{accountOptions}
            </select>
          </label>
          <label>Amount (₹)<input type="number" min="1" value={transfer.amount}
            onChange={(e) => setTransfer({ ...transfer, amount: e.target.value })} /></label>
          <label>Description<input value={transfer.description}
            onChange={(e) => setTransfer({ ...transfer, description: e.target.value })} /></label>
          <button className="primary">Transfer</button>
        </form>
      </div>

      <div className="panel">
        <h3>Transaction History</h3>
        <input className="search" placeholder="Search by category, description, account…"
               value={search} onChange={(e) => setSearch(e.target.value)} />
        <TransactionTable transactions={filtered} />
      </div>
    </section>
  );
}

function TransactionTable({ transactions }) {
  if (!transactions.length) return <p className="muted">No transactions yet.</p>;
  return (
    <table>
      <thead><tr><th>Date</th><th>Account</th><th>Type</th><th>Category</th><th>Description</th><th>Amount</th><th>Balance After</th></tr></thead>
      <tbody>
        {transactions.map((t) => {
          const credit = t.type === 'DEPOSIT' || t.type === 'TRANSFER_IN';
          return (
            <tr key={t.id}>
              <td>{new Date(t.createdAt).toLocaleDateString('en-IN')}</td>
              <td>{t.account?.accountNumber}</td>
              <td><span className={'badge ' + (credit ? 'credit' : 'debit')}>{t.type}</span></td>
              <td>{t.category}</td>
              <td>{t.description}</td>
              <td className={'money ' + (credit ? 'green' : 'red')}>
                {credit ? '+' : '-'}{formatRupees(t.amount)}
              </td>
              <td className="money">{formatRupees(t.balanceAfter)}</td>
            </tr>
          );
        })}
      </tbody>
    </table>
  );
}

function Loans({ data, run }) {
  const [form, setForm] = useState({
    customerId: '', loanType: 'EDUCATION', principal: 500000, interestRate: 9, tenureMonths: 60
  });
  const [emiResult, setEmiResult] = useState(null);

  async function calculate() {
    try {
      const result = await api.calculateEmi({
        principal: Number(form.principal),
        interestRate: Number(form.interestRate),
        tenureMonths: Number(form.tenureMonths)
      });
      setEmiResult(result);
    } catch (e) {
      alert(e.message);
    }
  }

  return (
    <section>
      <div className="two-col">
        <form className="panel form" onSubmit={(e) => e.preventDefault()}>
          <h3>EMI Calculator &amp; Loan Application</h3>
          <label>Customer
            <select value={form.customerId} onChange={(e) => setForm({ ...form, customerId: e.target.value })}>
              <option value="">Select customer</option>
              {data.customers.map((c) => <option key={c.id} value={c.id}>{c.name}</option>)}
            </select>
          </label>
          <label>Loan Type
            <select value={form.loanType} onChange={(e) => setForm({ ...form, loanType: e.target.value })}>
              {['EDUCATION', 'HOME', 'PERSONAL', 'VEHICLE'].map((t) => <option key={t}>{t}</option>)}
            </select>
          </label>
          <label>Principal (₹)<input type="number" min="1" value={form.principal}
            onChange={(e) => setForm({ ...form, principal: e.target.value })} /></label>
          <label>Interest Rate (% per year)<input type="number" step="0.1" min="0.1" value={form.interestRate}
            onChange={(e) => setForm({ ...form, interestRate: e.target.value })} /></label>
          <label>Tenure (months)<input type="number" min="1" value={form.tenureMonths}
            onChange={(e) => setForm({ ...form, tenureMonths: e.target.value })} /></label>
          <div className="row">
            <button className="ghost" onClick={calculate}>Calculate EMI</button>
            <button className="primary" onClick={() => run(() => api.applyLoan({
              customerId: Number(form.customerId || data.customers[0]?.id),
              loanType: form.loanType,
              principal: Number(form.principal),
              interestRate: Number(form.interestRate),
              tenureMonths: Number(form.tenureMonths)
            }), 'Loan application approved (sample).')}>Apply for Loan</button>
          </div>
          {emiResult && (
            <div className="emi-result">
              <p>Monthly EMI: <strong>{formatRupees(emiResult.emi)}</strong></p>
              <p>Total Interest: {formatRupees(emiResult.totalInterest)}</p>
              <p>Total Payable: {formatRupees(emiResult.totalPayable)}</p>
            </div>
          )}
        </form>

        <div className="panel">
          <h3>EMI Formula</h3>
          <p className="formula">EMI = P × r × (1+r)<sup>n</sup> / ((1+r)<sup>n</sup> − 1)</p>
          <p className="muted">P = principal amount, r = monthly interest rate
            (annual rate ÷ 12 ÷ 100), n = tenure in months.
            The backend calculates this in LoanService.calculateEmi().</p>
        </div>
      </div>

      <div className="panel">
        <h3>All Loans</h3>
        <table>
          <thead><tr><th>Customer</th><th>Type</th><th>Principal</th><th>Rate</th><th>EMI</th><th>Progress</th><th>Status</th><th></th></tr></thead>
          <tbody>
            {data.loans.map((loan) => (
              <tr key={loan.id}>
                <td>{loan.customer?.name}</td>
                <td>{loan.loanType}</td>
                <td className="money">{formatRupees(loan.principal)}</td>
                <td>{loan.interestRate}%</td>
                <td className="money">{formatRupees(loan.emi)}</td>
                <td>
                  <div className="progress">
                    <div style={{ width: Math.min(100, loan.paidMonths / loan.tenureMonths * 100) + '%' }} />
                  </div>
                  <small>{loan.paidMonths} / {loan.tenureMonths} months paid</small>
                </td>
                <td><span className="badge">{loan.status}</span></td>
                <td>{loan.status === 'ACTIVE' && (
                  <button className="ghost small" onClick={() => run(
                    () => api.payEmi(loan.id), 'EMI paid successfully.')}>Pay EMI</button>
                )}</td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    </section>
  );
}

function Cards({ data, run }) {
  const [form, setForm] = useState({ customerId: '', cardType: 'DEBIT', cardLimit: 100000, expiryDate: '12/29' });
  return (
    <section>
      <form className="panel form inline-form" onSubmit={(e) => {
        e.preventDefault();
        run(() => api.createCard({
          customerId: Number(form.customerId || data.customers[0]?.id),
          cardType: form.cardType,
          cardLimit: Number(form.cardLimit),
          expiryDate: form.expiryDate
        }), 'Card issued successfully.');
      }}>
        <h3>Issue New Card</h3>
        <label>Customer
          <select value={form.customerId} onChange={(e) => setForm({ ...form, customerId: e.target.value })}>
            <option value="">Select customer</option>
            {data.customers.map((c) => <option key={c.id} value={c.id}>{c.name}</option>)}
          </select>
        </label>
        <label>Type
          <select value={form.cardType} onChange={(e) => setForm({ ...form, cardType: e.target.value })}>
            <option>DEBIT</option><option>CREDIT</option>
          </select>
        </label>
        <label>Limit (₹)<input type="number" value={form.cardLimit}
          onChange={(e) => setForm({ ...form, cardLimit: e.target.value })} /></label>
        <button className="primary">Issue Card</button>
      </form>

      <div className="cards-grid wide">
        {data.cards.map((card) => (
          <div key={card.id} className={'bank-card ' + (card.frozen ? 'frozen' : '')}>
            <div className="row between">
              <span>{card.cardType} CARD</span>
              <span>{card.frozen ? 'FROZEN' : 'ACTIVE'}</span>
            </div>
            <p className="card-number">{card.maskedNumber}</p>
            <p>{card.customer?.name}</p>
            <p className="muted">Expiry {card.expiryDate} · Used {formatRupees(card.usedAmount)} of {formatRupees(card.cardLimit)}</p>
            <div className="progress">
              <div style={{ width: Math.min(100, card.usedAmount / card.cardLimit * 100) + '%' }} />
            </div>
            <button className="ghost small" onClick={() => run(
              () => api.toggleFreeze(card.id),
              card.frozen ? 'Card unfrozen.' : 'Card frozen.')}>
              {card.frozen ? 'Unfreeze Card' : 'Freeze Card'}
            </button>
          </div>
        ))}
      </div>
    </section>
  );
}

function BudgetGoals({ data, run }) {
  const [budget, setBudget] = useState({ category: '', limitAmount: 5000, spentAmount: 0, month: '2026-12' });
  const [goal, setGoal] = useState({ name: '', targetAmount: 50000, savedAmount: 0, deadline: '2027-12-31' });
  const [addAmounts, setAddAmounts] = useState({});

  return (
    <section>
      <div className="two-col">
        <div className="panel">
          <h3>Monthly Budgets</h3>
          {data.budgets.map((b) => (
            <div key={b.id} className="budget-row">
              <div className="row between">
                <strong>{b.category}</strong>
                <span>{formatRupees(b.spentAmount)} / {formatRupees(b.limitAmount)}</span>
              </div>
              <div className="progress">
                <div className={b.spentAmount > b.limitAmount ? 'over' : ''}
                     style={{ width: Math.min(100, b.spentAmount / b.limitAmount * 100) + '%' }} />
              </div>
            </div>
          ))}
          <form className="form" onSubmit={(e) => {
            e.preventDefault();
            run(() => api.createBudget({
              category: budget.category,
              limitAmount: Number(budget.limitAmount),
              spentAmount: Number(budget.spentAmount),
              month: budget.month
            }), 'Budget added.');
          }}>
            <label>Category<input required value={budget.category}
              onChange={(e) => setBudget({ ...budget, category: e.target.value })} /></label>
            <label>Limit (₹)<input type="number" value={budget.limitAmount}
              onChange={(e) => setBudget({ ...budget, limitAmount: e.target.value })} /></label>
            <label>Spent (₹)<input type="number" value={budget.spentAmount}
              onChange={(e) => setBudget({ ...budget, spentAmount: e.target.value })} /></label>
            <button className="primary">Add Budget</button>
          </form>
        </div>

        <div className="panel">
          <h3>Savings Goals</h3>
          {data.goals.map((g) => (
            <div key={g.id} className="budget-row">
              <div className="row between">
                <strong>{g.name}</strong>
                <span>{formatRupees(g.savedAmount)} / {formatRupees(g.targetAmount)}</span>
              </div>
              <div className="progress">
                <div style={{ width: Math.min(100, g.savedAmount / g.targetAmount * 100) + '%' }} />
              </div>
              <small className="muted">Deadline: {g.deadline}</small>
              <div className="row">
                <input type="number" placeholder="Add ₹" value={addAmounts[g.id] || ''}
                  onChange={(e) => setAddAmounts({ ...addAmounts, [g.id]: e.target.value })} />
                <button className="ghost small" onClick={() => run(
                  () => api.addToGoal(g.id, Number(addAmounts[g.id] || 0)),
                  'Amount added to goal.')}>Add</button>
              </div>
            </div>
          ))}
          <form className="form" onSubmit={(e) => {
            e.preventDefault();
            run(() => api.createGoal({
              name: goal.name,
              targetAmount: Number(goal.targetAmount),
              savedAmount: Number(goal.savedAmount),
              deadline: goal.deadline
            }), 'Goal created.');
          }}>
            <label>Goal Name<input required value={goal.name}
              onChange={(e) => setGoal({ ...goal, name: e.target.value })} /></label>
            <label>Target (₹)<input type="number" value={goal.targetAmount}
              onChange={(e) => setGoal({ ...goal, targetAmount: e.target.value })} /></label>
            <label>Deadline<input type="date" value={goal.deadline}
              onChange={(e) => setGoal({ ...goal, deadline: e.target.value })} /></label>
            <button className="primary">Create Goal</button>
          </form>
        </div>
      </div>
    </section>
  );
}

function Reports({ data }) {
  function exportCsv() {
    const header = 'Date,Account,Type,Category,Description,Amount,Balance After\n';
    const rows = data.transactions.map((t) => [
      new Date(t.createdAt).toISOString(),
      t.account?.accountNumber || '',
      t.type,
      t.category || '',
      '"' + (t.description || '').replaceAll('"', '""') + '"',
      t.amount,
      t.balanceAfter
    ].join(',')).join('\n');
    const blob = new Blob([header + rows], { type: 'text/csv' });
    const url = URL.createObjectURL(blob);
    const link = document.createElement('a');
    link.href = url;
    link.download = 'bank-statement.csv';
    link.click();
    URL.revokeObjectURL(url);
  }

  const income = data.transactions
    .filter((t) => t.type === 'DEPOSIT' || t.type === 'TRANSFER_IN')
    .reduce((sum, t) => sum + t.amount, 0);
  const expenses = data.transactions
    .filter((t) => t.type === 'WITHDRAW' || t.type === 'TRANSFER_OUT')
    .reduce((sum, t) => sum + t.amount, 0);

  return (
    <section>
      <div className="cards-grid">
        <StatCard label="Statement Income" value={formatRupees(income)} tone="green" />
        <StatCard label="Statement Expenses" value={formatRupees(expenses)} tone="red" />
        <StatCard label="Net Cashflow" value={formatRupees(income - expenses)} tone="blue" />
        <StatCard label="Total Transactions" value={data.transactions.length} />
      </div>
      <div className="panel">
        <div className="row between">
          <h3>Account Statement</h3>
          <button className="primary" onClick={exportCsv}>Export CSV</button>
        </div>
        <TransactionTable transactions={data.transactions} />
      </div>
    </section>
  );
}

function HowItWorks() {
  return (
    <section className="panel prose">
      <h3>System Architecture</h3>
      <p><strong>Frontend (React + Vite, port 5173):</strong> pages for Dashboard, Accounts,
        Transactions, Loans, Cards, Budget &amp; Goals and Reports. It calls the backend
        using fetch() from src/api.js and shows charts with Recharts.</p>
      <p><strong>Backend (Spring Boot, port 8080):</strong> layered architecture —
        Controller receives HTTP requests, Service contains business rules
        (balance validation, EMI formula, atomic transfer), Repository talks to the
        database using Spring Data JPA, and Model classes are the database tables.</p>
      <p><strong>Database (H2 in-memory):</strong> tables for customers, accounts,
        transactions, loans, cards, budgets and savings_goals. It runs with zero setup
        and can be switched to MySQL by changing application.properties.</p>
      <h3>Request Flow</h3>
      <p className="formula">React page → fetch() → REST Controller → Service → JPA Repository → Database → JSON response → React re-renders</p>
      <h3>Example: Money Transfer</h3>
      <p>When you transfer money, the frontend sends POST /api/accounts/transfer.
        BankingService.transfer() checks the sender's balance, debits one account,
        credits the other, and saves two transaction rows. The method is
        @Transactional, so if anything fails, everything rolls back — money is
        never lost in between.</p>
    </section>
  );
}
