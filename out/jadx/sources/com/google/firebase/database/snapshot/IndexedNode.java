package com.google.firebase.database.snapshot;

import com.google.android.gms.common.internal.Objects;
import com.google.firebase.database.collection.ImmutableSortedSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: loaded from: classes8.dex */
public class IndexedNode implements Iterable<NamedNode> {

    /* JADX INFO: renamed from: f */
    private static final ImmutableSortedSet f90834f = new ImmutableSortedSet(Collections.emptyList(), null);

    /* JADX INFO: renamed from: b */
    private final Node f90835b;

    /* JADX INFO: renamed from: c */
    private ImmutableSortedSet f90836c;

    /* JADX INFO: renamed from: d */
    private final Index f90837d;

    private IndexedNode(Node node, Index index) {
        this.f90837d = index;
        this.f90835b = node;
        this.f90836c = null;
    }

    private IndexedNode(Node node, Index index, ImmutableSortedSet immutableSortedSet) {
        this.f90837d = index;
        this.f90835b = node;
        this.f90836c = immutableSortedSet;
    }

    /* JADX INFO: renamed from: b */
    private void m84844b() {
        if (this.f90836c == null) {
            if (this.f90837d.equals(KeyIndex.m84855j())) {
                this.f90836c = f90834f;
                return;
            }
            ArrayList arrayList = new ArrayList();
            boolean z2 = false;
            for (NamedNode namedNode : this.f90835b) {
                z2 = z2 || this.f90837d.mo84840e(namedNode.m84867d());
                arrayList.add(new NamedNode(namedNode.m84866c(), namedNode.m84867d()));
            }
            if (z2) {
                this.f90836c = new ImmutableSortedSet(arrayList, this.f90837d);
            } else {
                this.f90836c = f90834f;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static IndexedNode m84845d(Node node) {
        return new IndexedNode(node, PriorityIndex.m84873j());
    }

    /* JADX INFO: renamed from: e */
    public static IndexedNode m84846e(Node node, Index index) {
        return new IndexedNode(node, index);
    }

    /* JADX INFO: renamed from: M0 */
    public Iterator m84847M0() {
        m84844b();
        return Objects.equal(this.f90836c, f90834f) ? this.f90835b.mo84789M0() : this.f90836c.m83856M0();
    }

    /* JADX INFO: renamed from: f */
    public NamedNode m84848f() {
        if (!(this.f90835b instanceof ChildrenNode)) {
            return null;
        }
        m84844b();
        if (!Objects.equal(this.f90836c, f90834f)) {
            return (NamedNode) this.f90836c.m83858d();
        }
        ChildKey childKeyM84796g = ((ChildrenNode) this.f90835b).m84796g();
        return new NamedNode(childKeyM84796g, this.f90835b.mo84793b0(childKeyM84796g));
    }

    /* JADX INFO: renamed from: g */
    public NamedNode m84849g() {
        if (!(this.f90835b instanceof ChildrenNode)) {
            return null;
        }
        m84844b();
        if (!Objects.equal(this.f90836c, f90834f)) {
            return (NamedNode) this.f90836c.m83857b();
        }
        ChildKey childKeyM84797h = ((ChildrenNode) this.f90835b).m84797h();
        return new NamedNode(childKeyM84797h, this.f90835b.mo84793b0(childKeyM84797h));
    }

    /* JADX INFO: renamed from: h */
    public Node m84850h() {
        return this.f90835b;
    }

    @Override // java.lang.Iterable
    public Iterator<NamedNode> iterator() {
        m84844b();
        return Objects.equal(this.f90836c, f90834f) ? this.f90835b.iterator() : this.f90836c.iterator();
    }

    /* JADX INFO: renamed from: j */
    public ChildKey m84851j(ChildKey childKey, Node node, Index index) {
        if (!this.f90837d.equals(KeyIndex.m84855j()) && !this.f90837d.equals(index)) {
            throw new IllegalArgumentException("Index not available in IndexedNode!");
        }
        m84844b();
        if (Objects.equal(this.f90836c, f90834f)) {
            return this.f90835b.mo84801s0(childKey);
        }
        NamedNode namedNode = (NamedNode) this.f90836c.m83859e(new NamedNode(childKey, node));
        if (namedNode != null) {
            return namedNode.m84866c();
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public boolean m84852k(Index index) {
        return this.f90837d == index;
    }

    /* JADX INFO: renamed from: l */
    public IndexedNode m84853l(ChildKey childKey, Node node) {
        Node nodeMo84798j0 = this.f90835b.mo84798j0(childKey, node);
        ImmutableSortedSet immutableSortedSet = this.f90836c;
        ImmutableSortedSet immutableSortedSet2 = f90834f;
        if (Objects.equal(immutableSortedSet, immutableSortedSet2) && !this.f90837d.mo84840e(node)) {
            return new IndexedNode(nodeMo84798j0, this.f90837d, immutableSortedSet2);
        }
        ImmutableSortedSet immutableSortedSet3 = this.f90836c;
        if (immutableSortedSet3 == null || Objects.equal(immutableSortedSet3, immutableSortedSet2)) {
            return new IndexedNode(nodeMo84798j0, this.f90837d, null);
        }
        ImmutableSortedSet immutableSortedSetM83861g = this.f90836c.m83861g(new NamedNode(childKey, this.f90835b.mo84793b0(childKey)));
        if (!node.isEmpty()) {
            immutableSortedSetM83861g = immutableSortedSetM83861g.m83860f(new NamedNode(childKey, node));
        }
        return new IndexedNode(nodeMo84798j0, this.f90837d, immutableSortedSetM83861g);
    }

    /* JADX INFO: renamed from: m */
    public IndexedNode m84854m(Node node) {
        return new IndexedNode(this.f90835b.mo84768V0(node), this.f90837d, this.f90836c);
    }
}
