package org.jsoup.parser;

import com.applovin.exoplayer2.common.base.Ascii;
import com.json.C12918ad;
import com.json.C13832nb;
import com.json.sdk.controller.InterfaceC14040f;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.Reader;
import java.util.ArrayList;
import java.util.List;
import org.jsoup.helper.Validate;
import org.jsoup.internal.Normalizer;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Attributes;
import org.jsoup.nodes.CDataNode;
import org.jsoup.nodes.Comment;
import org.jsoup.nodes.DataNode;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.FormElement;
import org.jsoup.nodes.Node;
import org.jsoup.nodes.TextNode;

/* JADX INFO: loaded from: classes11.dex */
public class HtmlTreeBuilder extends TreeBuilder {

    /* JADX INFO: renamed from: A */
    static final String[] f186650A = {"applet", "caption", "html", "marquee", "object", C13832nb.f102275Q, "td", "th"};

    /* JADX INFO: renamed from: B */
    static final String[] f186651B = {"ol", "ul"};

    /* JADX INFO: renamed from: C */
    static final String[] f186652C = {"button"};

    /* JADX INFO: renamed from: D */
    static final String[] f186653D = {"html", C13832nb.f102275Q};

    /* JADX INFO: renamed from: E */
    static final String[] f186654E = {"optgroup", "option"};

    /* JADX INFO: renamed from: F */
    static final String[] f186655F = {"dd", C12918ad.f95470l0, "li", "optgroup", "option", TtmlNode.TAG_P, "rb", "rp", "rt", "rtc"};

    /* JADX INFO: renamed from: G */
    static final String[] f186656G = {"caption", "colgroup", "dd", C12918ad.f95470l0, "li", "optgroup", "option", TtmlNode.TAG_P, "rb", "rp", "rt", "rtc", "tbody", "td", "tfoot", "th", "thead", "tr"};

    /* JADX INFO: renamed from: H */
    static final String[] f186657H = {"address", "applet", "area", "article", "aside", "base", "basefont", "bgsound", "blockquote", "body", TtmlNode.TAG_BR, "button", "caption", TtmlNode.CENTER, "col", "colgroup", InterfaceC14040f.b.COMMAND, "dd", "details", "dir", TtmlNode.TAG_DIV, "dl", C12918ad.f95470l0, "embed", "fieldset", "figcaption", "figure", "footer", "form", "frame", "frameset", "h1", "h2", "h3", "h4", "h5", "h6", TtmlNode.TAG_HEAD, "header", "hgroup", "hr", "html", "iframe", "img", "input", "isindex", "li", "link", "listing", "marquee", "menu", "meta", "nav", "noembed", "noframes", "noscript", "object", "ol", TtmlNode.TAG_P, "param", "plaintext", "pre", "script", "section", "select", TtmlNode.TAG_STYLE, "summary", C13832nb.f102275Q, "tbody", "td", "textarea", "tfoot", "th", "thead", "title", "tr", "ul", "wbr", "xmp"};

    /* JADX INFO: renamed from: I */
    static final String[] f186658I = {"mi", "mn", "mo", "ms", "mtext"};

    /* JADX INFO: renamed from: J */
    static final String[] f186659J = {CampaignEx.JSON_KEY_DESC, "foreignObject", "title"};

    /* JADX INFO: renamed from: m */
    private HtmlTreeBuilderState f186660m;

    /* JADX INFO: renamed from: n */
    private HtmlTreeBuilderState f186661n;

    /* JADX INFO: renamed from: o */
    private boolean f186662o;

    /* JADX INFO: renamed from: p */
    private Element f186663p;

    /* JADX INFO: renamed from: q */
    private FormElement f186664q;

    /* JADX INFO: renamed from: r */
    private Element f186665r;

    /* JADX INFO: renamed from: s */
    private ArrayList f186666s;

    /* JADX INFO: renamed from: t */
    private ArrayList f186667t;

    /* JADX INFO: renamed from: u */
    private List f186668u;

    /* JADX INFO: renamed from: v */
    private Token.EndTag f186669v;

    /* JADX INFO: renamed from: w */
    private boolean f186670w;

    /* JADX INFO: renamed from: x */
    private boolean f186671x;

    /* JADX INFO: renamed from: y */
    private boolean f186672y;

    /* JADX INFO: renamed from: z */
    private final String[] f186673z = {null};

