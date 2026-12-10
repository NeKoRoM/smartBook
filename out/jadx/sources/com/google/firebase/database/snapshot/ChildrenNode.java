package com.google.firebase.database.snapshot;

import com.google.firebase.database.collection.ImmutableSortedMap;
import com.google.firebase.database.collection.LLRBNode;
import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.utilities.Utilities;
import com.json.C14170v8;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class ChildrenNode implements Node {

    /* JADX INFO: renamed from: f */
    public static Comparator f90811f = new Comparator<ChildKey>() { // from class: com.google.firebase.database.snapshot.ChildrenNode.1
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(ChildKey childKey, ChildKey childKey2) {
            return childKey.compareTo(childKey2);
        }
    };

    /* JADX INFO: renamed from: b */
    private final ImmutableSortedMap f90812b;

    /* JADX INFO: renamed from: c */
    private final Node f90813c;

    /* JADX INFO: renamed from: d */
    private String f90814d;

    /* JADX INFO: loaded from: classes9.dex */
    public static abstract class ChildVisitor extends LLRBNode.NodeVisitor<ChildKey, Node> {
        /* JADX INFO: renamed from: b */
        public abstract void mo84310b(ChildKey childKey, Node node);

        @Override // com.google.firebase.database.collection.LLRBNode.NodeVisitor
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void mo83873a(ChildKey childKey, Node node) {
            mo84310b(childKey, node);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static class NamedNodeIterator implements Iterator<NamedNode> {

        /* JADX INFO: renamed from: b */
        private final Iterator f90818b;

        public NamedNodeIterator(Iterator it) {
            this.f90818b = it;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public NamedNode next() {
            Map.Entry entry = (Map.Entry) this.f90818b.next();
            return new NamedNode((ChildKey) entry.getKey(), (Node) entry.getValue());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f90818b.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f90818b.remove();
        }
    }

    protected ChildrenNode() {
        this.f90814d = null;
        this.f90812b = ImmutableSortedMap.Builder.m83850c(f90811f);
        this.f90813c = PriorityUtilities.m84875a();
    }

    protected ChildrenNode(ImmutableSortedMap immutableSortedMap, Node node) {
        this.f90814d = null;
        if (immutableSortedMap.isEmpty() && !node.isEmpty()) {
            throw new IllegalArgumentException("Can't create empty ChildrenNode with priority!");
        }
        this.f90813c = node;
        this.f90812b = immutableSortedMap;
    }

    /* JADX INFO: renamed from: a */
    private static void m84784a(StringBuilder sb, int i3) {
        for (int i4 = 0; i4 < i3; i4++) {
            sb.append(" ");
        }
    }

    /* JADX INFO: renamed from: j */
    private void m84785j(StringBuilder sb, int i3) {
        if (this.f90812b.isEmpty() && this.f90813c.isEmpty()) {
            sb.append("{ }");
            return;
        }
        sb.append("{\n");
        for (Map.Entry entry : this.f90812b) {
            int i4 = i3 + 2;
            m84784a(sb, i4);
            sb.append(((ChildKey) entry.getKey()).m84779b());
            sb.append(C14170v8.i.f104242b);
            if (entry.getValue() instanceof ChildrenNode) {
                ((ChildrenNode) entry.getValue()).m84785j(sb, i4);
            } else {
                sb.append(((Node) entry.getValue()).toString());
            }
            sb.append("\n");
        }
        if (!this.f90813c.isEmpty()) {
            m84784a(sb, i3 + 2);
            sb.append(".priority=");
            sb.append(this.f90813c.toString());
            sb.append("\n");
        }
        m84784a(sb, i3);
        sb.append("}");
    }

    @Override // com.google.firebase.database.snapshot.Node
    /* JADX INFO: renamed from: F0 */
    public boolean mo84786F0() {
        return false;
    }

    @Override // com.google.firebase.database.snapshot.Node
    /* JADX INFO: renamed from: J */
    public int mo84787J() {
        return this.f90812b.size();
    }

    @Override // com.google.firebase.database.snapshot.Node
    /* JADX INFO: renamed from: K */
    public Node mo84788K() {
        return this.f90813c;
    }

    @Override // com.google.firebase.database.snapshot.Node
    /* JADX INFO: renamed from: M0 */
    public Iterator mo84789M0() {
        return new NamedNodeIterator(this.f90812b.mo83837M0());
    }

    @Override // com.google.firebase.database.snapshot.Node
    /* JADX INFO: renamed from: Q */
    public Node mo84790Q(Path path) {
        ChildKey childKeyM84192n = path.m84192n();
        return childKeyM84192n == null ? this : mo84793b0(childKeyM84192n).mo84790Q(path.m84194u());
    }

    @Override // com.google.firebase.database.snapshot.Node
    /* JADX INFO: renamed from: V0 */
    public Node mo84768V0(Node node) {
        return this.f90812b.isEmpty() ? EmptyNode.m84834k() : new ChildrenNode(this.f90812b, node);
    }

    @Override // com.google.firebase.database.snapshot.Node
    /* JADX INFO: renamed from: W */
    public Node mo84791W(Path path, Node node) {
        ChildKey childKeyM84192n = path.m84192n();
        if (childKeyM84192n == null) {
            return node;
        }
        if (!childKeyM84192n.m84783k()) {
            return mo84798j0(childKeyM84192n, mo84793b0(childKeyM84192n).mo84791W(path.m84194u(), node));
        }
        Utilities.m84587f(PriorityUtilities.m84876b(node));
        return mo84768V0(node);
    }

    @Override // com.google.firebase.database.snapshot.Node
    /* JADX INFO: renamed from: Y */
    public String mo84769Y(Node.HashVersion hashVersion) {
        boolean z2;
        Node.HashVersion hashVersion2 = Node.HashVersion.V1;
        if (hashVersion != hashVersion2) {
            throw new IllegalArgumentException("Hashes on children nodes only supported for V1");
        }
        StringBuilder sb = new StringBuilder();
        if (!this.f90813c.isEmpty()) {
            sb.append("priority:");
            sb.append(this.f90813c.mo84769Y(hashVersion2));
            sb.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
        }
        ArrayList<NamedNode> arrayList = new ArrayList();
        Iterator<NamedNode> it = iterator();
        loop0: while (true) {
            while (true) {
                if (!it.hasNext()) {
                    break loop0;
                }
                NamedNode next = it.next();
                arrayList.add(next);
                z2 = z2 || !next.m84867d().mo84788K().isEmpty();
            }
        }
        if (z2) {
            Collections.sort(arrayList, PriorityIndex.m84873j());
        }
        for (NamedNode namedNode : arrayList) {
            String hash = namedNode.m84867d().getHash();
            if (!hash.equals("")) {
                sb.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
                sb.append(namedNode.m84866c().m84779b());
                sb.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
                sb.append(hash);
            }
        }
        return sb.toString();
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b */
    public int compareTo(Node node) {
        if (isEmpty()) {
            return node.isEmpty() ? 0 : -1;
        }
        if (node.mo84786F0() || node.isEmpty()) {
            return 1;
        }
        return node == Node.f90852r8 ? -1 : 0;
    }

    @Override // com.google.firebase.database.snapshot.Node
    /* JADX INFO: renamed from: b0 */
    public Node mo84793b0(ChildKey childKey) {
        if (!childKey.m84783k() || this.f90813c.isEmpty()) {
            return this.f90812b.mo83838a(childKey) ? (Node) this.f90812b.mo83839b(childKey) : EmptyNode.m84834k();
        }
        return this.f90813c;
    }

    /* JADX INFO: renamed from: d */
    public void m84794d(ChildVisitor childVisitor) {
        m84795e(childVisitor, false);
    }

    /* JADX INFO: renamed from: e */
    public void m84795e(final ChildVisitor childVisitor, boolean z2) {
        if (!z2 || mo84788K().isEmpty()) {
            this.f90812b.mo83844h(childVisitor);
        } else {
            this.f90812b.mo83844h(new LLRBNode.NodeVisitor<ChildKey, Node>() { // from class: com.google.firebase.database.snapshot.ChildrenNode.2

                /* JADX INFO: renamed from: a */
                boolean f90815a = false;

                @Override // com.google.firebase.database.collection.LLRBNode.NodeVisitor
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public void mo83873a(ChildKey childKey, Node node) {
                    if (!this.f90815a && childKey.compareTo(ChildKey.m84778h()) > 0) {
                        this.f90815a = true;
                        childVisitor.mo84310b(ChildKey.m84778h(), ChildrenNode.this.mo84788K());
                    }
                    childVisitor.mo84310b(childKey, node);
                }
            });
        }
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ChildrenNode)) {
            return false;
        }
        ChildrenNode childrenNode = (ChildrenNode) obj;
        if (!mo84788K().equals(childrenNode.mo84788K()) || this.f90812b.size() != childrenNode.f90812b.size()) {
            return false;
        }
        Iterator it = this.f90812b.iterator();
        Iterator it2 = childrenNode.f90812b.iterator();
        while (it.hasNext() && it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Map.Entry entry2 = (Map.Entry) it2.next();
            if (!((ChildKey) entry.getKey()).equals(entry2.getKey()) || !((Node) entry.getValue()).equals(entry2.getValue())) {
                return false;
            }
        }
        if (it.hasNext() || it2.hasNext()) {
            throw new IllegalStateException("Something went wrong internally.");
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    public ChildKey m84796g() {
        return (ChildKey) this.f90812b.mo83842f();
    }

    @Override // com.google.firebase.database.snapshot.Node
    public String getHash() {
        if (this.f90814d == null) {
            String strMo84769Y = mo84769Y(Node.HashVersion.V1);
            this.f90814d = strMo84769Y.isEmpty() ? "" : Utilities.m84590i(strMo84769Y);
        }
        return this.f90814d;
    }

    @Override // com.google.firebase.database.snapshot.Node
    public Object getValue() {
        return mo84799k0(false);
    }

    /* JADX INFO: renamed from: h */
    public ChildKey m84797h() {
        return (ChildKey) this.f90812b.mo83841e();
    }

    public int hashCode() {
        int iHashCode = 0;
        for (NamedNode namedNode : this) {
            iHashCode = (((iHashCode * 31) + namedNode.m84866c().hashCode()) * 17) + namedNode.m84867d().hashCode();
        }
        return iHashCode;
    }

    @Override // com.google.firebase.database.snapshot.Node
    public boolean isEmpty() {
        return this.f90812b.isEmpty();
    }

    @Override // java.lang.Iterable
    public Iterator<NamedNode> iterator() {
        return new NamedNodeIterator(this.f90812b.iterator());
    }

    @Override // com.google.firebase.database.snapshot.Node
    /* JADX INFO: renamed from: j0 */
    public Node mo84798j0(ChildKey childKey, Node node) {
        if (childKey.m84783k()) {
            return mo84768V0(node);
        }
        ImmutableSortedMap immutableSortedMapMo83845j = this.f90812b;
        if (immutableSortedMapMo83845j.mo83838a(childKey)) {
            immutableSortedMapMo83845j = immutableSortedMapMo83845j.mo83846k(childKey);
        }
        if (!node.isEmpty()) {
            immutableSortedMapMo83845j = immutableSortedMapMo83845j.mo83845j(childKey, node);
        }
        return immutableSortedMapMo83845j.isEmpty() ? EmptyNode.m84834k() : new ChildrenNode(immutableSortedMapMo83845j, this.f90813c);
    }

    @Override // com.google.firebase.database.snapshot.Node
    /* JADX INFO: renamed from: k0 */
    public Object mo84799k0(boolean z2) {
        Integer numM84592k;
        if (isEmpty()) {
            return null;
        }
        HashMap map = new HashMap();
        int i3 = 0;
        boolean z3 = true;
        int iIntValue = 0;
        for (Map.Entry entry : this.f90812b) {
            String strM84779b = ((ChildKey) entry.getKey()).m84779b();
            map.put(strM84779b, ((Node) entry.getValue()).mo84799k0(z2));
            i3++;
            if (z3) {
                if ((strM84779b.length() > 1 && strM84779b.charAt(0) == '0') || (numM84592k = Utilities.m84592k(strM84779b)) == null || numM84592k.intValue() < 0) {
                    z3 = false;
                } else if (numM84592k.intValue() > iIntValue) {
                    iIntValue = numM84592k.intValue();
                }
            }
        }
        if (z2 || !z3 || iIntValue >= i3 * 2) {
            if (z2 && !this.f90813c.isEmpty()) {
                map.put(".priority", this.f90813c.getValue());
            }
            return map;
        }
        ArrayList arrayList = new ArrayList(iIntValue + 1);
        for (int i4 = 0; i4 <= iIntValue; i4++) {
            arrayList.add(map.get("" + i4));
        }
        return arrayList;
    }

    @Override // com.google.firebase.database.snapshot.Node
    /* JADX INFO: renamed from: m1 */
    public boolean mo84800m1(ChildKey childKey) {
        return !mo84793b0(childKey).isEmpty();
    }

    @Override // com.google.firebase.database.snapshot.Node
    /* JADX INFO: renamed from: s0 */
    public ChildKey mo84801s0(ChildKey childKey) {
        return (ChildKey) this.f90812b.mo83843g(childKey);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        m84785j(sb, 0);
        return sb.toString();
    }
}
