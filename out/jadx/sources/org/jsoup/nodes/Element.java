package org.jsoup.nodes;

import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.jsoup.helper.ChangeNotifyingArrayList;
import org.jsoup.helper.Validate;
import org.jsoup.internal.Normalizer;
import org.jsoup.internal.StringUtil;
import org.jsoup.parser.ParseSettings;
import org.jsoup.parser.Tag;
import org.jsoup.select.AbstractC25926g;
import org.jsoup.select.Collector;
import org.jsoup.select.Elements;
import org.jsoup.select.Evaluator;
import org.jsoup.select.NodeTraversor;
import org.jsoup.select.NodeVisitor;
import org.jsoup.select.Selector;

/* JADX INFO: loaded from: classes13.dex */
public class Element extends Node {

    /* JADX INFO: renamed from: j */
    private static final List f186582j = Collections.emptyList();

    /* JADX INFO: renamed from: k */
    private static final Pattern f186583k = Pattern.compile("\\s+");

    /* JADX INFO: renamed from: l */
    private static final String f186584l = Attributes.m164148C("baseUri");

    /* JADX INFO: renamed from: f */
    private Tag f186585f;

    /* JADX INFO: renamed from: g */
    private WeakReference f186586g;

    /* JADX INFO: renamed from: h */
    List f186587h;

    /* JADX INFO: renamed from: i */
    Attributes f186588i;

    /* JADX INFO: loaded from: classes8.dex */
    private static final class NodeList extends ChangeNotifyingArrayList<Node> {

        /* JADX INFO: renamed from: b */
        private final Element f186589b;

        NodeList(Element element, int i3) {
            super(i3);
            this.f186589b = element;
        }

