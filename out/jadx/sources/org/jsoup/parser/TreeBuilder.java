package org.jsoup.parser;

import java.io.Reader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.jsoup.helper.Validate;
import org.jsoup.nodes.Attributes;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;
import org.jsoup.nodes.Range;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes3.dex */
public abstract class TreeBuilder {

    /* JADX INFO: renamed from: a */
    protected Parser f186907a;

    /* JADX INFO: renamed from: b */
    CharacterReader f186908b;

    /* JADX INFO: renamed from: c */
    Tokeniser f186909c;

    /* JADX INFO: renamed from: d */
    Document f186910d;

    /* JADX INFO: renamed from: e */
    ArrayList f186911e;

    /* JADX INFO: renamed from: f */
    String f186912f;

    /* JADX INFO: renamed from: g */
    Token f186913g;

    /* JADX INFO: renamed from: h */
    ParseSettings f186914h;

    /* JADX INFO: renamed from: i */
    Map f186915i;

    /* JADX INFO: renamed from: j */
    private Token.StartTag f186916j;

    /* JADX INFO: renamed from: k */
    private final Token.EndTag f186917k = new Token.EndTag(this);

    /* JADX INFO: renamed from: l */
    boolean f186918l;

    TreeBuilder() {
    }

    /* JADX INFO: renamed from: t */
    private void m164711t(Node node, boolean z2) {
        if (this.f186918l) {
            Token token = this.f186913g;
            int iM164615t = token.m164615t();
            int iM164605f = token.m164605f();
            if (node instanceof Element) {
                Element element = (Element) node;
                if (token.m164611o()) {
                    if (element.m164301x0().m164372a()) {
                        return;
                    } else {
                        iM164615t = this.f186908b.m164403P();
                    }
                } else if (!z2 ? !(element.m164276h1().m164594p() || element.m164276h1().m164598u() || (token.m164612p() && element.mo164250F().equals(token.m164603d().f186786g))) : !(token.m164613q() && element.mo164250F().equals(token.m164604e().f186786g))) {
                }
                iM164605f = iM164615t;
            }
            node.mo164269e().m164166O(z2 ? "jsoup.start" : "jsoup.end", new Range(new Range.Position(iM164615t, this.f186908b.m164389B(iM164615t), this.f186908b.m164413f(iM164615t)), new Range.Position(iM164605f, this.f186908b.m164389B(iM164605f), this.f186908b.m164413f(iM164605f))));
        }
    }

    /* JADX INFO: renamed from: a */
    Element m164712a() {
        int size = this.f186911e.size();
        return size > 0 ? (Element) this.f186911e.get(size - 1) : this.f186910d;
    }

    /* JADX INFO: renamed from: b */
    boolean m164713b(String str) {
        Element elementM164712a;
        return this.f186911e.size() != 0 && (elementM164712a = m164712a()) != null && elementM164712a.mo164250F().equals(str) && elementM164712a.m164276h1().m164586D().equals("http://www.w3.org/1999/xhtml");
    }

    /* JADX INFO: renamed from: c */
    boolean m164714c(String str, String str2) {
        Element elementM164712a;
        return this.f186911e.size() != 0 && (elementM164712a = m164712a()) != null && elementM164712a.mo164250F().equals(str) && elementM164712a.m164276h1().m164586D().equals(str2);
    }

    /* JADX INFO: renamed from: d */
    String mo164715d() {
        return "http://www.w3.org/1999/xhtml";
    }

    /* JADX INFO: renamed from: e */
    abstract ParseSettings mo164497e();

    /* JADX INFO: renamed from: f */
    void m164716f(String str, Object... objArr) {
        ParseErrorList parseErrorListM164560b = this.f186907a.m164560b();
        if (parseErrorListM164560b.m164549b()) {
            parseErrorListM164560b.add(new ParseError(this.f186908b, str, objArr));
        }
    }