    /* JADX INFO: renamed from: F */
    private void m164432F(Element element, Token token) {
        FormElement formElement;
        if (element.m164276h1().m164595q() && (formElement = this.f186664q) != null) {
            formElement.m164325o1(element);
        }
        if (element.m164358u("xmlns") && !element.mo164329c("xmlns").equals(element.m164276h1().m164586D())) {
            m164716f("Invalid xmlns attribute [%s] on tag [%s]", element.mo164329c("xmlns"), element.m164278i1());
        }
        if (m164510o0() && StringUtil.m164118d(m164712a().mo164250F(), HtmlTreeBuilderState.Constants.f186702B)) {
            m164505k0(element);
        } else {
            m164712a().m164273g0(element);
        }
        m164724p(element);
    }

    /* JADX INFO: renamed from: R0 */
    private static void m164433R0(ArrayList arrayList, Element element, Element element2) {
        int iLastIndexOf = arrayList.lastIndexOf(element);
        Validate.m164095c(iLastIndexOf != -1);
        arrayList.set(iLastIndexOf, element2);
    }

    /* JADX INFO: renamed from: a0 */
    private boolean m164434a0(String str, String[] strArr, String[] strArr2) {
        String[] strArr3 = this.f186673z;
        strArr3[0] = str;
        return m164435b0(strArr3, strArr, strArr2);
    }

    /* JADX INFO: renamed from: b0 */
    private boolean m164435b0(String[] strArr, String[] strArr2, String[] strArr3) {
        int size = this.f186911e.size();
        int i3 = size - 1;
        int i4 = i3 > 100 ? size - 101 : 0;
        while (i3 >= i4) {
            Element element = (Element) this.f186911e.get(i3);
            if (element.m164276h1().m164586D().equals("http://www.w3.org/1999/xhtml")) {
                String strMo164250F = element.mo164250F();
                if (StringUtil.m164118d(strMo164250F, strArr)) {
                    return true;
                }
                if (StringUtil.m164118d(strMo164250F, strArr2)) {
                    return false;
                }
                if (strArr3 != null && StringUtil.m164118d(strMo164250F, strArr3)) {
                    return false;
                }
            }
            i3--;
        }
        return false;
    }

    /* JADX INFO: renamed from: q0 */
    static boolean m164436q0(Element element) {
        if ("http://www.w3.org/1998/Math/MathML".equals(element.m164276h1().m164586D()) && element.m164334A("annotation-xml")) {
            String strM164113b = Normalizer.m164113b(element.mo164329c("encoding"));
            if (strM164113b.equals("text/html") || strM164113b.equals("application/xhtml+xml")) {
                return true;
            }
        }
        return "http://www.w3.org/2000/svg".equals(element.m164276h1().m164586D()) && StringUtil.m164117c(element.m164278i1(), f186659J);
    }

    /* JADX INFO: renamed from: s0 */
    static boolean m164437s0(Element element) {
        return "http://www.w3.org/1998/Math/MathML".equals(element.m164276h1().m164586D()) && StringUtil.m164118d(element.mo164250F(), f186658I);
    }

    /* JADX INFO: renamed from: t0 */
    private static boolean m164438t0(Element element, Element element2) {
        return element.mo164250F().equals(element2.mo164250F()) && element.mo164269e().equals(element2.mo164269e());
    }

    /* JADX INFO: renamed from: u0 */
    static boolean m164439u0(Element element) {
        return StringUtil.m164118d(element.mo164250F(), f186657H);
    }

    /* JADX INFO: renamed from: y */
    private void m164440y(String... strArr) {
        for (int size = this.f186911e.size() - 1; size >= 0; size--) {
            Element element = (Element) this.f186911e.get(size);
            if ("http://www.w3.org/1999/xhtml".equals(element.m164276h1().m164586D()) && (StringUtil.m164117c(element.mo164250F(), strArr) || element.m164334A("html"))) {
                return;
            }
            m164720k();
        }
    }

    /* JADX INFO: renamed from: z0 */
    private static boolean m164441z0(ArrayList arrayList, Element element) {
        int size = arrayList.size();
        int i3 = size - 1;
        int i4 = i3 >= 256 ? size - 257 : 0;
        while (i3 >= i4) {
            if (((Element) arrayList.get(i3)) == element) {
                return true;
            }
            i3--;
        }
        return false;
    }

    /* JADX INFO: renamed from: A */
    void m164442A() {
        m164440y(C13832nb.f102275Q, "template");
    }

