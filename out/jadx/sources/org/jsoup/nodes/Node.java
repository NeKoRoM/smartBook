package org.jsoup.nodes;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Stream;
import org.jsoup.SerializationException;
import org.jsoup.helper.Validate;
import org.jsoup.internal.StringUtil;
import org.jsoup.select.NodeTraversor;
import org.jsoup.select.NodeVisitor;

/* JADX INFO: loaded from: classes12.dex */
public abstract class Node implements Cloneable {

    /* JADX INFO: renamed from: d */
    static final List f186611d = Collections.emptyList();

    /* JADX INFO: renamed from: b */
    Node f186612b;

    /* JADX INFO: renamed from: c */
    int f186613c;

    /* JADX INFO: loaded from: classes6.dex */
    private static class OuterHtmlVisitor implements NodeVisitor {

        /* JADX INFO: renamed from: a */
        private final Appendable f186614a;

        /* JADX INFO: renamed from: b */
        private final Document.OutputSettings f186615b;

        OuterHtmlVisitor(Appendable appendable, Document.OutputSettings outputSettings) {
            this.f186614a = appendable;
            this.f186615b = outputSettings;
            outputSettings.m164219m();
        }

        @Override // org.jsoup.select.NodeVisitor
        /* JADX INFO: renamed from: a */
        public void mo164108a(Node node, int i3) {
            if (node.mo164183C().equals("#text")) {
                return;
            }
            try {
                node.mo164185J(this.f186614a, i3, this.f186615b);
            } catch (IOException e3) {
                throw new SerializationException(e3);
            }
        }

        @Override // org.jsoup.select.NodeVisitor
        /* JADX INFO: renamed from: b */
        public void mo164109b(Node node, int i3) {
            try {
                node.mo164184I(this.f186614a, i3, this.f186615b);
            } catch (IOException e3) {
                throw new SerializationException(e3);
            }
        }
    }

    protected Node() {
    }

    /* JADX INFO: renamed from: P */
    private void m164333P(int i3) {
        int iMo164282l = mo164282l();
        if (iMo164282l == 0) {
            return;
        }
        List listMo164294s = mo164294s();
        while (i3 < iMo164282l) {
            ((Node) listMo164294s.get(i3)).m164348Y(i3);
            i3++;
        }
    }

    /* JADX INFO: renamed from: A */
    public boolean m164334A(String str) {
        return mo164250F().equals(str);
    }

    /* JADX INFO: renamed from: B */
    public Node m164335B() {
        Node node = this.f186612b;
        if (node == null) {
            return null;
        }
        List listMo164294s = node.mo164294s();
        int i3 = this.f186613c + 1;
        if (listMo164294s.size() > i3) {
            return (Node) listMo164294s.get(i3);
        }
        return null;
    }

    /* JADX INFO: renamed from: C */
    public abstract String mo164183C();

    /* JADX INFO: renamed from: D */
    public Stream m164336D() {
        return NodeUtils.m164370d(this, Node.class);
    }

    /* JADX INFO: renamed from: E */
    void mo164248E() {
    }

    /* JADX INFO: renamed from: F */
    public String mo164250F() {
        return mo164183C();
    }

    /* JADX INFO: renamed from: G */
    public String mo164197G() {
        StringBuilder sbM164116b = StringUtil.m164116b();
        m164337H(sbM164116b);
        return StringUtil.m164128n(sbM164116b);
    }

    /* JADX INFO: renamed from: H */
    protected void m164337H(Appendable appendable) {
        NodeTraversor.m164769a(new OuterHtmlVisitor(appendable, NodeUtils.m164367a(this)), this);
    }

    /* JADX INFO: renamed from: I */
    abstract void mo164184I(Appendable appendable, int i3, Document.OutputSettings outputSettings);

    /* JADX INFO: renamed from: J */
    abstract void mo164185J(Appendable appendable, int i3, Document.OutputSettings outputSettings);

    /* JADX INFO: renamed from: K */
    public Document m164338K() {
        Node nodeMo164262V = mo164262V();
        if (nodeMo164262V instanceof Document) {
            return (Document) nodeMo164262V;
        }
        return null;
    }

    /* JADX INFO: renamed from: L */
    public Node mo164256L() {
        return this.f186612b;
    }

    /* JADX INFO: renamed from: M */
    public boolean m164339M(String str) {
        Node node = this.f186612b;
        return node != null && node.mo164250F().equals(str);
    }

    /* JADX INFO: renamed from: N */
    public final Node m164340N() {
        return this.f186612b;
    }

    /* JADX INFO: renamed from: O */
    public Node m164341O() {
        Node node = this.f186612b;
        if (node != null && this.f186613c > 0) {
            return (Node) node.mo164294s().get(this.f186613c - 1);
        }
        return null;
    }

    /* JADX INFO: renamed from: Q */
    public void m164342Q() {
        Node node = this.f186612b;
        if (node != null) {
            node.mo164324R(this);
        }
    }

