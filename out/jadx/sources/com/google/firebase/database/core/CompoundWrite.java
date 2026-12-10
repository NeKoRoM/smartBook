package com.google.firebase.database.core;

import com.google.firebase.database.core.utilities.ImmutableTree;
import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.snapshot.ChildKey;
import com.google.firebase.database.snapshot.NamedNode;
import com.google.firebase.database.snapshot.Node;
import com.google.firebase.database.snapshot.NodeUtilities;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
public final class CompoundWrite implements Iterable<Map.Entry<Path, Node>> {

    /* JADX INFO: renamed from: c */
    private static final CompoundWrite f90293c = new CompoundWrite(new ImmutableTree(null));

    /* JADX INFO: renamed from: b */
    private final ImmutableTree f90294b;

    private CompoundWrite(ImmutableTree immutableTree) {
        this.f90294b = immutableTree;
    }

    /* JADX INFO: renamed from: f */
    private Node m84114f(Path path, ImmutableTree immutableTree, Node node) {
        if (immutableTree.getValue() != null) {
            return node.mo84791W(path, (Node) immutableTree.getValue());
        }
        Node node2 = null;
        for (Map.Entry entry : immutableTree.m84550l()) {
            ImmutableTree immutableTree2 = (ImmutableTree) entry.getValue();
            ChildKey childKey = (ChildKey) entry.getKey();
            if (childKey.m84783k()) {
                Utilities.m84588g(immutableTree2.getValue() != null, "Priority writes must always be leaf nodes");
                node2 = (Node) immutableTree2.getValue();
            } else {
                node = m84114f(path.m84188h(childKey), immutableTree2, node);
            }
        }
        return (node.mo84790Q(path).isEmpty() || node2 == null) ? node : node.mo84791W(path.m84188h(ChildKey.m84778h()), node2);
    }

    /* JADX INFO: renamed from: j */
    public static CompoundWrite m84115j() {
        return f90293c;
    }

    /* JADX INFO: renamed from: k */
    public static CompoundWrite m84116k(Map map) {
        ImmutableTree immutableTreeM84541b = ImmutableTree.m84541b();
        for (Map.Entry entry : map.entrySet()) {
            immutableTreeM84541b = immutableTreeM84541b.m84556u((Path) entry.getKey(), new ImmutableTree((Node) entry.getValue()));
        }
        return new CompoundWrite(immutableTreeM84541b);
    }

    /* JADX INFO: renamed from: l */
    public static CompoundWrite m84117l(Map map) {
        ImmutableTree immutableTreeM84541b = ImmutableTree.m84541b();
        for (Map.Entry entry : map.entrySet()) {
            immutableTreeM84541b = immutableTreeM84541b.m84556u(new Path((String) entry.getKey()), new ImmutableTree(NodeUtilities.m84869a(entry.getValue())));
        }
        return new CompoundWrite(immutableTreeM84541b);
    }

    /* JADX INFO: renamed from: a */
    public CompoundWrite m84118a(Path path, Node node) {
        if (path.isEmpty()) {
            return new CompoundWrite(new ImmutableTree(node));
        }
        Path pathM84545e = this.f90294b.m84545e(path);
        if (pathM84545e == null) {
            return new CompoundWrite(this.f90294b.m84556u(path, new ImmutableTree(node)));
        }
        Path pathM84185s = Path.m84185s(pathM84545e, path);
        Node node2 = (Node) this.f90294b.m84548j(pathM84545e);
        ChildKey childKeyM84191l = pathM84185s.m84191l();
        if (childKeyM84191l != null && childKeyM84191l.m84783k() && node2.mo84790Q(pathM84185s.m84193p()).isEmpty()) {
            return this;
        }
        return new CompoundWrite(this.f90294b.m84555s(pathM84545e, node2.mo84791W(pathM84185s, node)));
    }

    /* JADX INFO: renamed from: b */
    public CompoundWrite m84119b(ChildKey childKey, Node node) {
        return m84118a(new Path(childKey), node);
    }

