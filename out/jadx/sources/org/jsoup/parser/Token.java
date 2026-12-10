package org.jsoup.parser;

import java.util.HashMap;
import java.util.Map;
import okio.Utf8;
import org.jsoup.helper.Validate;
import org.jsoup.internal.Normalizer;
import org.jsoup.nodes.Attributes;
import org.jsoup.nodes.Range;

/* JADX INFO: loaded from: classes8.dex */
abstract class Token {

    /* JADX INFO: renamed from: b */
    final TokenType f186773b;

    /* JADX INFO: renamed from: c */
    private int f186774c;

    /* JADX INFO: renamed from: d */
    private int f186775d;

    /* JADX INFO: loaded from: classes7.dex */
    static final class CData extends Character {
        CData(String str) {
            m164619x(str);
        }

        @Override // org.jsoup.parser.Token.Character
        public String toString() {
            return "<![CDATA[" + m164620y() + "]]>";
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    static class Character extends Token implements Cloneable {

        /* JADX INFO: renamed from: f */
        private String f186776f;

        Character() {
            super(TokenType.Character);
        }

        @Override // org.jsoup.parser.Token
        /* JADX INFO: renamed from: r */
        Token mo164614r() {
            super.mo164614r();
            this.f186776f = null;
            return this;
        }

        public String toString() {
            return m164620y();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
        public Character clone() {
            try {
                return (Character) super.clone();
            } catch (CloneNotSupportedException e3) {
                throw new RuntimeException(e3);
            }
        }

        /* JADX INFO: renamed from: x */
        Character m164619x(String str) {
            this.f186776f = str;
            return this;
        }

        /* JADX INFO: renamed from: y */
        String m164620y() {
            return this.f186776f;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    static final class Comment extends Token {

        /* JADX INFO: renamed from: f */
        private final StringBuilder f186777f;

        /* JADX INFO: renamed from: g */
        private String f186778g;

        /* JADX INFO: renamed from: h */
        boolean f186779h;

        Comment() {
            super(TokenType.Comment);
            this.f186777f = new StringBuilder();
            this.f186779h = false;
        }

        /* JADX INFO: renamed from: y */
        private void m164621y() {
            String str = this.f186778g;
            if (str != null) {
                this.f186777f.append(str);
                this.f186778g = null;
            }
        }

        @Override // org.jsoup.parser.Token
        /* JADX INFO: renamed from: r */
        Token mo164614r() {
            super.mo164614r();
            Token.m164599s(this.f186777f);
            this.f186778g = null;
            this.f186779h = false;
            return this;
        }

        public String toString() {
            return "<!--" + m164624z() + "-->";
        }

        /* JADX INFO: renamed from: w */
        Comment m164622w(char c3) {
            m164621y();
            this.f186777f.append(c3);
            return this;
        }

        /* JADX INFO: renamed from: x */
        Comment m164623x(String str) {
            m164621y();
            if (this.f186777f.length() == 0) {
                this.f186778g = str;
            } else {
                this.f186777f.append(str);
            }
            return this;
        }

        /* JADX INFO: renamed from: z */
        String m164624z() {
            String str = this.f186778g;
            return str != null ? str : this.f186777f.toString();
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    static final class Doctype extends Token {

        /* JADX INFO: renamed from: f */
        final StringBuilder f186780f;

        /* JADX INFO: renamed from: g */
        String f186781g;

        /* JADX INFO: renamed from: h */
        final StringBuilder f186782h;

        /* JADX INFO: renamed from: i */
        final StringBuilder f186783i;

        /* JADX INFO: renamed from: j */
        boolean f186784j;

        Doctype() {
            super(TokenType.Doctype);
            this.f186780f = new StringBuilder();
            this.f186781g = null;
            this.f186782h = new StringBuilder();
            this.f186783i = new StringBuilder();
            this.f186784j = false;
        }

        /* JADX INFO: renamed from: A */
        public boolean m164625A() {
            return this.f186784j;
        }

        @Override // org.jsoup.parser.Token
        /* JADX INFO: renamed from: r */
        Token mo164614r() {
            super.mo164614r();
            Token.m164599s(this.f186780f);
            this.f186781g = null;
            Token.m164599s(this.f186782h);
            Token.m164599s(this.f186783i);
            this.f186784j = false;
            return this;
        }

        public String toString() {
            return "<!doctype " + m164626w() + ">";
        }

        /* JADX INFO: renamed from: w */
        String m164626w() {
            return this.f186780f.toString();
        }

        /* JADX INFO: renamed from: x */
        String m164627x() {
            return this.f186781g;
        }

        /* JADX INFO: renamed from: y */
        String m164628y() {
            return this.f186782h.toString();
        }

        /* JADX INFO: renamed from: z */
        public String m164629z() {
            return this.f186783i.toString();
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static final class EOF extends Token {
        EOF() {
            super(TokenType.EOF);
        }

        @Override // org.jsoup.parser.Token
        /* JADX INFO: renamed from: r */
        Token mo164614r() {
            super.mo164614r();
            return this;
        }

        public String toString() {
            return "";
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static final class EndTag extends Tag {
        EndTag(TreeBuilder treeBuilder) {
            super(TokenType.EndTag, treeBuilder);
        }

        public String toString() {
            return "</" + m164649R() + ">";
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static final class StartTag extends Tag {
        StartTag(TreeBuilder treeBuilder) {
            super(TokenType.StartTag, treeBuilder);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // org.jsoup.parser.Token.Tag, org.jsoup.parser.Token
        /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
        public Tag mo164614r() {
            super.mo164614r();
            this.f186788i = null;
            return this;
        }

        /* JADX INFO: renamed from: T */
        StartTag m164631T(String str, Attributes attributes) {
            this.f186785f = str;
            this.f186788i = attributes;
            this.f186786g = ParseSettings.m164551a(str);
            return this;
        }

        public String toString() {
            String str = m164643J() ? "/>" : ">";
            if (!m164642I() || this.f186788i.size() <= 0) {
                return "<" + m164649R() + str;
            }
            return "<" + m164649R() + " " + this.f186788i.toString() + str;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    static abstract class Tag extends Token {

        /* JADX INFO: renamed from: f */
        protected String f186785f;

        /* JADX INFO: renamed from: g */
        protected String f186786g;

        /* JADX INFO: renamed from: h */
        boolean f186787h;

        /* JADX INFO: renamed from: i */
        Attributes f186788i;

        /* JADX INFO: renamed from: j */
        private String f186789j;

        /* JADX INFO: renamed from: k */
        private final StringBuilder f186790k;

        /* JADX INFO: renamed from: l */
        private boolean f186791l;

        /* JADX INFO: renamed from: m */
        private String f186792m;

        /* JADX INFO: renamed from: n */
        private final StringBuilder f186793n;

        /* JADX INFO: renamed from: o */
        private boolean f186794o;

        /* JADX INFO: renamed from: p */
        private boolean f186795p;

        /* JADX INFO: renamed from: q */
        final TreeBuilder f186796q;

        /* JADX INFO: renamed from: r */
        final boolean f186797r;

        /* JADX INFO: renamed from: s */
        int f186798s;

        /* JADX INFO: renamed from: t */
        int f186799t;

        /* JADX INFO: renamed from: u */
        int f186800u;

        /* JADX INFO: renamed from: v */
        int f186801v;

        Tag(TokenType tokenType, TreeBuilder treeBuilder) {
            super(tokenType);
            this.f186787h = false;
            this.f186790k = new StringBuilder();
            this.f186791l = false;
            this.f186793n = new StringBuilder();
            this.f186794o = false;
            this.f186795p = false;
            this.f186796q = treeBuilder;
            this.f186797r = treeBuilder.f186918l;
        }

        /* JADX INFO: renamed from: D */
        private void m164632D(int i3, int i4) {
            this.f186791l = true;
            String str = this.f186789j;
            if (str != null) {
                this.f186790k.append(str);
                this.f186789j = null;
            }
            if (this.f186797r) {
                int i5 = this.f186798s;
                if (i5 > -1) {
                    i3 = i5;
                }
                this.f186798s = i3;
                this.f186799t = i4;
            }
        }

        /* JADX INFO: renamed from: E */
        private void m164633E(int i3, int i4) {
            this.f186794o = true;
            String str = this.f186792m;
            if (str != null) {
                this.f186793n.append(str);
                this.f186792m = null;
            }
            if (this.f186797r) {
                int i5 = this.f186800u;
                if (i5 > -1) {
                    i3 = i5;
                }
                this.f186800u = i3;
                this.f186801v = i4;
            }
        }

        /* JADX INFO: renamed from: P */
        private void m164634P() {
            Token.m164599s(this.f186790k);
            this.f186789j = null;
            this.f186791l = false;
            Token.m164599s(this.f186793n);
            this.f186792m = null;
            this.f186795p = false;
            this.f186794o = false;
            if (this.f186797r) {
                this.f186801v = -1;
                this.f186800u = -1;
                this.f186799t = -1;
                this.f186798s = -1;
            }
        }

        /* JADX INFO: renamed from: S */
        private void m164635S(String str) {
            if (this.f186797r && m164613q()) {
                TreeBuilder treeBuilder = m164604e().f186796q;
                CharacterReader characterReader = treeBuilder.f186908b;
                boolean zM164555e = treeBuilder.f186914h.m164555e();
                Map map = (Map) this.f186788i.m164164M("jsoup.attrs");
                if (map == null) {
                    map = new HashMap();
                    this.f186788i.m164166O("jsoup.attrs", map);
                }
                if (!zM164555e) {
                    str = Normalizer.m164112a(str);
                }
                if (map.containsKey(str)) {
                    return;
                }
                if (!this.f186794o) {
                    int i3 = this.f186799t;
                    this.f186801v = i3;
                    this.f186800u = i3;
                }
                int i4 = this.f186798s;
                Range.Position position = new Range.Position(i4, characterReader.m164389B(i4), characterReader.m164413f(this.f186798s));
                int i5 = this.f186799t;
                Range range = new Range(position, new Range.Position(i5, characterReader.m164389B(i5), characterReader.m164413f(this.f186799t)));
                int i6 = this.f186800u;
                Range.Position position2 = new Range.Position(i6, characterReader.m164389B(i6), characterReader.m164413f(this.f186800u));
                int i7 = this.f186801v;
                map.put(str, new Range.AttributeRange(range, new Range(position2, new Range.Position(i7, characterReader.m164389B(i7), characterReader.m164413f(this.f186801v)))));
            }
        }

        /* JADX INFO: renamed from: A */
        final void m164636A(int[] iArr, int i3, int i4) {
            m164633E(i3, i4);
            for (int i5 : iArr) {
                this.f186793n.appendCodePoint(i5);
            }
        }

        /* JADX INFO: renamed from: B */
        final void m164637B(char c3) {
            m164638C(String.valueOf(c3));
        }

        /* JADX INFO: renamed from: C */
        final void m164638C(String str) {
            String strReplace = str.replace((char) 0, Utf8.REPLACEMENT_CHARACTER);
            String str2 = this.f186785f;
            if (str2 != null) {
                strReplace = str2.concat(strReplace);
            }
            this.f186785f = strReplace;
            this.f186786g = ParseSettings.m164551a(strReplace);
        }

        /* JADX INFO: renamed from: F */
        final void m164639F() {
            if (this.f186791l) {
                m164646M();
            }
        }

        /* JADX INFO: renamed from: G */
        final boolean m164640G(String str) {
            Attributes attributes = this.f186788i;
            return attributes != null && attributes.m164174w(str);
        }

        /* JADX INFO: renamed from: H */
        final boolean m164641H(String str) {
            Attributes attributes = this.f186788i;
            return attributes != null && attributes.m164175x(str);
        }

        /* JADX INFO: renamed from: I */
        final boolean m164642I() {
            return this.f186788i != null;
        }

        /* JADX INFO: renamed from: J */
        final boolean m164643J() {
            return this.f186787h;
        }

        /* JADX INFO: renamed from: K */
        final String m164644K() {
            String str = this.f186785f;
            Validate.m164094b(str == null || str.length() == 0);
            return this.f186785f;
        }

        /* JADX INFO: renamed from: L */
        final Tag m164645L(String str) {
            this.f186785f = str;
            this.f186786g = ParseSettings.m164551a(str);
            return this;
        }

        /* JADX INFO: renamed from: M */
        final void m164646M() {
            String string;
            if (this.f186788i == null) {
                this.f186788i = new Attributes();
            }
            if (this.f186791l && this.f186788i.size() < 512) {
                String strTrim = (this.f186790k.length() > 0 ? this.f186790k.toString() : this.f186789j).trim();
                if (strTrim.length() > 0) {
                    if (this.f186794o) {
                        string = this.f186793n.length() > 0 ? this.f186793n.toString() : this.f186792m;
                    } else {
                        string = this.f186795p ? "" : null;
                    }
                    this.f186788i.m164167e(strTrim, string);
                    m164635S(strTrim);
                }
            }
            m164634P();
        }

        /* JADX INFO: renamed from: N */
        final String m164647N() {
            return this.f186786g;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // org.jsoup.parser.Token
        /* JADX INFO: renamed from: O */
        public Tag mo164614r() {
            super.mo164614r();
            this.f186785f = null;
            this.f186786g = null;
            this.f186787h = false;
            this.f186788i = null;
            m164634P();
            return this;
        }

        /* JADX INFO: renamed from: Q */
        final void m164648Q() {
            this.f186795p = true;
        }

        /* JADX INFO: renamed from: R */
        final String m164649R() {
            String str = this.f186785f;
            return str != null ? str : "[unset]";
        }

        /* JADX INFO: renamed from: w */
        final void m164650w(char c3, int i3, int i4) {
            m164632D(i3, i4);
            this.f186790k.append(c3);
        }

        /* JADX INFO: renamed from: x */
        final void m164651x(String str, int i3, int i4) {
            String strReplace = str.replace((char) 0, Utf8.REPLACEMENT_CHARACTER);
            m164632D(i3, i4);
            if (this.f186790k.length() == 0) {
                this.f186789j = strReplace;
            } else {
                this.f186790k.append(strReplace);
            }
        }

        /* JADX INFO: renamed from: y */
        final void m164652y(char c3, int i3, int i4) {
            m164633E(i3, i4);
            this.f186793n.append(c3);
        }

        /* JADX INFO: renamed from: z */
        final void m164653z(String str, int i3, int i4) {
            m164633E(i3, i4);
            if (this.f186793n.length() == 0) {
                this.f186792m = str;
            } else {
                this.f186793n.append(str);
            }
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    public enum TokenType {
        Doctype,
        StartTag,
        EndTag,
        Comment,
        Character,
        EOF
    }

    private Token(TokenType tokenType) {
        this.f186775d = -1;
        this.f186773b = tokenType;
    }

    /* JADX INFO: renamed from: s */
    static void m164599s(StringBuilder sb) {
        if (sb != null) {
            sb.delete(0, sb.length());
        }
    }

    /* JADX INFO: renamed from: a */
    final Character m164600a() {
        return (Character) this;
    }

    /* JADX INFO: renamed from: b */
    final Comment m164601b() {
        return (Comment) this;
    }

    /* JADX INFO: renamed from: c */
    final Doctype m164602c() {
        return (Doctype) this;
    }

    /* JADX INFO: renamed from: d */
    final EndTag m164603d() {
        return (EndTag) this;
    }

    /* JADX INFO: renamed from: e */
    final StartTag m164604e() {
        return (StartTag) this;
    }

    /* JADX INFO: renamed from: f */
    int m164605f() {
        return this.f186775d;
    }

    /* JADX INFO: renamed from: h */
    void m164606h(int i3) {
        this.f186775d = i3;
    }

    /* JADX INFO: renamed from: i */
    final boolean m164607i() {
        return this instanceof CData;
    }

    /* JADX INFO: renamed from: l */
    final boolean m164608l() {
        return this.f186773b == TokenType.Character;
    }

    /* JADX INFO: renamed from: m */
    final boolean m164609m() {
        return this.f186773b == TokenType.Comment;
    }

    /* JADX INFO: renamed from: n */
    final boolean m164610n() {
        return this.f186773b == TokenType.Doctype;
    }

    /* JADX INFO: renamed from: o */
    final boolean m164611o() {
        return this.f186773b == TokenType.EOF;
    }

    /* JADX INFO: renamed from: p */
    final boolean m164612p() {
        return this.f186773b == TokenType.EndTag;
    }

    /* JADX INFO: renamed from: q */
    final boolean m164613q() {
        return this.f186773b == TokenType.StartTag;
    }

    /* JADX INFO: renamed from: r */
    Token mo164614r() {
        this.f186774c = -1;
        this.f186775d = -1;
        return this;
    }

    /* JADX INFO: renamed from: t */
    int m164615t() {
        return this.f186774c;
    }

    /* JADX INFO: renamed from: u */
    void m164616u(int i3) {
        this.f186774c = i3;
    }

    /* JADX INFO: renamed from: v */
    String m164617v() {
        return getClass().getSimpleName();
    }
}