    /* JADX INFO: renamed from: R */
    protected void mo164324R(Node node) {
        Validate.m164095c(node.f186612b == this);
        int i3 = node.f186613c;
        mo164294s().remove(i3);
        m164333P(i3);
        node.f186612b = null;
    }

    /* JADX INFO: renamed from: S */
    protected void m164343S(Node node) {
        node.m164347X(this);
    }

    /* JADX INFO: renamed from: T */
    protected void m164344T(Node node, Node node2) {
        Validate.m164095c(node.f186612b == this);
        Validate.m164101i(node2);
        if (node == node2) {
            return;
        }
        Node node3 = node2.f186612b;
        if (node3 != null) {
            node3.mo164324R(node2);
        }
        int i3 = node.f186613c;
        mo164294s().set(i3, node2);
        node2.f186612b = this;
        node2.m164348Y(i3);
        node.f186612b = null;
    }

    /* JADX INFO: renamed from: U */
    public void m164345U(Node node) {
        Validate.m164101i(node);
        Validate.m164101i(this.f186612b);
        this.f186612b.m164344T(this, node);
    }

    /* JADX INFO: renamed from: V */
    public Node mo164262V() {
        Node node = this;
        while (true) {
            Node node2 = node.f186612b;
            if (node2 == null) {
                return node;
            }
            node = node2;
        }
    }

    /* JADX INFO: renamed from: W */
    public void m164346W(String str) {
        Validate.m164101i(str);
        mo164291q(str);
    }

    /* JADX INFO: renamed from: X */
    protected void m164347X(Node node) {
        Validate.m164101i(node);
        Node node2 = this.f186612b;
        if (node2 != null) {
            node2.mo164324R(this);
        }
        this.f186612b = node;
    }

    /* JADX INFO: renamed from: Y */
    protected void m164348Y(int i3) {
        this.f186613c = i3;
    }

    /* JADX INFO: renamed from: Z */
    public int m164349Z() {
        return this.f186613c;
    }

    /* JADX INFO: renamed from: a */
    public String mo164328a(String str) {
        Validate.m164099g(str);
        return (mo164298v() && mo164269e().m164175x(str)) ? StringUtil.m164129o(mo164271f(), mo164269e().m164173v(str)) : "";
    }