    /* JADX INFO: renamed from: g */
    void mo164500g(Reader reader, String str, Parser parser) {
        Validate.m164103k(reader, "input");
        Validate.m164103k(str, "baseUri");
        Validate.m164101i(parser);
        Document document = new Document(parser.m164559a(), str);
        this.f186910d = document;
        document.m164204t1(parser);
        this.f186907a = parser;
        this.f186914h = parser.m164565i();
        this.f186908b = new CharacterReader(reader);
        this.f186918l = parser.m164563f();
        this.f186908b.m164407V(parser.m164562e() || this.f186918l);
        this.f186909c = new Tokeniser(this);
        this.f186911e = new ArrayList(32);
        this.f186915i = new HashMap();
        Token.StartTag startTag = new Token.StartTag(this);
        this.f186916j = startTag;
        this.f186913g = startTag;
        this.f186912f = str;
    }

    /* JADX INFO: renamed from: h */
    void m164717h(Node node) {
        m164711t(node, false);
    }

    /* JADX INFO: renamed from: i */
    void m164718i(Node node) {
        m164711t(node, true);
    }

    /* JADX INFO: renamed from: j */
    Document m164719j(Reader reader, String str, Parser parser) {
        mo164500g(reader, str, parser);
        m164725q();
        this.f186908b.m164411d();
        this.f186908b = null;
        this.f186909c = null;
        this.f186911e = null;
        this.f186915i = null;
        return this.f186910d;
    }

    /* JADX INFO: renamed from: k */
    final Element m164720k() {
        Element element = (Element) this.f186911e.remove(this.f186911e.size() - 1);
        m164717h(element);
        return element;
    }

    /* JADX INFO: renamed from: l */
    abstract boolean mo164506l(Token token);

    /* JADX INFO: renamed from: m */
    boolean m164721m(String str) {
        Token token = this.f186913g;
        Token.EndTag endTag = this.f186917k;
        return token == endTag ? mo164506l(new Token.EndTag(this).m164645L(str)) : mo164506l(endTag.mo164614r().m164645L(str));
    }

    /* JADX INFO: renamed from: n */
    boolean m164722n(String str) {
        Token.StartTag startTag = this.f186916j;
        return this.f186913g == startTag ? mo164506l(new Token.StartTag(this).m164645L(str)) : mo164506l(startTag.mo164614r().m164645L(str));
    }

    /* JADX INFO: renamed from: o */
    boolean m164723o(String str, Attributes attributes) {
        Token.StartTag startTag = this.f186916j;
        if (this.f186913g == startTag) {
            return mo164506l(new Token.StartTag(this).m164631T(str, attributes));
        }
        startTag.mo164614r();
        startTag.m164631T(str, attributes);
        return mo164506l(startTag);
    }

    /* JADX INFO: renamed from: p */
    final void m164724p(Element element) {
        this.f186911e.add(element);
        m164718i(element);
    }

    /* JADX INFO: renamed from: q */
    void m164725q() {
        Tokeniser tokeniser = this.f186909c;
        Token.TokenType tokenType = Token.TokenType.EOF;
        while (true) {
            Token tokenM164695w = tokeniser.m164695w();
            this.f186913g = tokenM164695w;
            mo164506l(tokenM164695w);
            if (tokenM164695w.f186773b == tokenType) {
                break;
            } else {
                tokenM164695w.mo164614r();
            }
        }
        while (!this.f186911e.isEmpty()) {
            m164720k();
        }
    }

    /* JADX INFO: renamed from: r */
    Tag m164726r(String str, String str2, ParseSettings parseSettings) {
        Tag tag = (Tag) this.f186915i.get(str);
        if (tag != null && tag.m164586D().equals(str2)) {
            return tag;
        }
        Tag tagM164571I = Tag.m164571I(str, str2, parseSettings);
        this.f186915i.put(str, tagM164571I);
        return tagM164571I;
    }

    /* JADX INFO: renamed from: s */
    Tag m164727s(String str, ParseSettings parseSettings) {
        return m164726r(str, mo164715d(), parseSettings);
    }
}
