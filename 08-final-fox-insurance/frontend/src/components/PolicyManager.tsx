import { useMemo, useState } from 'react';
import { Pencil, Plus, Search, Trash2, X } from 'lucide-react';
import { policyApi } from '../services/api';
import type { Customer, Policy, PolicyInput, ProductType } from '../types/models';

const empty: PolicyInput = { customerName: '', productType: 'AUTO', coverageAmount: 100000, premium: 800, status: 'ACTIVE' };
const money = new Intl.NumberFormat('en-US', { style: 'currency', currency: 'USD', maximumFractionDigits: 0 });

type Props = { policies: Policy[]; customers: Customer[]; onChanged: () => Promise<void>; };

export default function PolicyManager({ policies, customers, onChanged }: Props) {
  const [query, setQuery] = useState('');
  const [type, setType] = useState<'ALL' | ProductType>('ALL');
  const [editing, setEditing] = useState<Policy | null>(null);
  const [form, setForm] = useState<PolicyInput>(empty);
  const [open, setOpen] = useState(false);
  const [error, setError] = useState('');

  const activeCustomers = customers.filter(c => c.status === 'ACTIVE');
  const visible = useMemo(() => policies.filter(p => {
    const matchesType = type === 'ALL' || p.productType === type;
    const q = query.trim().toLowerCase();
    const matchesQuery = !q || `${p.customerName} ${p.productType} ${p.status}`.toLowerCase().includes(q);
    return matchesType && matchesQuery;
  }), [policies, query, type]);

  function startCreate() {
    const name = activeCustomers.length ? `${activeCustomers[0].firstName} ${activeCustomers[0].lastName}` : '';
    setEditing(null); setForm({ ...empty, customerName: name }); setError(''); setOpen(true);
  }
  function startEdit(p: Policy) { setEditing(p); setForm({ customerName:p.customerName, productType:p.productType, coverageAmount:p.coverageAmount, premium:p.premium, status:p.status }); setError(''); setOpen(true); }

  async function submit(e: React.FormEvent) {
    e.preventDefault(); setError('');
    try { if (editing) await policyApi.update(editing.id, form); else await policyApi.create(form); setOpen(false); await onChanged(); }
    catch (err) { setError(err instanceof Error ? err.message : 'Unable to save policy'); }
  }
  async function remove(p: Policy) {
    if (!confirm(`Delete ${p.productType} policy #${p.id}?`)) return;
    try { await policyApi.remove(p.id); await onChanged(); } catch (err) { setError(err instanceof Error ? err.message : 'Unable to delete policy'); }
  }

  return <section>
    <div className="section-head"><div><p className="eyebrow">POLICY ADMINISTRATION</p><h2>Policies</h2><p>Create and maintain Auto, Home, Travel and Health coverage.</p></div><button className="primary" onClick={startCreate} disabled={!activeCustomers.length}><Plus size={18}/> New policy</button></div>
    {!activeCustomers.length && <div className="notice">Create an ACTIVE customer before adding a policy.</div>}
    <div className="toolbar"><Search size={18}/><input value={query} onChange={e=>setQuery(e.target.value)} placeholder="Search policies..."/><select value={type} onChange={e=>setType(e.target.value as typeof type)}><option>ALL</option><option>AUTO</option><option>HOME</option><option>TRAVEL</option><option>HEALTH</option></select><span>{visible.length} records</span></div>
    {error && <div className="error">{error}</div>}
    <div className="table-wrap"><table><thead><tr><th>Policy</th><th>Customer</th><th>Coverage</th><th>Premium</th><th>Status</th><th></th></tr></thead><tbody>
      {visible.map(p=><tr key={p.id}><td><strong>{p.productType}</strong><small>Policy #{p.id}</small></td><td>{p.customerName}</td><td>{money.format(p.coverageAmount)}</td><td>{money.format(p.premium)}</td><td><span className={`badge ${p.status.toLowerCase()}`}>{p.status}</span></td><td className="actions"><button className="icon" onClick={()=>startEdit(p)} aria-label="Edit"><Pencil size={17}/></button><button className="icon danger" onClick={()=>remove(p)} aria-label="Delete"><Trash2 size={17}/></button></td></tr>)}
    </tbody></table></div>
    {open && <div className="modal-backdrop"><div className="modal"><button className="modal-close" onClick={()=>setOpen(false)}><X/></button><p className="eyebrow">{editing ? 'UPDATE' : 'NEW'} POLICY</p><h3>{editing ? 'Edit policy' : 'Create policy'}</h3><form onSubmit={submit} className="form-grid">
      <label className="wide">Customer<select required value={form.customerName} onChange={e=>setForm({...form,customerName:e.target.value})}>{editing && !activeCustomers.some(c=>`${c.firstName} ${c.lastName}`===form.customerName) && <option>{form.customerName}</option>}{activeCustomers.map(c=><option key={c.id}>{c.firstName} {c.lastName}</option>)}</select></label>
      <label>Product<select value={form.productType} onChange={e=>setForm({...form,productType:e.target.value as ProductType})}><option>AUTO</option><option>HOME</option><option>TRAVEL</option><option>HEALTH</option></select></label>
      <label>Status<select value={form.status} onChange={e=>setForm({...form,status:e.target.value as PolicyInput['status']})}><option>ACTIVE</option><option>INACTIVE</option></select></label>
      <label>Coverage amount<input type="number" min="1" step="1000" required value={form.coverageAmount} onChange={e=>setForm({...form,coverageAmount:Number(e.target.value)})}/></label>
      <label>Annual premium<input type="number" min="1" step="1" required value={form.premium} onChange={e=>setForm({...form,premium:Number(e.target.value)})}/></label>
      {error && <div className="error wide">{error}</div>}<div className="form-actions wide"><button type="button" className="secondary" onClick={()=>setOpen(false)}>Cancel</button><button className="primary">{editing ? 'Save changes' : 'Create policy'}</button></div>
    </form></div></div>}
  </section>;
}