    /* JADX INFO: renamed from: A0 */
    boolean m164443A0(Element element) {
        return m164441z0(this.f186911e, element);
    }

    /* JADX INFO: renamed from: B */
    void m164444B() {
        m164440y("tr", "template");
    }

    /* JADX INFO: renamed from: B0 */
    boolean m164445B0(String[] strArr) {
        int size = this.f186911e.size();
        int i3 = size - 1;
        int i4 = i3 > 100 ? size - 101 : 0;
        while (i3 >= i4) {
            if (!StringUtil.m164118d(((Element) this.f186911e.get(i3)).mo164250F(), strArr)) {
                return true;
            }
            i3--;
        }
        return false;
    }

    /* JADX INFO: renamed from: C */
    void m164446C(String str) {
        m164461K(str);
        if (!str.equals(m164712a().mo164250F())) {
            m164453G(m164491Z0());
        }
        m164449D0(str);
    }

    /* JADX INFO: renamed from: C0 */
    HtmlTreeBuilderState m164447C0() {
        return this.f186661n;
    }

    /* JADX INFO: renamed from: D */
    Element m164448D(Token.StartTag startTag, String str, boolean z2) {
        Attributes attributesM164553c = startTag.f186788i;
        if (!z2) {
            attributesM164553c = this.f186914h.m164553c(attributesM164553c);
        }
        if (attributesM164553c != null && !attributesM164553c.isEmpty() && attributesM164553c.m164171s(this.f186914h) > 0) {
            m164716f("Dropped duplicate attribute(s) in tag [%s]", startTag.f186786g);
        }
        Tag tagM164726r = m164726r(startTag.f186785f, str, z2 ? ParseSettings.f186747d : this.f186914h);
        return tagM164726r.m164587E().equals("form") ? new FormElement(tagM164726r, null, attributesM164553c) : new Element(tagM164726r, null, attributesM164553c);
    }

