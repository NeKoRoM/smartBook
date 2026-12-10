package com.google.firebase.database.collection;

import java.util.Comparator;

/* JADX INFO: loaded from: classes11.dex */
public abstract class LLRBValueNode<K, V> implements LLRBNode<K, V> {

    /* JADX INFO: renamed from: a */
    private final Object f90096a;

    /* JADX INFO: renamed from: b */
    private final Object f90097b;

    /* JADX INFO: renamed from: c */
    private LLRBNode f90098c;

    /* JADX INFO: renamed from: d */
    private final LLRBNode f90099d;

    LLRBValueNode(Object obj, Object obj2, LLRBNode lLRBNode, LLRBNode lLRBNode2) {
        this.f90096a = obj;
        this.f90097b = obj2;
        this.f90098c = lLRBNode == null ? LLRBEmptyNode.m83866h() : lLRBNode;
        this.f90099d = lLRBNode2 == null ? LLRBEmptyNode.m83866h() : lLRBNode2;
    }

    /* JADX INFO: renamed from: h */
    private LLRBValueNode m83874h() {
        LLRBNode lLRBNode = this.f90098c;
        LLRBNode lLRBNodeMo83870e = lLRBNode.mo83870e(null, null, m83878o(lLRBNode), null, null);
        LLRBNode lLRBNode2 = this.f90099d;
        return mo83870e(null, null, m83878o(this), lLRBNodeMo83870e, lLRBNode2.mo83870e(null, null, m83878o(lLRBNode2), null, null));
    }

    /* JADX INFO: renamed from: k */
    private LLRBValueNode m83875k() {
        LLRBValueNode<K, V> lLRBValueNodeM83880q = (!this.f90099d.mo83862b() || this.f90098c.mo83862b()) ? this : m83880q();
        if (lLRBValueNodeM83880q.f90098c.mo83862b() && ((LLRBValueNode) lLRBValueNodeM83880q.f90098c).f90098c.mo83862b()) {
            lLRBValueNodeM83880q = lLRBValueNodeM83880q.m83881r();
        }
        return (lLRBValueNodeM83880q.f90098c.mo83862b() && lLRBValueNodeM83880q.f90099d.mo83862b()) ? lLRBValueNodeM83880q.m83874h() : lLRBValueNodeM83880q;
    }

    /* JADX INFO: renamed from: m */
    private LLRBValueNode m83876m() {
        LLRBValueNode lLRBValueNodeM83874h = m83874h();
        return lLRBValueNodeM83874h.getRight().getLeft().mo83862b() ? lLRBValueNodeM83874h.mo83863j(null, null, null, ((LLRBValueNode) lLRBValueNodeM83874h.getRight()).m83881r()).m83880q().m83874h() : lLRBValueNodeM83874h;
    }

    /* JADX INFO: renamed from: n */
    private LLRBValueNode m83877n() {
        LLRBValueNode lLRBValueNodeM83874h = m83874h();
        return lLRBValueNodeM83874h.getLeft().getLeft().mo83862b() ? lLRBValueNodeM83874h.m83881r().m83874h() : lLRBValueNodeM83874h;
    }

    /* JADX INFO: renamed from: o */
    private static LLRBNode.Color m83878o(LLRBNode lLRBNode) {
        return lLRBNode.mo83862b() ? LLRBNode.Color.BLACK : LLRBNode.Color.RED;
    }

    /* JADX INFO: renamed from: p */
    private LLRBNode m83879p() {
        if (this.f90098c.isEmpty()) {
            return LLRBEmptyNode.m83866h();
        }
        LLRBValueNode<K, V> lLRBValueNodeM83876m = (getLeft().mo83862b() || getLeft().getLeft().mo83862b()) ? this : m83876m();
        return lLRBValueNodeM83876m.mo83863j(null, null, ((LLRBValueNode) lLRBValueNodeM83876m.f90098c).m83879p(), null).m83875k();
    }

    /* JADX INFO: renamed from: q */
    private LLRBValueNode m83880q() {
        return (LLRBValueNode) this.f90099d.mo83870e(null, null, mo83864l(), mo83870e(null, null, LLRBNode.Color.RED, null, ((LLRBValueNode) this.f90099d).f90098c), null);
    }