    /* JADX INFO: renamed from: a0 */
    public List m164350a0() {
        Node node = this.f186612b;
        if (node == null) {
            return Collections.emptyList();
        }
        List<Node> listMo164294s = node.mo164294s();
        ArrayList arrayList = new ArrayList(listMo164294s.size() - 1);
        for (Node node2 : listMo164294s) {
            if (node2 != this) {
                arrayList.add(node2);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    protected void m164351b(int i3, Node... nodeArr) {
        Validate.m164101i(nodeArr);
        if (nodeArr.length == 0) {
            return;
        }
        List listMo164294s = mo164294s();
        Node nodeMo164256L = nodeArr[0].mo164256L();
        if (nodeMo164256L != null && nodeMo164256L.mo164282l() == nodeArr.length) {
            List listMo164294s2 = nodeMo164256L.mo164294s();
            int length = nodeArr.length;
            while (true) {
                int i4 = length - 1;
                if (length <= 0) {
                    boolean z2 = mo164282l() == 0;
                    nodeMo164256L.mo164293r();
                    listMo164294s.addAll(i3, Arrays.asList(nodeArr));
                    int length2 = nodeArr.length;
                    while (true) {
                        int i5 = length2 - 1;
                        if (length2 <= 0) {
                            break;
                        }
                        nodeArr[i5].f186612b = this;
                        length2 = i5;
                    }
                    if (z2 && nodeArr[0].f186613c == 0) {
                        return;
                    }
                    m164333P(i3);
                    return;
                }
                if (nodeArr[i4] != listMo164294s2.get(i4)) {
                    break;
                } else {
                    length = i4;
                }
            }
        }
        Validate.m164097e(nodeArr);
        for (Node node : nodeArr) {
            m164343S(node);
        }
        listMo164294s.addAll(i3, Arrays.asList(nodeArr));
        m164333P(i3);
    }

    /* JADX INFO: renamed from: b0 */
    public Node m164352b0(NodeVisitor nodeVisitor) {
        Validate.m164101i(nodeVisitor);
        NodeTraversor.m164769a(nodeVisitor, this);
        return this;
    }

    /* JADX INFO: renamed from: c */
    public String mo164329c(String str) {
        Validate.m164101i(str);
        if (!mo164298v()) {
            return "";
        }
        String strM164173v = mo164269e().m164173v(str);
        if (strM164173v.length() > 0) {
            return strM164173v;
        }
        return str.startsWith("abs:") ? mo164328a(str.substring(4)) : "";
    }

    /* JADX INFO: renamed from: d */
    public Node mo164331d(String str, String str2) {
        mo164269e().m164162H(NodeUtils.m164368b(this).m164565i().m164552b(str), str2);
        return this;
    }

    /* JADX INFO: renamed from: e */
    public abstract Attributes mo164269e();

    public boolean equals(Object obj) {
        return this == obj;
    }

    /* JADX INFO: renamed from: f */
    public abstract String mo164271f();

    /* JADX INFO: renamed from: h */
    public Node m164353h(Node node) {
        Validate.m164101i(node);
        Validate.m164101i(this.f186612b);
        if (node.f186612b == this.f186612b) {
            node.m164342Q();
        }
        this.f186612b.m164351b(this.f186613c, node);
        return this;
    }

    public int hashCode() {
        return super.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public Node m164354i(int i3) {
        return (Node) mo164294s().get(i3);
    }

    /* JADX INFO: renamed from: l */
    public abstract int mo164282l();

    /* JADX INFO: renamed from: m */
    public List m164355m() {
        if (mo164282l() == 0) {
            return f186611d;
        }
        List listMo164294s = mo164294s();
        ArrayList arrayList = new ArrayList(listMo164294s.size());
        arrayList.addAll(listMo164294s);
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: renamed from: n */
    public Node m164356n() {
        if (mo164298v()) {
            Iterator<Attribute> it = mo164269e().iterator();
            while (it.hasNext()) {
                it.next();
                it.remove();
            }
        }
        return this;
    }

    @Override // 
    /* JADX INFO: renamed from: o */
    public Node mo164202r0() {
        Node nodeMo164289p = mo164289p(null);
        LinkedList linkedList = new LinkedList();
        linkedList.add(nodeMo164289p);
        while (!linkedList.isEmpty()) {
            Node node = (Node) linkedList.remove();
            int iMo164282l = node.mo164282l();
            for (int i3 = 0; i3 < iMo164282l; i3++) {
                List listMo164294s = node.mo164294s();
                Node nodeMo164289p2 = ((Node) listMo164294s.get(i3)).mo164289p(node);
                listMo164294s.set(i3, nodeMo164289p2);
                linkedList.add(nodeMo164289p2);
            }
        }
        return nodeMo164289p;
    }

    /* JADX INFO: renamed from: p */
    protected Node mo164289p(Node node) {
        Document documentM164338K;
        try {
            Node node2 = (Node) super.clone();
            node2.f186612b = node;
            node2.f186613c = node == null ? 0 : this.f186613c;
            if (node == null && !(this instanceof Document) && (documentM164338K = m164338K()) != null) {
                Document documentMo164198d1 = documentM164338K.mo164198d1();
                node2.f186612b = documentMo164198d1;
                documentMo164198d1.mo164294s().add(node2);
            }
            return node2;
        } catch (CloneNotSupportedException e3) {
            throw new RuntimeException(e3);
        }
    }

    /* JADX INFO: renamed from: q */
    protected abstract void mo164291q(String str);

    /* JADX INFO: renamed from: r */
    public abstract Node mo164293r();

    /* JADX INFO: renamed from: s */
    protected abstract List mo164294s();

    /* JADX INFO: renamed from: t */
    public Node m164357t() {
        if (mo164282l() == 0) {
            return null;
        }
        return (Node) mo164294s().get(0);
    }

    public String toString() {
        return mo164197G();
    }

    /* JADX INFO: renamed from: u */
    public boolean m164358u(String str) {
        Validate.m164101i(str);
        if (!mo164298v()) {
            return false;
        }
        if (str.startsWith("abs:")) {
            String strSubstring = str.substring(4);
            if (mo164269e().m164175x(strSubstring) && !mo164328a(strSubstring).isEmpty()) {
                return true;
            }
        }
        return mo164269e().m164175x(str);
    }

    /* JADX INFO: renamed from: v */
    protected abstract boolean mo164298v();

    /* JADX INFO: renamed from: w */
    public boolean m164359w() {
        return this.f186612b != null;
    }

    /* JADX INFO: renamed from: x */
    protected void m164360x(Appendable appendable, int i3, Document.OutputSettings outputSettings) {
        appendable.append('\n').append(StringUtil.m164127m(i3 * outputSettings.m164216h(), outputSettings.m164217i()));
    }

    /* JADX INFO: renamed from: y */
    final boolean m164361y() {
        int i3 = this.f186613c;
        if (i3 == 0) {
            return true;
        }
        if (i3 != 1) {
            return false;
        }
        Node nodeM164341O = m164341O();
        return (nodeM164341O instanceof TextNode) && ((TextNode) nodeM164341O).m164377h0();
    }

    /* JADX INFO: renamed from: z */
    public Node m164362z() {
        int iMo164282l = mo164282l();
        if (iMo164282l == 0) {
            return null;
        }
        return (Node) mo164294s().get(iMo164282l - 1);
    }
}