    /* JADX INFO: renamed from: D0 */
    Element m164449D0(String str) {
        for (int size = this.f186911e.size() - 1; size >= 0; size--) {
            Element elementM164720k = m164720k();
            if (elementM164720k.m164297u0(str, "http://www.w3.org/1999/xhtml")) {
                return elementM164720k;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: E */
    HtmlTreeBuilderState m164450E() {
        if (this.f186667t.size() <= 0) {
            return null;
        }
        ArrayList arrayList = this.f186667t;
        return (HtmlTreeBuilderState) arrayList.get(arrayList.size() - 1);
    }

    /* JADX INFO: renamed from: E0 */
    void m164451E0(String... strArr) {
        for (int size = this.f186911e.size() - 1; size >= 0; size--) {
            Element elementM164720k = m164720k();
            if (StringUtil.m164118d(elementM164720k.mo164250F(), strArr) && "http://www.w3.org/1999/xhtml".equals(elementM164720k.m164276h1().m164586D())) {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: F0 */
    Element m164452F0(String str) {
        for (int size = this.f186911e.size() - 1; size >= 0; size--) {
            Element elementM164720k = m164720k();
            if (elementM164720k.m164334A(str)) {
                return elementM164720k;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: G */
    void m164453G(HtmlTreeBuilderState htmlTreeBuilderState) {
        if (this.f186907a.m164560b().m164549b()) {
            this.f186907a.m164560b().add(new ParseError(this.f186908b, "Unexpected %s token [%s] when in state [%s]", this.f186913g.m164617v(), this.f186913g, htmlTreeBuilderState));
        }
    }

    /* JADX INFO: renamed from: G0 */
    HtmlTreeBuilderState m164454G0() {
        if (this.f186667t.size() <= 0) {
            return null;
        }
        ArrayList arrayList = this.f186667t;
        return (HtmlTreeBuilderState) arrayList.remove(arrayList.size() - 1);
    }

    /* JADX INFO: renamed from: H */
    void m164455H(boolean z2) {
        this.f186670w = z2;
    }

    /* JADX INFO: renamed from: H0 */
    int m164456H0(Element element) {
        for (int i3 = 0; i3 < this.f186666s.size(); i3++) {
            if (element == this.f186666s.get(i3)) {
                return i3;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: I */
    boolean m164457I() {
        return this.f186670w;
    }

    /* JADX INFO: renamed from: I0 */
    boolean m164458I0(Token token, HtmlTreeBuilderState htmlTreeBuilderState) {
        return htmlTreeBuilderState.mo164530k(token, this);
    }

    /* JADX INFO: renamed from: J */
    void m164459J() {
        m164463L(false);
    }

    /* JADX INFO: renamed from: J0 */
    void m164460J0(Element element) {
        m164516w(element);
        this.f186666s.add(element);
    }

    /* JADX INFO: renamed from: K */
    void m164461K(String str) {
        while (StringUtil.m164118d(m164712a().mo164250F(), f186655F)) {
            if (str != null && m164713b(str)) {
                return;
            } else {
                m164720k();
            }
        }
    }

    /* JADX INFO: renamed from: K0 */
    void m164462K0(HtmlTreeBuilderState htmlTreeBuilderState) {
        this.f186667t.add(htmlTreeBuilderState);
    }

    /* JADX INFO: renamed from: L */
    void m164463L(boolean z2) {
        String[] strArr = z2 ? f186656G : f186655F;
        while ("http://www.w3.org/1999/xhtml".equals(m164712a().m164276h1().m164586D()) && StringUtil.m164118d(m164712a().mo164250F(), strArr)) {
            m164720k();
        }
    }

    /* JADX INFO: renamed from: L0 */
    void m164464L0(Element element, int i3) {
        m164516w(element);
        try {
            this.f186666s.add(i3, element);
        } catch (IndexOutOfBoundsException unused) {
            this.f186666s.add(element);
        }
    }

    /* JADX INFO: renamed from: M */
    Element m164465M(String str) {
        for (int size = this.f186666s.size() - 1; size >= 0; size--) {
            Element element = (Element) this.f186666s.get(size);
            if (element == null) {
                return null;
            }
            if (element.m164334A(str)) {
                return element;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: M0 */
    void m164466M0() {
        Element elementM164515v0;
        if (this.f186911e.size() > 256 || (elementM164515v0 = m164515v0()) == null || m164443A0(elementM164515v0)) {
            return;
        }
        int size = this.f186666s.size();
        int i3 = size - 12;
        if (i3 < 0) {
            i3 = 0;
        }
        boolean z2 = true;
        int i4 = size - 1;
        int i5 = i4;
        while (i5 != i3) {
            i5--;
            elementM164515v0 = (Element) this.f186666s.get(i5);
            if (elementM164515v0 == null || m164443A0(elementM164515v0)) {
                z2 = false;
                break;
            }
        }
        while (true) {
            if (!z2) {
                i5++;
                elementM164515v0 = (Element) this.f186666s.get(i5);
            }
            Validate.m164101i(elementM164515v0);
            Element element = new Element(m164727s(elementM164515v0.mo164250F(), this.f186914h), null, elementM164515v0.mo164269e().clone());
            m164432F(element, null);
            this.f186666s.set(i5, element);
            if (i5 == i4) {
                return;
            } else {
                z2 = false;
            }
        }
    }

    /* JADX INFO: renamed from: N */
    String m164467N() {
        return this.f186912f;
    }

    /* JADX INFO: renamed from: N0 */
    void m164468N0(Element element) {
        for (int size = this.f186666s.size() - 1; size >= 0; size--) {
            if (((Element) this.f186666s.get(size)) == element) {
                this.f186666s.remove(size);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: O */
    Document m164469O() {
        return this.f186910d;
    }

    /* JADX INFO: renamed from: O0 */
    boolean m164470O0(Element element) {
        for (int size = this.f186911e.size() - 1; size >= 0; size--) {
            if (((Element) this.f186911e.get(size)) == element) {
                this.f186911e.remove(size);
                m164717h(element);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: P */
    FormElement m164471P() {
        return this.f186664q;
    }

    /* JADX INFO: renamed from: P0 */
    Element m164472P0() {
        int size = this.f186666s.size();
        if (size > 0) {
            return (Element) this.f186666s.remove(size - 1);
        }
        return null;
    }

    /* JADX INFO: renamed from: Q */
    Element m164473Q(String str) {
        int size = this.f186911e.size();
        int i3 = size - 1;
        int i4 = i3 >= 256 ? size - 257 : 0;
        while (i3 >= i4) {
            Element element = (Element) this.f186911e.get(i3);
            if (element.m164297u0(str, "http://www.w3.org/1999/xhtml")) {
                return element;
            }
            i3--;
        }
        return null;
    }

    /* JADX INFO: renamed from: Q0 */
    void m164474Q0(Element element, Element element2) {
        m164433R0(this.f186666s, element, element2);
    }

    /* JADX INFO: renamed from: R */
    Element m164475R() {
        return this.f186663p;
    }

    /* JADX INFO: renamed from: S */
    List m164476S() {
        return this.f186668u;
    }

    /* JADX INFO: renamed from: S0 */
    void m164477S0(Element element, Element element2) {
        m164433R0(this.f186911e, element, element2);
    }

    /* JADX INFO: renamed from: T */
    ArrayList m164478T() {
        return this.f186911e;
    }

    /* JADX INFO: renamed from: T0 */
    void m164479T0() {
        if (!m164520y0("body")) {
            this.f186911e.add(this.f186910d.m164199o1());
        }
        m164493b1(HtmlTreeBuilderState.InBody);
    }

    /* JADX INFO: renamed from: U */
    boolean m164480U(String str) {
        return m164486X(str, f186652C);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:102:0x0154 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x0182 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:127:0x0156 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:0x015c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x005b  */
    /* JADX WARN: Failed to find 'out' block for switch in B:86:0x0115. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: U0 */
    boolean m164481U0() {
        byte b3;
        int size = this.f186911e.size();
        int i3 = size - 1;
        int i4 = i3 >= 256 ? size - 257 : 0;
        HtmlTreeBuilderState htmlTreeBuilderState = this.f186660m;
        if (this.f186911e.size() == 0) {
            m164493b1(HtmlTreeBuilderState.InBody);
        }
        boolean z2 = false;
        while (i3 >= i4) {
            Element element = (Element) this.f186911e.get(i3);
            if (i3 == i4) {
                if (this.f186672y) {
                    element = this.f186665r;
                }
                z2 = true;
            }
            String strMo164250F = element != null ? element.mo164250F() : "";
            if ("http://www.w3.org/1999/xhtml".equals(element.m164276h1().m164586D())) {
                strMo164250F.hashCode();
                switch (strMo164250F.hashCode()) {
                    case -1644953643:
                        if (!strMo164250F.equals("frameset")) {
                            b3 = -1;
                        } else {
                            b3 = 0;
                        }
                        break;
                    case -1321546630:
                        if (!strMo164250F.equals("template")) {
                            b3 = -1;
                        } else {
                            b3 = 1;
                        }
                        break;
                    case -906021636:
                        if (!strMo164250F.equals("select")) {
                            b3 = -1;
                        } else {
                            b3 = 2;
                        }
                        break;
                    case -636197633:
                        if (!strMo164250F.equals("colgroup")) {
                            b3 = -1;
                        } else {
                            b3 = 3;
                        }
                        break;
                    case 3696:
                        if (!strMo164250F.equals("td")) {
                            b3 = -1;
                        } else {
                            b3 = 4;
                        }
                        break;
                    case 3700:
                        if (!strMo164250F.equals("th")) {
                            b3 = -1;
                        } else {
                            b3 = 5;
                        }
                        break;
                    case 3710:
                        if (!strMo164250F.equals("tr")) {
                            b3 = -1;
                        } else {
                            b3 = 6;
                        }
                        break;
                    case 3029410:
                        if (!strMo164250F.equals("body")) {
                            b3 = -1;
                        } else {
                            b3 = 7;
                        }
                        break;
                    case 3198432:
                        if (!strMo164250F.equals(TtmlNode.TAG_HEAD)) {
                            b3 = -1;
                        } else {
                            b3 = 8;
                        }
                        break;
                    case 3213227:
                        if (!strMo164250F.equals("html")) {
                            b3 = -1;
                        } else {
                            b3 = 9;
                        }
                        break;
                    case 110115790:
                        if (!strMo164250F.equals(C13832nb.f102275Q)) {
                            b3 = -1;
                        } else {
                            b3 = 10;
                        }
                        break;
                    case 110157846:
                        if (!strMo164250F.equals("tbody")) {
                            b3 = -1;
                        } else {
                            b3 = Ascii.f52493VT;
                        }
                        break;
                    case 110277346:
                        if (!strMo164250F.equals("tfoot")) {
                            b3 = -1;
                        } else {
                            b3 = Ascii.f52482FF;
                        }
                        break;
                    case 110326868:
                        if (!strMo164250F.equals("thead")) {
                            b3 = -1;
                        } else {
                            b3 = Ascii.f52480CR;
                        }
                        break;
                    case 552573414:
                        if (!strMo164250F.equals("caption")) {
                            b3 = -1;
                        } else {
                            b3 = Ascii.f52490SO;
                        }
                        break;
                    default:
                        b3 = -1;
                        break;
                }
                switch (b3) {
                    case 0:
                        m164493b1(HtmlTreeBuilderState.InFrameset);
                        break;
                    case 1:
                        HtmlTreeBuilderState htmlTreeBuilderStateM164450E = m164450E();
                        Validate.m164102j(htmlTreeBuilderStateM164450E, "Bug: no template insertion mode on stack!");
                        m164493b1(htmlTreeBuilderStateM164450E);
                        break;
                    case 2:
                        m164493b1(HtmlTreeBuilderState.InSelect);
                        break;
                    case 3:
                        m164493b1(HtmlTreeBuilderState.InColumnGroup);
                        break;
                    case 4:
                    case 5:
                        if (!z2) {
                            m164493b1(HtmlTreeBuilderState.InCell);
                        } else if (z2) {
                            m164493b1(HtmlTreeBuilderState.InBody);
                        }
                        break;
                    case 6:
                        m164493b1(HtmlTreeBuilderState.InRow);
                        break;
                    case 7:
                        m164493b1(HtmlTreeBuilderState.InBody);
                        break;
                    case 8:
                        if (!z2) {
                            m164493b1(HtmlTreeBuilderState.InHead);
                        } else if (z2) {
                            m164493b1(HtmlTreeBuilderState.InBody);
                        }
                        break;
                    case 9:
                        m164493b1(this.f186663p == null ? HtmlTreeBuilderState.BeforeHead : HtmlTreeBuilderState.AfterHead);
                        break;
                    case 10:
                        m164493b1(HtmlTreeBuilderState.InTable);
                        break;
                    case 11:
                    case 12:
                    case 13:
                        m164493b1(HtmlTreeBuilderState.InTableBody);
                        break;
                    case 14:
                        m164493b1(HtmlTreeBuilderState.InCaption);
                        break;
                    default:
                        if (z2) {
                            m164493b1(HtmlTreeBuilderState.InBody);
                        }
                        break;
                }
                if (this.f186660m != htmlTreeBuilderState) {
                    return true;
                }
                return false;
            }
            i3--;
        }
        if (this.f186660m != htmlTreeBuilderState) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: V */
    boolean m164482V(String str) {
        return m164486X(str, f186651B);
    }

    /* JADX INFO: renamed from: V0 */
    void m164483V0() {
        this.f186668u.clear();
    }

    /* JADX INFO: renamed from: W */
    boolean m164484W(String str) {
        return m164486X(str, null);
    }

    /* JADX INFO: renamed from: W0 */
    void m164485W0(FormElement formElement) {
        this.f186664q = formElement;
    }

    /* JADX INFO: renamed from: X */
    boolean m164486X(String str, String[] strArr) {
        return m164434a0(str, f186650A, strArr);
    }

    /* JADX INFO: renamed from: X0 */
    void m164487X0(boolean z2) {
        this.f186671x = z2;
    }

    /* JADX INFO: renamed from: Y */
    boolean m164488Y(String[] strArr) {
        return m164435b0(strArr, f186650A, null);
    }

    /* JADX INFO: renamed from: Y0 */
    void m164489Y0(Element element) {
        this.f186663p = element;
    }

    /* JADX INFO: renamed from: Z */
    boolean m164490Z(String str) {
        for (int size = this.f186911e.size() - 1; size >= 0; size--) {
            String strMo164250F = ((Element) this.f186911e.get(size)).mo164250F();
            if (strMo164250F.equals(str)) {
                return true;
            }
            if (!StringUtil.m164118d(strMo164250F, f186654E)) {
                return false;
            }
        }
        Validate.m164093a("Should not be reachable");
        return false;
    }

    /* JADX INFO: renamed from: Z0 */
    HtmlTreeBuilderState m164491Z0() {
        return this.f186660m;
    }

    /* JADX INFO: renamed from: a1 */
    int m164492a1() {
        return this.f186667t.size();
    }

    /* JADX INFO: renamed from: b1 */
    void m164493b1(HtmlTreeBuilderState htmlTreeBuilderState) {
        this.f186660m = htmlTreeBuilderState;
    }

    /* JADX INFO: renamed from: c0 */
    boolean m164494c0(String str) {
        return m164434a0(str, f186653D, null);
    }

    /* JADX INFO: renamed from: c1 */
    boolean m164495c1(Token token) {
        if (this.f186911e.isEmpty()) {
            return true;
        }
        Element elementM164712a = m164712a();
        String strM164586D = elementM164712a.m164276h1().m164586D();
        if ("http://www.w3.org/1999/xhtml".equals(strM164586D)) {
            return true;
        }
        if (m164437s0(elementM164712a) && ((token.m164613q() && !"mglyph".equals(token.m164604e().f186786g) && !"malignmark".equals(token.m164604e().f186786g)) || token.m164608l())) {
            return true;
        }
        if ("http://www.w3.org/1998/Math/MathML".equals(strM164586D) && elementM164712a.m164334A("annotation-xml") && token.m164613q() && "svg".equals(token.m164604e().f186786g)) {
            return true;
        }
        if (m164436q0(elementM164712a) && (token.m164613q() || token.m164608l())) {
            return true;
        }
        return token.m164611o();
    }

    /* JADX INFO: renamed from: d0 */
    void m164496d0(Token.Character character) {
        m164498e0(character, m164712a());
    }

    @Override // org.jsoup.parser.TreeBuilder
    /* JADX INFO: renamed from: e */
    ParseSettings mo164497e() {
        return ParseSettings.f186746c;
    }

    /* JADX INFO: renamed from: e0 */
    void m164498e0(Token.Character character, Element element) {
        Node dataNode;
        String strMo164250F = element.mo164250F();
        String strM164620y = character.m164620y();
        if (character.m164607i()) {
            dataNode = new CDataNode(strM164620y);
        } else {
            dataNode = m164509n0(strMo164250F) ? new DataNode(strM164620y) : new TextNode(strM164620y);
        }
        element.m164273g0(dataNode);
        m164718i(dataNode);
    }

    /* JADX INFO: renamed from: f0 */
    void m164499f0(Token.Comment comment) {
        Comment comment2 = new Comment(comment.m164624z());
        m164712a().m164273g0(comment2);
        m164718i(comment2);
    }

    @Override // org.jsoup.parser.TreeBuilder
    /* JADX INFO: renamed from: g */
    protected void mo164500g(Reader reader, String str, Parser parser) {
        super.mo164500g(reader, str, parser);
        this.f186660m = HtmlTreeBuilderState.Initial;
        this.f186661n = null;
        this.f186662o = false;
        this.f186663p = null;
        this.f186664q = null;
        this.f186665r = null;
        this.f186666s = new ArrayList();
        this.f186667t = new ArrayList();
        this.f186668u = new ArrayList();
        this.f186669v = new Token.EndTag(this);
        this.f186670w = true;
        this.f186671x = false;
        this.f186672y = false;
    }

    /* JADX INFO: renamed from: g0 */
    Element m164501g0(Token.StartTag startTag) {
        Element elementM164448D = m164448D(startTag, "http://www.w3.org/1999/xhtml", false);
        m164432F(elementM164448D, startTag);
        if (startTag.m164643J()) {
            Tag tagM164276h1 = elementM164448D.m164276h1();
            if (!tagM164276h1.m164597s()) {
                tagM164276h1.m164589G();
            } else if (!tagM164276h1.m164594p()) {
                this.f186909c.m164692t("Tag [%s] cannot be self closing; not a void tag", tagM164276h1.m164587E());
            }
            this.f186909c.m164696x(TokeniserState.Data);
            this.f186909c.m164686n(this.f186669v.mo164614r().m164645L(elementM164448D.m164278i1()));
        }
        return elementM164448D;
    }

    /* JADX INFO: renamed from: h0 */
    Element m164502h0(Token.StartTag startTag) {
        Element elementM164448D = m164448D(startTag, "http://www.w3.org/1999/xhtml", false);
        m164432F(elementM164448D, startTag);
        m164720k();
        return elementM164448D;
    }

    /* JADX INFO: renamed from: i0 */
    Element m164503i0(Token.StartTag startTag, String str) {
        Element elementM164448D = m164448D(startTag, str, true);
        m164432F(elementM164448D, startTag);
        if (startTag.m164643J()) {
            elementM164448D.m164276h1().m164589G();
            m164720k();
        }
        return elementM164448D;
    }

    /* JADX INFO: renamed from: j0 */
    FormElement m164504j0(Token.StartTag startTag, boolean z2, boolean z3) {
        FormElement formElement = (FormElement) m164448D(startTag, "http://www.w3.org/1999/xhtml", false);
        if (!z3 || !m164520y0("template")) {
            m164485W0(formElement);
        }
        m164432F(formElement, startTag);
        if (!z2) {
            m164720k();
        }
        return formElement;
    }

    /* JADX INFO: renamed from: k0 */
    void m164505k0(Node node) {
        Element elementM164513u;
        Element elementM164473Q = m164473Q(C13832nb.f102275Q);
        boolean z2 = false;
        if (elementM164473Q == null) {
            elementM164513u = (Element) this.f186911e.get(0);
        } else if (elementM164473Q.mo164256L() != null) {
            elementM164513u = elementM164473Q.mo164256L();
            z2 = true;
        } else {
            elementM164513u = m164513u(elementM164473Q);
        }
        if (!z2) {
            elementM164513u.m164273g0(node);
        } else {
            Validate.m164101i(elementM164473Q);
            elementM164473Q.m164284m0(node);
        }
    }

    @Override // org.jsoup.parser.TreeBuilder
    /* JADX INFO: renamed from: l */
    protected boolean mo164506l(Token token) {
        return (m164495c1(token) ? this.f186660m : HtmlTreeBuilderState.ForeignContent).mo164530k(token, this);
    }

    /* JADX INFO: renamed from: l0 */
    void m164507l0() {
        this.f186666s.add(null);
    }

    /* JADX INFO: renamed from: m0 */
    void m164508m0(Element element, Element element2) {
        int iLastIndexOf = this.f186911e.lastIndexOf(element);
        Validate.m164095c(iLastIndexOf != -1);
        this.f186911e.add(iLastIndexOf + 1, element2);
    }

    /* JADX INFO: renamed from: n0 */
    protected boolean m164509n0(String str) {
        return str.equals("script") || str.equals(TtmlNode.TAG_STYLE);
    }

    /* JADX INFO: renamed from: o0 */
    boolean m164510o0() {
        return this.f186671x;
    }

    /* JADX INFO: renamed from: p0 */
    boolean m164511p0() {
        return this.f186672y;
    }

    /* JADX INFO: renamed from: r0 */
    boolean m164512r0(Element element) {
        return m164441z0(this.f186666s, element);
    }

    public String toString() {
        return "TreeBuilder{currentToken=" + this.f186913g + ", state=" + this.f186660m + ", currentElement=" + m164712a() + '}';
    }

    /* JADX INFO: renamed from: u */
    Element m164513u(Element element) {
        for (int size = this.f186911e.size() - 1; size >= 0; size--) {
            if (((Element) this.f186911e.get(size)) == element) {
                return (Element) this.f186911e.get(size - 1);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: v */
    void m164514v(Token.Character character) {
        this.f186668u.add(character.clone());
    }

    /* JADX INFO: renamed from: v0 */
    Element m164515v0() {
        if (this.f186666s.size() <= 0) {
            return null;
        }
        ArrayList arrayList = this.f186666s;
        return (Element) arrayList.get(arrayList.size() - 1);
    }

    /* JADX INFO: renamed from: w */
    void m164516w(Element element) {
        int size = this.f186666s.size();
        int i3 = size - 13;
        int i4 = 0;
        if (i3 < 0) {
            i3 = 0;
        }
        for (int i5 = size - 1; i5 >= i3; i5--) {
            Element element2 = (Element) this.f186666s.get(i5);
            if (element2 == null) {
                return;
            }
            if (m164438t0(element, element2)) {
                i4++;
            }
            if (i4 == 3) {
                this.f186666s.remove(i5);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: w0 */
    void m164517w0() {
        this.f186661n = this.f186660m;
    }

    /* JADX INFO: renamed from: x */
    void m164518x() {
        while (!this.f186666s.isEmpty() && m164472P0() != null) {
        }
    }

    /* JADX INFO: renamed from: x0 */
    void m164519x0(Element element) {
        if (this.f186662o) {
            return;
        }
        String strMo164328a = element.mo164328a("href");
        if (strMo164328a.length() != 0) {
            this.f186912f = strMo164328a;
            this.f186662o = true;
            this.f186910d.m164346W(strMo164328a);
        }
    }

    /* JADX INFO: renamed from: y0 */
    boolean m164520y0(String str) {
        return m164473Q(str) != null;
    }

    /* JADX INFO: renamed from: z */
    void m164521z() {
        m164440y("tbody", "tfoot", "thead", "template");
    }
}