    /* JADX INFO: renamed from: d */
    public CompoundWrite m84120d(final Path path, CompoundWrite compoundWrite) {
        return (CompoundWrite) compoundWrite.f90294b.m84546g(this, new ImmutableTree.TreeVisitor<Node, CompoundWrite>() { // from class: com.google.firebase.database.core.CompoundWrite.1
            @Override // com.google.firebase.database.core.utilities.ImmutableTree.TreeVisitor
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public CompoundWrite mo83823a(Path path2, Node node, CompoundWrite compoundWrite2) {
                return compoundWrite2.m84118a(path.m84187g(path2), node);
            }
        });
    }

    /* JADX INFO: renamed from: e */
    public Node m84121e(Node node) {
        return m84114f(Path.m84184m(), this.f90294b, node);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != CompoundWrite.class) {
            return false;
        }
        return ((CompoundWrite) obj).m84126o(true).equals(m84126o(true));
    }

    /* JADX INFO: renamed from: g */
    public CompoundWrite m84122g(Path path) {
        if (path.isEmpty()) {
            return this;
        }
        Node nodeM84125n = m84125n(path);
        return nodeM84125n != null ? new CompoundWrite(new ImmutableTree(nodeM84125n)) : new CompoundWrite(this.f90294b.m84557v(path));
    }

    /* JADX INFO: renamed from: h */
    public Map m84123h() {
        HashMap map = new HashMap();
        for (Map.Entry entry : this.f90294b.m84550l()) {
            map.put((ChildKey) entry.getKey(), new CompoundWrite((ImmutableTree) entry.getValue()));
        }
        return map;
    }

    public int hashCode() {
        return m84126o(true).hashCode();
    }

    public boolean isEmpty() {
        return this.f90294b.isEmpty();
    }

    @Override // java.lang.Iterable
    public Iterator<Map.Entry<Path, Node>> iterator() {
        return this.f90294b.iterator();
    }

    /* JADX INFO: renamed from: m */
    public List m84124m() {
        ArrayList arrayList = new ArrayList();
        if (this.f90294b.getValue() != null) {
            for (NamedNode namedNode : (Node) this.f90294b.getValue()) {
                arrayList.add(new NamedNode(namedNode.m84866c(), namedNode.m84867d()));
            }
        } else {
            for (Map.Entry entry : this.f90294b.m84550l()) {
                ImmutableTree immutableTree = (ImmutableTree) entry.getValue();
                if (immutableTree.getValue() != null) {
                    arrayList.add(new NamedNode((ChildKey) entry.getKey(), (Node) immutableTree.getValue()));
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: n */
    public Node m84125n(Path path) {
        Path pathM84545e = this.f90294b.m84545e(path);
        if (pathM84545e != null) {
            return ((Node) this.f90294b.m84548j(pathM84545e)).mo84790Q(Path.m84185s(pathM84545e, path));
        }
        return null;
    }

    /* JADX INFO: renamed from: o */
    public Map m84126o(final boolean z2) {
        final HashMap map = new HashMap();
        this.f90294b.m84547h(new ImmutableTree.TreeVisitor<Node, Void>() { // from class: com.google.firebase.database.core.CompoundWrite.2
            @Override // com.google.firebase.database.core.utilities.ImmutableTree.TreeVisitor
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Void mo83823a(Path path, Node node, Void r4) {
                map.put(path.m84195v(), node.mo84799k0(z2));
                return null;
            }
        });
        return map;
    }

    /* JADX INFO: renamed from: p */
    public boolean m84127p(Path path) {
        return m84125n(path) != null;
    }

    /* JADX INFO: renamed from: s */
    public CompoundWrite m84128s(Path path) {
        return path.isEmpty() ? f90293c : new CompoundWrite(this.f90294b.m84556u(path, ImmutableTree.m84541b()));
    }

    public String toString() {
        return "CompoundWrite{" + m84126o(true).toString() + "}";
    }

    /* JADX INFO: renamed from: u */
    public Node m84129u() {
        return (Node) this.f90294b.getValue();
    }
}
