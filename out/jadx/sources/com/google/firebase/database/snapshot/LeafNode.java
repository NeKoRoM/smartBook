package com.google.firebase.database.snapshot;

import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.snapshot.LeafNode;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes9.dex */
public abstract class LeafNode<T extends LeafNode> implements Node {

    /* JADX INFO: renamed from: b */
    protected final Node f90839b;

    /* JADX INFO: renamed from: c */
    private String f90840c;

    /* JADX INFO: renamed from: com.google.firebase.database.snapshot.LeafNode$1 */
    /* JADX INFO: loaded from: classes10.dex */
    static /* synthetic */ class C120361 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f90841a;

        static {
            int[] iArr = new int[Node.HashVersion.values().length];
            f90841a = iArr;
            try {
                iArr[Node.HashVersion.V1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f90841a[Node.HashVersion.V2.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    protected enum LeafType {
        DeferredValue,
        Boolean,
        Number,
        String
    }

    LeafNode(Node node) {
        this.f90839b = node;
    }

    /* JADX INFO: renamed from: b */
    private static int m84857b(LongNode longNode, DoubleNode doubleNode) {
        return Double.valueOf(((Long) longNode.getValue()).longValue()).compareTo((Double) doubleNode.getValue());
    }

    @Override // com.google.firebase.database.snapshot.Node
    /* JADX INFO: renamed from: F0 */
    public boolean mo84786F0() {
        return true;
    }

    @Override // com.google.firebase.database.snapshot.Node
    /* JADX INFO: renamed from: J */
    public int mo84787J() {
        return 0;
    }

    @Override // com.google.firebase.database.snapshot.Node
    /* JADX INFO: renamed from: K */
    public Node mo84788K() {
        return this.f90839b;
    }

    @Override // com.google.firebase.database.snapshot.Node
    /* JADX INFO: renamed from: M0 */
    public Iterator mo84789M0() {
        return Collections.emptyList().iterator();
    }

    @Override // com.google.firebase.database.snapshot.Node
    /* JADX INFO: renamed from: Q */
    public Node mo84790Q(Path path) {
        if (path.isEmpty()) {
            return this;
        }
        return path.m84192n().m84783k() ? this.f90839b : EmptyNode.m84834k();
    }

    @Override // com.google.firebase.database.snapshot.Node
    /* JADX INFO: renamed from: W */
    public Node mo84791W(Path path, Node node) {
        ChildKey childKeyM84192n = path.m84192n();
        if (childKeyM84192n == null) {
            return node;
        }
        if (node.isEmpty() && !childKeyM84192n.m84783k()) {
            return this;
        }
        boolean z2 = true;
        if (path.m84192n().m84783k() && path.size() != 1) {
            z2 = false;
        }
        Utilities.m84587f(z2);
        return mo84798j0(childKeyM84192n, EmptyNode.m84834k().mo84791W(path.m84194u(), node));
    }

    /* JADX INFO: renamed from: a */
    protected abstract int mo84770a(LeafNode leafNode);

    @Override // com.google.firebase.database.snapshot.Node
    /* JADX INFO: renamed from: b0 */
    public Node mo84793b0(ChildKey childKey) {
        return childKey.m84783k() ? this.f90839b : EmptyNode.m84834k();
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public int compareTo(Node node) {
        if (node.isEmpty()) {
            return 1;
        }
        if (node instanceof ChildrenNode) {
            return -1;
        }
        Utilities.m84588g(node.mo84786F0(), "Node is not leaf node!");
        if ((this instanceof LongNode) && (node instanceof DoubleNode)) {
            return m84857b((LongNode) this, (DoubleNode) node);
        }
        return ((this instanceof DoubleNode) && (node instanceof LongNode)) ? m84857b((LongNode) node, (DoubleNode) this) * (-1) : m84860h((LeafNode) node);
    }

    /* JADX INFO: renamed from: e */
    protected abstract LeafType mo84771e();

    /* JADX INFO: renamed from: g */
    protected String m84859g(Node.HashVersion hashVersion) {
        int i3 = C120361.f90841a[hashVersion.ordinal()];
        if (i3 != 1 && i3 != 2) {
            throw new IllegalArgumentException("Unknown hash version: " + hashVersion);
        }
        if (this.f90839b.isEmpty()) {
            return "";
        }
        return "priority:" + this.f90839b.mo84769Y(hashVersion) + StringUtils.PROCESS_POSTFIX_DELIMITER;
    }

    @Override // com.google.firebase.database.snapshot.Node
    public String getHash() {
        if (this.f90840c == null) {
            this.f90840c = Utilities.m84590i(mo84769Y(Node.HashVersion.V1));
        }
        return this.f90840c;
    }

    /* JADX INFO: renamed from: h */
    protected int m84860h(LeafNode leafNode) {
        LeafType leafTypeMo84771e = mo84771e();
        LeafType leafTypeMo84771e2 = leafNode.mo84771e();
        return leafTypeMo84771e.equals(leafTypeMo84771e2) ? mo84770a(leafNode) : leafTypeMo84771e.compareTo(leafTypeMo84771e2);
    }

    @Override // com.google.firebase.database.snapshot.Node
    public boolean isEmpty() {
        return false;
    }

    @Override // java.lang.Iterable
    public Iterator<NamedNode> iterator() {
        return Collections.emptyList().iterator();
    }

    @Override // com.google.firebase.database.snapshot.Node
    /* JADX INFO: renamed from: j0 */
    public Node mo84798j0(ChildKey childKey, Node node) {
        if (childKey.m84783k()) {
            return mo84768V0(node);
        }
        return node.isEmpty() ? this : EmptyNode.m84834k().mo84798j0(childKey, node).mo84768V0(this.f90839b);
    }

    @Override // com.google.firebase.database.snapshot.Node
    /* JADX INFO: renamed from: k0 */
    public Object mo84799k0(boolean z2) {
        if (!z2 || this.f90839b.isEmpty()) {
            return getValue();
        }
        HashMap map = new HashMap();
        map.put(".value", getValue());
        map.put(".priority", this.f90839b.getValue());
        return map;
    }

    @Override // com.google.firebase.database.snapshot.Node
    /* JADX INFO: renamed from: m1 */
    public boolean mo84800m1(ChildKey childKey) {
        return false;
    }

    @Override // com.google.firebase.database.snapshot.Node
    /* JADX INFO: renamed from: s0 */
    public ChildKey mo84801s0(ChildKey childKey) {
        return null;
    }

    public String toString() {
        String string = mo84799k0(true).toString();
        if (string.length() <= 100) {
            return string;
        }
        return string.substring(0, 100) + "...";
    }
}