    /* JADX INFO: renamed from: r */
    private LLRBValueNode m83881r() {
        return (LLRBValueNode) this.f90098c.mo83870e(null, null, mo83864l(), null, mo83870e(null, null, LLRBNode.Color.RED, ((LLRBValueNode) this.f90098c).f90099d, null));
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    /* JADX INFO: renamed from: a */
    public void mo83867a(LLRBNode.NodeVisitor nodeVisitor) {
        this.f90098c.mo83867a(nodeVisitor);
        nodeVisitor.mo83873a(this.f90096a, this.f90097b);
        this.f90099d.mo83867a(nodeVisitor);
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    /* JADX INFO: renamed from: c */
    public LLRBNode mo83868c(Object obj, Object obj2, Comparator comparator) {
        LLRBValueNode lLRBValueNodeMo83863j;
        int iCompare = comparator.compare(obj, this.f90096a);
        if (iCompare < 0) {
            lLRBValueNodeMo83863j = mo83863j(null, null, this.f90098c.mo83868c(obj, obj2, comparator), null);
        } else {
            lLRBValueNodeMo83863j = iCompare == 0 ? mo83863j(obj, obj2, null, null) : mo83863j(null, null, null, this.f90099d.mo83868c(obj, obj2, comparator));
        }
        return lLRBValueNodeMo83863j.m83875k();
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    /* JADX INFO: renamed from: d */
    public LLRBNode mo83869d(Object obj, Comparator comparator) {
        LLRBValueNode lLRBValueNodeMo83863j;
        if (comparator.compare(obj, this.f90096a) < 0) {
            LLRBValueNode<K, V> lLRBValueNodeM83876m = (this.f90098c.isEmpty() || this.f90098c.mo83862b() || ((LLRBValueNode) this.f90098c).f90098c.mo83862b()) ? this : m83876m();
            lLRBValueNodeMo83863j = lLRBValueNodeM83876m.mo83863j(null, null, lLRBValueNodeM83876m.f90098c.mo83869d(obj, comparator), null);
        } else {
            LLRBValueNode<K, V> lLRBValueNodeM83881r = this.f90098c.mo83862b() ? m83881r() : this;
            if (!lLRBValueNodeM83881r.f90099d.isEmpty() && !lLRBValueNodeM83881r.f90099d.mo83862b() && !((LLRBValueNode) lLRBValueNodeM83881r.f90099d).f90098c.mo83862b()) {
                lLRBValueNodeM83881r = lLRBValueNodeM83881r.m83877n();
            }
            if (comparator.compare(obj, lLRBValueNodeM83881r.f90096a) == 0) {
                if (lLRBValueNodeM83881r.f90099d.isEmpty()) {
                    return LLRBEmptyNode.m83866h();
                }
                LLRBNode lLRBNodeMo83871f = lLRBValueNodeM83881r.f90099d.mo83871f();
                lLRBValueNodeM83881r = lLRBValueNodeM83881r.mo83863j(lLRBNodeMo83871f.getKey(), lLRBNodeMo83871f.getValue(), null, ((LLRBValueNode) lLRBValueNodeM83881r.f90099d).m83879p());
            }
            lLRBValueNodeMo83863j = lLRBValueNodeM83881r.mo83863j(null, null, null, lLRBValueNodeM83881r.f90099d.mo83869d(obj, comparator));
        }
        return lLRBValueNodeMo83863j.m83875k();
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    /* JADX INFO: renamed from: f */
    public LLRBNode mo83871f() {
        return this.f90098c.isEmpty() ? this : this.f90098c.mo83871f();
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    /* JADX INFO: renamed from: g */
    public LLRBNode mo83872g() {
        return this.f90099d.isEmpty() ? this : this.f90099d.mo83872g();
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    public Object getKey() {
        return this.f90096a;
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    public LLRBNode getLeft() {
        return this.f90098c;
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    public LLRBNode getRight() {
        return this.f90099d;
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    public Object getValue() {
        return this.f90097b;
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public LLRBValueNode mo83870e(Object obj, Object obj2, LLRBNode.Color color, LLRBNode lLRBNode, LLRBNode lLRBNode2) {
        if (obj == null) {
            obj = this.f90096a;
        }
        if (obj2 == null) {
            obj2 = this.f90097b;
        }
        if (lLRBNode == null) {
            lLRBNode = this.f90098c;
        }
        if (lLRBNode2 == null) {
            lLRBNode2 = this.f90099d;
        }
        return color == LLRBNode.Color.RED ? new LLRBRedValueNode(obj, obj2, lLRBNode, lLRBNode2) : new LLRBBlackValueNode(obj, obj2, lLRBNode, lLRBNode2);
    }

    @Override // com.google.firebase.database.collection.LLRBNode
    public boolean isEmpty() {
        return false;
    }

    /* JADX INFO: renamed from: j */
    protected abstract LLRBValueNode mo83863j(Object obj, Object obj2, LLRBNode lLRBNode, LLRBNode lLRBNode2);

    /* JADX INFO: renamed from: l */
    protected abstract LLRBNode.Color mo83864l();

    /* JADX INFO: renamed from: s */
    void mo83865s(LLRBNode lLRBNode) {
        this.f90098c = lLRBNode;
    }
}
