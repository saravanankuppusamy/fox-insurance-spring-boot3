import { useMemo, useState } from 'react';
import { Pencil, Plus, Search, Trash2, X } from 'lucide-react';
import { customerApi } from '../services/api';
import type { Customer, CustomerInput } from '../types/models';

const empty: CustomerInput = { firstName: '', lastName: '', email: '', phone: '', status: 'ACTIVE' };

type Props = {
  customers: Customer[];
  onChanged: () => Promise<void>;
};

export default function CustomerManager({ customers, onChanged }: Props) {
  const [query, setQuery] = useState('');
  const [editing, setEditing] = useState<Customer | null>(null);
  const [form, setForm] = useState<CustomerInput>(empty);
  const [open, setOpen] = useState(false);
  const [error, setError] = useState('');

  const visible = useMemo(() => {
    const q = query.trim().toLowerCase();
    if (!q) return customers;
    return customers.filter(c => `${c.firstName} ${c.lastName} ${c.email} ${c.phone}`.toLowerCase().includes(q));
  }, [customers, query]);

  function startCreate() {
    setEditing(null); setForm(empty); setError(''); setOpen(true);
  }

  function startEdit(c: Customer) {
    setEditing(c);
    setForm({ firstName: c.firstName, lastName: c.lastName, email: c.email, phone: c.phone ?? '', status: c.status });
    setError(''); setOpen(true);
  }

  async function submit(e: React.FormEvent) {
    e.preventDefault(); setError('');
    try {
      if (editing) await customerApi.update(editing.id, form);
      else await customerApi.create(form);
      setOpen(false); await onChanged();
    } catch (err) { setError(err instanceof Error ? err.message : 'Unable to save customer'); }
  }

  async function remove(c: Customer) {
    if (!confirm(`Delete customer ${c.firstName} ${c.lastName}?`)) return;
    try { await customerApi.remove(c.id); await onChanged(); }
    catch (err) { setError(err instanceof Error ? err.message : 'Unable to delete customer'); }
  }

  return <section>
    <div className="section-head">
      <div><p className="eyebrow">CUSTOMER DIRECTORY</p><h2>Customers</h2><p>Manage policyholders and contact information.</p></div>
      <button className="primary" onClick={startCreate}><Plus size={18}/> Add customer</button>
    </div>
    <div className="toolbar"><Search size={18}/><input value={query} onChange={e => setQuery(e.target.value)} placeholder="Search customers..."/><span>{visible.length} records</span></div>
    {error && <div className="error">{error}</div>}
    <div className="table-wrap"><table><thead><tr><th>Name</th><th>Email</th><th>Phone</th><th>Status</th><th></th></tr></thead><tbody>
      {visible.map(c => <tr key={c.id}><td><strong>{c.firstName} {c.lastName}</strong><small>Customer #{c.id}</small></td><td>{c.email}</td><td>{c.phone || '—'}</td><td><span className={`badge ${c.status.toLowerCase()}`}>{c.status}</span></td><td className="actions"><button className="icon" onClick={() => startEdit(c)} aria-label="Edit"><Pencil size={17}/></button><button className="icon danger" onClick={() => remove(c)} aria-label="Delete"><Trash2 size={17}/></button></td></tr>)}
    </tbody></table></div>
    {open && <div className="modal-backdrop"><div className="modal"><button className="modal-close" onClick={() => setOpen(false)}><X/></button><p className="eyebrow">{editing ? 'UPDATE' : 'NEW'} CUSTOMER</p><h3>{editing ? 'Edit customer' : 'Create customer'}</h3><form onSubmit={submit} className="form-grid">
      <label>First name<input required value={form.firstName} onChange={e=>setForm({...form,firstName:e.target.value})}/></label>
      <label>Last name<input required value={form.lastName} onChange={e=>setForm({...form,lastName:e.target.value})}/></label>
      <label className="wide">Email<input type="email" required value={form.email} onChange={e=>setForm({...form,email:e.target.value})}/></label>
      <label>Phone<input value={form.phone} onChange={e=>setForm({...form,phone:e.target.value})}/></label>
      <label>Status<select value={form.status} onChange={e=>setForm({...form,status:e.target.value as CustomerInput['status']})}><option>ACTIVE</option><option>INACTIVE</option></select></label>
      {error && <div className="error wide">{error}</div>}<div className="form-actions wide"><button type="button" className="secondary" onClick={()=>setOpen(false)}>Cancel</button><button className="primary">{editing ? 'Save changes' : 'Create customer'}</button></div>
    </form></div></div>}
  </section>;
}
