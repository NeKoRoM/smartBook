package org.jsoup.parser;

import java.io.Reader;
import org.jsoup.helper.Validate;
import org.jsoup.nodes.Attributes;
import org.jsoup.nodes.CDataNode;
import org.jsoup.nodes.Comment;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.DocumentType;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Entities;
import org.jsoup.nodes.LeafNode;
import org.jsoup.nodes.TextNode;
import org.jsoup.nodes.XmlDeclaration;

/* JADX INFO: loaded from: classes10.dex */
public class XmlTreeBuilder extends TreeBuilder {

    /* JADX INFO: renamed from: org.jsoup.parser.XmlTreeBuilder$1 */
    /* JADX INFO: loaded from: classes14.dex */
    static /* synthetic */ class C259071 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f186919a;

        static {
            int[] iArr = new int[Token.TokenType.values().length];
            f186919a = iArr;
            try {
                iArr[Token.TokenType.StartTag.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f186919a[Token.TokenType.EndTag.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f186919a[Token.TokenType.Comment.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f186919a[Token.TokenType.Character.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f186919a[Token.TokenType.Doctype.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f186919a[Token.TokenType.EOF.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    @Override // org.jsoup.parser.TreeBuilder
    /* JADX INFO: renamed from: d */
    public String mo164715d() {
        return "http://www.w3.org/XML/1998/namespace";
    }

    @Override // org.jsoup.parser.TreeBuilder
    /* JADX INFO: renamed from: e */
    ParseSettings mo164497e() {
        return ParseSettings.f186747d;
    }

    @Override // org.jsoup.parser.TreeBuilder
    /* JADX INFO: renamed from: g */
    protected void mo164500g(Reader reader, String str, Parser parser) {
        super.mo164500g(reader, str, parser);
        this.f186911e.add(this.f186910d);
        this.f186910d.m164203s1().m164223q(Document.OutputSettings.Syntax.xml).m164214e(Entities.EscapeMode.xhtml).m164220n(false);
    }

    @Override // org.jsoup.parser.TreeBuilder
    /* JADX INFO: renamed from: l */
    protected boolean mo164506l(Token token) {
        this.f186913g = token;
        switch (C259071.f186919a[token.f186773b.ordinal()]) {
            case 1:
                m164731x(token.m164604e());
                break;
            case 2:
                m164733z(token.m164603d());
                break;
            case 3:
                m164729v(token.m164601b());
                break;
            case 4:
                m164728u(token.m164600a());
                break;
            case 5:
                m164730w(token.m164602c());
                break;
            case 6:
                break;
            default:
                Validate.m164093a("Unexpected token type: " + token.f186773b);
                break;
        }
        return true;
    }

    /* JADX INFO: renamed from: u */
    void m164728u(Token.Character character) {
        String strM164620y = character.m164620y();
        m164732y(character.m164607i() ? new CDataNode(strM164620y) : new TextNode(strM164620y));
    }

    /* JADX INFO: renamed from: v */
    void m164729v(Token.Comment comment) {
        XmlDeclaration xmlDeclarationM164190f0;
        Comment comment2 = new Comment(comment.m164624z());
        if (comment.f186779h && comment2.m164193i0() && (xmlDeclarationM164190f0 = comment2.m164190f0()) != null) {
            comment2 = xmlDeclarationM164190f0;
        }
        m164732y(comment2);
    }

    /* JADX INFO: renamed from: w */
    void m164730w(Token.Doctype doctype) {
        DocumentType documentType = new DocumentType(this.f186914h.m164554d(doctype.m164626w()), doctype.m164628y(), doctype.m164629z());
        documentType.m164228g0(doctype.m164627x());
        m164732y(documentType);
    }

    /* JADX INFO: renamed from: x */
    void m164731x(Token.StartTag startTag) {
        Tag tagM164727s = m164727s(startTag.m164644K(), this.f186914h);
        Attributes attributes = startTag.f186788i;
        if (attributes != null) {
            attributes.m164171s(this.f186914h);
        }
        Element element = new Element(tagM164727s, null, this.f186914h.m164553c(startTag.f186788i));
        m164712a().m164273g0(element);
        m164724p(element);
        if (startTag.m164643J()) {
            tagM164727s.m164589G();
            m164720k();
        }
    }

    /* JADX INFO: renamed from: y */
    void m164732y(LeafNode leafNode) {
        m164712a().m164273g0(leafNode);
        m164718i(leafNode);
    }

    /* JADX INFO: renamed from: z */
    protected void m164733z(Token.EndTag endTag) {
        Element element;
        String strM164554d = this.f186914h.m164554d(endTag.f186785f);
        int size = this.f186911e.size();
        int i3 = size + (-1) >= 256 ? size - 257 : 0;
        int size2 = this.f186911e.size() - 1;
        while (true) {
            if (size2 < i3) {
                element = null;
                break;
            }
            element = (Element) this.f186911e.get(size2);
            if (element.mo164183C().equals(strM164554d)) {
                break;
            } else {
                size2--;
            }
        }
        if (element == null) {
            return;
        }
        for (int size3 = this.f186911e.size() - 1; size3 >= 0 && m164720k() != element; size3--) {
        }
    }
}
