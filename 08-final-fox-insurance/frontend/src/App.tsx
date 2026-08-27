import { useCallback, useEffect, useMemo, useState } from 'react';
import { BadgeDollarSign, LogIn, RefreshCw, ShieldCheck, Users } from 'lucide-react';
import CustomerManager from './components/CustomerManager';
import PolicyManager from './components/PolicyManager';
import { customerApi, policyApi, setCredentials } from './services/api';
import type { Customer, Policy } from './types/models';

export default function App() {
  const [tab, setTab] = useState<'customers'|'policies'>('customers');
  const [customers, setCustomers] = useState<Customer[]>([]);
  const [policies, setPolicies] = useState<Policy[]>([]);
  const [username, setUsername] = useState('agent');
  const [password, setPassword] = useState('agent123');
  const [connected, setConnected] = useState(false);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState('');

  const loadAll = useCallback(async () => {
    setLoading(true); setError(''); setCredentials(username, password);
    try {
      const [cs, ps] = await Promise.all([customerApi.list(), policyApi.list()]);
      setCustomers(cs); setPolicies(ps); setConnected(true);
    } catch (err) {
      setConnected(false); setError(err instanceof Error ? err.message : 'Unable to connect to Spring Boot API');
    } finally { setLoading(false); }
  }, [username, password]);

  useEffect(() => { loadAll(); }, []); // intentional initial demo login

  const stats = useMemo(() => ({
    customers: customers.length,
    policies: policies.length,
    active: policies.filter(p=>p.status==='ACTIVE').length,
    premium: policies.reduce((sum,p)=>sum+p.premium,0)
  }), [customers, policies]);

  return <div className="app-shell">
    <header className="topbar"><div className="brand"><div className="fox-mark">FOX</div><div><strong>Fox Insurance</strong><span>Customer & Policy Portal</span></div></div><div className={`connection ${connected?'ok':''}`}><span></span>{connected?'Spring Boot API connected':'API disconnected'}</div></header>
    <main>
      <section className="hero"><div><p className="eyebrow">SPRING BOOT 3 + REACT CAPSTONE</p><h1>Insurance operations, simplified.</h1><p>One training application for customer and policy CRUD workflows.</p></div><ShieldCheck size={72}/></section>
      <div className="stats"><article><Users/><div><span>Customers</span><strong>{stats.customers}</strong></div></article><article><BadgeDollarSign/><div><span>Policies</span><strong>{stats.policies}</strong></div></article><article><ShieldCheck/><div><span>Active policies</span><strong>{stats.active}</strong></div></article><article><BadgeDollarSign/><div><span>Annual premium</span><strong>${stats.premium.toLocaleString()}</strong></div></article></div>
      <section className="auth-panel"><div><LogIn size={20}/><strong>Demo API credentials</strong></div><label>User<input value={username} onChange={e=>setUsername(e.target.value)}/></label><label>Password<input type="password" value={password} onChange={e=>setPassword(e.target.value)}/></label><button className="secondary" onClick={loadAll} disabled={loading}><RefreshCw size={17}/>{loading?' Connecting...':' Connect / Refresh'}</button></section>
      {error && <div className="error banner">{error}. Start Lab 08 on port 8080 and verify the credentials.</div>}
      <nav className="tabs"><button className={tab==='customers'?'active':''} onClick={()=>setTab('customers')}><Users size={18}/> Customers</button><button className={tab==='policies'?'active':''} onClick={()=>setTab('policies')}><ShieldCheck size={18}/> Policies</button></nav>
      {tab==='customers' ? <CustomerManager customers={customers} onChanged={loadAll}/> : <PolicyManager policies={policies} customers={customers} onChanged={loadAll}/>} 
    </main>
    <footer>Fox Insurance Training App · React + TypeScript + Vite · Spring Boot 3 REST API</footer>
  </div>;
}