        @Override // org.jsoup.helper.ChangeNotifyingArrayList
        /* JADX INFO: renamed from: b */
        public void mo164091b() {
            this.f186589b.mo164248E();
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static class TextAccumulator implements NodeVisitor {

        /* JADX INFO: renamed from: a */
        private final StringBuilder f186590a;

        public TextAccumulator(StringBuilder sb) {
            this.f186590a = sb;
        }

        @Override // org.jsoup.select.NodeVisitor
        /* JADX INFO: renamed from: a */
        public void mo164108a(Node node, int i3) {
            if (node instanceof Element) {
                Element element = (Element) node;
                Node nodeM164335B = node.m164335B();
                if (element.m164255K0()) {
                    if (((nodeM164335B instanceof TextNode) || ((nodeM164335B instanceof Element) && !((Element) nodeM164335B).f186585f.m164591m())) && !TextNode.m164375i0(this.f186590a)) {
                        this.f186590a.append(' ');
                    }
                }
            }
        }

        @Override // org.jsoup.select.NodeVisitor
        /* JADX INFO: renamed from: b */
        public void mo164109b(Node node, int i3) {
            if (node instanceof TextNode) {
                Element.m164241k0(this.f186590a, (TextNode) node);
            } else if (node instanceof Element) {
                Element element = (Element) node;
                if (this.f186590a.length() > 0) {
                    if ((element.m164255K0() || element.m164334A(TtmlNode.TAG_BR)) && !TextNode.m164375i0(this.f186590a)) {
                        this.f186590a.append(' ');
                    }
                }
            }
        }
    }

    public Element(String str) {
        this(Tag.m164571I(str, "http://www.w3.org/1999/xhtml", ParseSettings.f186747d), "", null);
    }

    public Element(Tag tag, String str) {
        this(tag, str, null);
    }

    public Element(Tag tag, String str, Attributes attributes) {
        Validate.m164101i(tag);
        this.f186587h = Node.f186611d;
        this.f186588i = attributes;
        this.f186585f = tag;
        if (str != null) {
            m164346W(str);
        }
    }

    /* JADX INFO: renamed from: I0 */
    private static int m164229I0(Element element, List list) {
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (list.get(i3) == element) {
                return i3;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: L0 */
    private boolean m164230L0(Document.OutputSettings outputSettings) {
        return this.f186585f.m164593o() || (mo164256L() != null && mo164256L().m164276h1().m164591m()) || outputSettings.m164218l();
    }

    /* JADX INFO: renamed from: M0 */
    private boolean m164231M0(Document.OutputSettings outputSettings) {
        if (this.f186585f.m164596r()) {
            return ((mo164256L() != null && !mo164256L().m164255K0()) || m164361y() || outputSettings.m164218l() || m164334A(TtmlNode.TAG_BR)) ? false : true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N0 */
    public static /* synthetic */ void m164232N0(StringBuilder sb, Node node, int i3) {
        if (node instanceof DataNode) {
            sb.append(((DataNode) node).m164195g0());
        } else if (node instanceof Comment) {
            sb.append(((Comment) node).m164192h0());
        } else if (node instanceof CDataNode) {
            sb.append(((CDataNode) node).m164376g0());
        }
    }

    /* JADX INFO: renamed from: S0 */
    private void m164234S0(StringBuilder sb) {
        for (int i3 = 0; i3 < mo164282l(); i3++) {
            Node node = (Node) this.f186587h.get(i3);
            if (node instanceof TextNode) {
                m164241k0(sb, (TextNode) node);
            } else if (node.m164334A(TtmlNode.TAG_BR) && !TextNode.m164375i0(sb)) {
                sb.append(" ");
            }
        }
    }

    /* JADX INFO: renamed from: X0 */
    static boolean m164235X0(Node node) {
        if (node instanceof Element) {
            Element elementMo164256L = (Element) node;
            int i3 = 0;
            while (!elementMo164256L.f186585f.m164588F()) {
                elementMo164256L = elementMo164256L.mo164256L();
                i3++;
                if (i3 >= 6 || elementMo164256L == null) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: a1 */
    private static String m164236a1(Element element, String str) {
        while (element != null) {
            Attributes attributes = element.f186588i;
            if (attributes != null && attributes.m164174w(str)) {
                return element.f186588i.m164172u(str);
            }
            element = element.mo164256L();
        }
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k0 */
    public static void m164241k0(StringBuilder sb, TextNode textNode) {
        String strM164376g0 = textNode.m164376g0();
        if (m164235X0(textNode.f186612b) || (textNode instanceof CDataNode)) {
            sb.append(strM164376g0);
        } else {
            StringUtil.m164115a(sb, strM164376g0, TextNode.m164375i0(sb));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l0 */
    public static void m164242l0(Node node, StringBuilder sb) {
        if (node instanceof TextNode) {
            sb.append(((TextNode) node).m164376g0());
        } else if (node.m164334A(TtmlNode.TAG_BR)) {
            sb.append("\n");
        }
    }

    /* JADX INFO: renamed from: y0 */
    private List m164243y0(final Class cls) {
        Stream stream = this.f186587h.stream();
        Objects.requireNonNull(cls);
        return (List) stream.filter(new Predicate() { // from class: org.jsoup.nodes.b
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return cls.isInstance((Node) obj);
            }
        }).map(new Function() { // from class: org.jsoup.nodes.c
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return cls.cast((Node) obj);
            }
        }).collect(Collectors.collectingAndThen(Collectors.toList(), new Function() { // from class: org.jsoup.nodes.d
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Collections.unmodifiableList((List) obj);
            }
        }));
    }

    /* JADX INFO: renamed from: A0 */
    public Element m164244A0() {
        return mo164256L() != null ? mo164256L().m164302z0() : this;
    }

    /* JADX INFO: renamed from: B0 */
    public Element m164245B0(String str) {
        Validate.m164099g(str);
        Elements elementsM164744a = Collector.m164744a(new Evaluator.C25918Id(str), this);
        if (elementsM164744a.size() > 0) {
            return elementsM164744a.get(0);
        }
        return null;
    }

    @Override // org.jsoup.nodes.Node
    /* JADX INFO: renamed from: C */
    public String mo164183C() {
        return this.f186585f.m164592n();
    }

    /* JADX INFO: renamed from: C0 */
    public Elements m164246C0(String str) {
        Validate.m164099g(str);
        return Collector.m164744a(new Evaluator.Class(str), this);
    }

    /* JADX INFO: renamed from: D0 */
    public Elements m164247D0(String str) {
        Validate.m164099g(str);
        return Collector.m164744a(new Evaluator.Tag(Normalizer.m164113b(str)), this);
    }

    @Override // org.jsoup.nodes.Node
    /* JADX INFO: renamed from: E */
    void mo164248E() {
        super.mo164248E();
        this.f186586g = null;
    }

    /* JADX INFO: renamed from: E0 */
    public boolean m164249E0(String str) {
        Attributes attributes = this.f186588i;
        if (attributes == null) {
            return false;
        }
        String strM164173v = attributes.m164173v("class");
        int length = strM164173v.length();
        int length2 = str.length();
        if (length != 0 && length >= length2) {
            if (length == length2) {
                return str.equalsIgnoreCase(strM164173v);
            }
            boolean z2 = false;
            int i3 = 0;
            for (int i4 = 0; i4 < length; i4++) {
                if (Character.isWhitespace(strM164173v.charAt(i4))) {
                    if (!z2) {
                        continue;
                    } else {
                        if (i4 - i3 == length2 && strM164173v.regionMatches(true, i3, str, 0, length2)) {
                            return true;
                        }
                        z2 = false;
                    }
                } else if (!z2) {
                    i3 = i4;
                    z2 = true;
                }
            }
            if (z2 && length - i3 == length2) {
                return strM164173v.regionMatches(true, i3, str, 0, length2);
            }
        }
        return false;
    }

    @Override // org.jsoup.nodes.Node
    /* JADX INFO: renamed from: F */
    public String mo164250F() {
        return this.f186585f.m164587E();
    }

    /* JADX INFO: renamed from: F0 */
    public Appendable m164251F0(Appendable appendable) {
        int size = this.f186587h.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((Node) this.f186587h.get(i3)).m164337H(appendable);
        }
        return appendable;
    }

    /* JADX INFO: renamed from: G0 */
    public String m164252G0() {
        StringBuilder sbM164116b = StringUtil.m164116b();
        m164251F0(sbM164116b);
        String strM164128n = StringUtil.m164128n(sbM164116b);
        return NodeUtils.m164367a(this).m164221o() ? strM164128n.trim() : strM164128n;
    }

    /* JADX INFO: renamed from: H0 */
    public String m164253H0() {
        Attributes attributes = this.f186588i;
        return attributes != null ? attributes.m164173v("id") : "";
    }

    @Override // org.jsoup.nodes.Node
    /* JADX INFO: renamed from: I */
    void mo164184I(Appendable appendable, int i3, Document.OutputSettings outputSettings) throws IOException {
        if (m164270e1(outputSettings) && (!(appendable instanceof StringBuilder) || ((StringBuilder) appendable).length() > 0)) {
            m164360x(appendable, i3, outputSettings);
        }
        appendable.append('<').append(m164278i1());
        Attributes attributes = this.f186588i;
        if (attributes != null) {
            attributes.m164177z(appendable, outputSettings);
        }
        if (!this.f186587h.isEmpty() || !this.f186585f.m164598u()) {
            appendable.append('>');
        } else if (outputSettings.m164222p() == Document.OutputSettings.Syntax.html && this.f186585f.m164594p()) {
            appendable.append('>');
        } else {
            appendable.append(" />");
        }
    }

    @Override // org.jsoup.nodes.Node
    /* JADX INFO: renamed from: J */
    void mo164185J(Appendable appendable, int i3, Document.OutputSettings outputSettings) throws IOException {
        if (this.f186587h.isEmpty() && this.f186585f.m164598u()) {
            return;
        }
        if (outputSettings.m164221o() && !this.f186587h.isEmpty() && ((this.f186585f.m164591m() && !m164235X0(this.f186612b)) || (outputSettings.m164218l() && (this.f186587h.size() > 1 || (this.f186587h.size() == 1 && (this.f186587h.get(0) instanceof Element)))))) {
            m164360x(appendable, i3, outputSettings);
        }
        appendable.append("</").append(m164278i1()).append('>');
    }

    /* JADX INFO: renamed from: J0 */
    public Element m164254J0(int i3, Collection collection) {
        Validate.m164102j(collection, "Children collection to be inserted must not be null.");
        int iMo164282l = mo164282l();
        if (i3 < 0) {
            i3 += iMo164282l + 1;
        }
        Validate.m164096d(i3 >= 0 && i3 <= iMo164282l, "Insert position out of bounds.");
        m164351b(i3, (Node[]) new ArrayList(collection).toArray(new Node[0]));
        return this;
    }

    /* JADX INFO: renamed from: K0 */
    public boolean m164255K0() {
        return this.f186585f.m164593o();
    }

    /* JADX INFO: renamed from: P0 */
    public Element m164257P0() {
        for (Node nodeM164362z = m164362z(); nodeM164362z != null; nodeM164362z = nodeM164362z.m164341O()) {
            if (nodeM164362z instanceof Element) {
                return (Element) nodeM164362z;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: Q0 */
    public Element m164258Q0() {
        Node nodeM164335B = this;
        do {
            nodeM164335B = nodeM164335B.m164335B();
            if (nodeM164335B == null) {
                return null;
            }
        } while (!(nodeM164335B instanceof Element));
        return (Element) nodeM164335B;
    }

    /* JADX INFO: renamed from: R0 */
    public String m164259R0() {
        StringBuilder sbM164116b = StringUtil.m164116b();
        m164234S0(sbM164116b);
        return StringUtil.m164128n(sbM164116b).trim();
    }

    @Override // org.jsoup.nodes.Node
    /* JADX INFO: renamed from: T0, reason: merged with bridge method [inline-methods] */
    public final Element mo164256L() {
        return (Element) this.f186612b;
    }

    /* JADX INFO: renamed from: U0 */
    public Element m164261U0(Node node) {
        Validate.m164101i(node);
        m164351b(0, node);
        return this;
    }

    /* JADX INFO: renamed from: V0 */
    public Element m164263V0(String str) {
        return m164264W0(str, this.f186585f.m164586D());
    }

    /* JADX INFO: renamed from: W0 */
    public Element m164264W0(String str, String str2) {
        Element element = new Element(Tag.m164571I(str, str2, NodeUtils.m164368b(this).m164565i()), mo164271f());
        m164261U0(element);
        return element;
    }

    /* JADX INFO: renamed from: Y0 */
    public Element m164265Y0() {
        Node nodeM164341O = this;
        do {
            nodeM164341O = nodeM164341O.m164341O();
            if (nodeM164341O == null) {
                return null;
            }
        } while (!(nodeM164341O instanceof Element));
        return (Element) nodeM164341O;
    }

    @Override // org.jsoup.nodes.Node
    /* JADX INFO: renamed from: Z0, reason: merged with bridge method [inline-methods] */
    public Element mo164262V() {
        return (Element) super.mo164262V();
    }

    /* JADX INFO: renamed from: b1 */
    public Elements m164267b1(String str) {
        return Selector.m164792b(str, this);
    }

    /* JADX INFO: renamed from: c1 */
    public Element m164268c1(Evaluator evaluator) {
        return Collector.m164745b(evaluator, this);
    }

    /* JADX INFO: renamed from: d1 */
    public Element mo164198d1() {
        String strMo164271f = mo164271f();
        if (strMo164271f.isEmpty()) {
            strMo164271f = null;
        }
        Tag tag = this.f186585f;
        Attributes attributes = this.f186588i;
        return new Element(tag, strMo164271f, attributes != null ? attributes.clone() : null);
    }

    @Override // org.jsoup.nodes.Node
    /* JADX INFO: renamed from: e */
    public Attributes mo164269e() {
        if (this.f186588i == null) {
            this.f186588i = new Attributes();
        }
        return this.f186588i;
    }

    /* JADX INFO: renamed from: e1 */
    boolean m164270e1(Document.OutputSettings outputSettings) {
        return outputSettings.m164221o() && m164230L0(outputSettings) && !m164231M0(outputSettings) && !m164235X0(this.f186612b);
    }

    @Override // org.jsoup.nodes.Node
    /* JADX INFO: renamed from: f */
    public String mo164271f() {
        return m164236a1(this, f186584l);
    }

    /* JADX INFO: renamed from: f1 */
    public Elements m164272f1() {
        if (this.f186612b == null) {
            return new Elements(0);
        }
        List<Element> listM164288o0 = mo164256L().m164288o0();
        Elements elements = new Elements(listM164288o0.size() - 1);
        for (Element element : listM164288o0) {
            if (element != this) {
                elements.add(element);
            }
        }
        return elements;
    }

    /* JADX INFO: renamed from: g0 */
    public Element m164273g0(Node node) {
        Validate.m164101i(node);
        m164343S(node);
        mo164294s();
        this.f186587h.add(node);
        node.m164348Y(this.f186587h.size() - 1);
        return this;
    }

    /* JADX INFO: renamed from: g1 */
    public Stream m164274g1() {
        return NodeUtils.m164370d(this, Element.class);
    }

    /* JADX INFO: renamed from: h0 */
    public Element m164275h0(Collection collection) {
        m164254J0(-1, collection);
        return this;
    }

    /* JADX INFO: renamed from: h1 */
    public Tag m164276h1() {
        return this.f186585f;
    }

    /* JADX INFO: renamed from: i0 */
    public Element m164277i0(String str) {
        return m164279j0(str, this.f186585f.m164586D());
    }

    /* JADX INFO: renamed from: i1 */
    public String m164278i1() {
        return this.f186585f.m164592n();
    }

    /* JADX INFO: renamed from: j0 */
    public Element m164279j0(String str, String str2) {
        Element element = new Element(Tag.m164571I(str, str2, NodeUtils.m164368b(this).m164565i()), mo164271f());
        m164273g0(element);
        return element;
    }

    /* JADX INFO: renamed from: j1 */
    public String m164280j1() {
        StringBuilder sbM164116b = StringUtil.m164116b();
        NodeTraversor.m164769a(new TextAccumulator(sbM164116b), this);
        return StringUtil.m164128n(sbM164116b).trim();
    }

    /* JADX INFO: renamed from: k1 */
    public List m164281k1() {
        return m164243y0(TextNode.class);
    }

    @Override // org.jsoup.nodes.Node
    /* JADX INFO: renamed from: l */
    public int mo164282l() {
        return this.f186587h.size();
    }

    /* JADX INFO: renamed from: l1 */
    public Element m164283l1(NodeVisitor nodeVisitor) {
        return (Element) super.m164352b0(nodeVisitor);
    }

    /* JADX INFO: renamed from: m0 */
    public Element m164284m0(Node node) {
        return (Element) super.m164353h(node);
    }

    /* JADX INFO: renamed from: m1 */
    public String m164285m1() {
        StringBuilder sbM164116b = StringUtil.m164116b();
        int iMo164282l = mo164282l();
        for (int i3 = 0; i3 < iMo164282l; i3++) {
            m164242l0((Node) this.f186587h.get(i3), sbM164116b);
        }
        return StringUtil.m164128n(sbM164116b);
    }

    /* JADX INFO: renamed from: n0 */
    public Element m164286n0(int i3) {
        return (Element) m164288o0().get(i3);
    }

    /* JADX INFO: renamed from: n1 */
    public String m164287n1() {
        final StringBuilder sbM164116b = StringUtil.m164116b();
        m164336D().forEach(new Consumer() { // from class: org.jsoup.nodes.f
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                Element.m164242l0((Node) obj, sbM164116b);
            }
        });
        return StringUtil.m164128n(sbM164116b);
    }

    /* JADX INFO: renamed from: o0 */
    List m164288o0() {
        List list;
        if (mo164282l() == 0) {
            return f186582j;
        }
        WeakReference weakReference = this.f186586g;
        if (weakReference != null && (list = (List) weakReference.get()) != null) {
            return list;
        }
        int size = this.f186587h.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i3 = 0; i3 < size; i3++) {
            Node node = (Node) this.f186587h.get(i3);
            if (node instanceof Element) {
                arrayList.add((Element) node);
            }
        }
        this.f186586g = new WeakReference(arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: p0 */
    public int m164290p0() {
        return m164288o0().size();
    }

    @Override // org.jsoup.nodes.Node
    /* JADX INFO: renamed from: q */
    protected void mo164291q(String str) {
        mo164269e().m164160F(f186584l, str);
    }

    /* JADX INFO: renamed from: q0 */
    public Element m164292q0() {
        if (this.f186588i != null) {
            super.m164356n();
            if (this.f186588i.size() == 0) {
                this.f186588i = null;
            }
        }
        return this;
    }

    @Override // org.jsoup.nodes.Node
    /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public Element mo164202r0() {
        return (Element) super.mo164202r0();
    }

    @Override // org.jsoup.nodes.Node
    /* JADX INFO: renamed from: s */
    protected List mo164294s() {
        if (this.f186587h == Node.f186611d) {
            this.f186587h = new NodeList(this, 4);
        }
        return this.f186587h;
    }

    /* JADX INFO: renamed from: s0 */
    public String m164295s0() {
        final StringBuilder sbM164116b = StringUtil.m164116b();
        m164283l1(new NodeVisitor() { // from class: org.jsoup.nodes.e
            @Override // org.jsoup.select.NodeVisitor
            /* JADX INFO: renamed from: a */
            public /* synthetic */ void mo164108a(Node node, int i3) {
                AbstractC25926g.m164801a(this, node, i3);
            }

            @Override // org.jsoup.select.NodeVisitor
            /* JADX INFO: renamed from: b */
            public final void mo164109b(Node node, int i3) {
                Element.m164232N0(sbM164116b, node, i3);
            }
        });
        return StringUtil.m164128n(sbM164116b);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.jsoup.nodes.Node
    /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
    public Element mo164289p(Node node) {
        Element element = (Element) super.mo164289p(node);
        Attributes attributes = this.f186588i;
        element.f186588i = attributes != null ? attributes.clone() : null;
        NodeList nodeList = new NodeList(element, this.f186587h.size());
        element.f186587h = nodeList;
        nodeList.addAll(this.f186587h);
        return element;
    }

    /* JADX INFO: renamed from: u0 */
    public boolean m164297u0(String str, String str2) {
        return this.f186585f.m164587E().equals(str) && this.f186585f.m164586D().equals(str2);
    }

    @Override // org.jsoup.nodes.Node
    /* JADX INFO: renamed from: v */
    protected boolean mo164298v() {
        return this.f186588i != null;
    }

    /* JADX INFO: renamed from: v0 */
    public int m164299v0() {
        if (mo164256L() == null) {
            return 0;
        }
        return m164229I0(this, mo164256L().m164288o0());
    }

    @Override // org.jsoup.nodes.Node
    /* JADX INFO: renamed from: w0, reason: merged with bridge method [inline-methods] */
    public Element mo164293r() {
        Iterator it = this.f186587h.iterator();
        while (it.hasNext()) {
            ((Node) it.next()).f186612b = null;
        }
        this.f186587h.clear();
        return this;
    }

    /* JADX INFO: renamed from: x0 */
    public Range m164301x0() {
        return Range.m164371b(this, false);
    }

    /* JADX INFO: renamed from: z0 */
    public Element m164302z0() {
        for (Node nodeM164357t = m164357t(); nodeM164357t != null; nodeM164357t = nodeM164357t.m164335B()) {
            if (nodeM164357t instanceof Element) {
                return (Element) nodeM164357t;
            }
        }
        return null;
    }
}
