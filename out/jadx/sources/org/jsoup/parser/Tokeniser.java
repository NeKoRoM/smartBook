package org.jsoup.parser;

import com.json.C13832nb;
import com.kursx.smartbook.p211db.model.Word;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import java.util.Arrays;
import org.jsoup.helper.Validate;
import org.jsoup.nodes.Entities;

/* JADX INFO: loaded from: classes5.dex */
final class Tokeniser {

    /* JADX INFO: renamed from: u */
    private static final char[] f186813u;

    /* JADX INFO: renamed from: v */
    static final int[] f186814v = {8364, TsExtractor.TS_STREAM_TYPE_AC3, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, 352, 8249, 338, 141, 381, 143, 144, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, 353, 8250, 339, 157, 382, 376};

    /* JADX INFO: renamed from: a */
    private final CharacterReader f186815a;

    /* JADX INFO: renamed from: b */
    private final ParseErrorList f186816b;

    /* JADX INFO: renamed from: i */
    final Token.StartTag f186823i;

    /* JADX INFO: renamed from: j */
    final Token.EndTag f186824j;

    /* JADX INFO: renamed from: k */
    Token.Tag f186825k;

    /* JADX INFO: renamed from: o */
    private String f186829o;

    /* JADX INFO: renamed from: p */
    private String f186830p;

    /* JADX INFO: renamed from: q */
    private int f186831q;

    /* JADX INFO: renamed from: c */
    private TokeniserState f186817c = TokeniserState.Data;

    /* JADX INFO: renamed from: d */
    private Token f186818d = null;

    /* JADX INFO: renamed from: e */
    private boolean f186819e = false;

    /* JADX INFO: renamed from: f */
    private String f186820f = null;

    /* JADX INFO: renamed from: g */
    private final StringBuilder f186821g = new StringBuilder(1024);

    /* JADX INFO: renamed from: h */
    final StringBuilder f186822h = new StringBuilder(1024);

    /* JADX INFO: renamed from: l */
    final Token.Character f186826l = new Token.Character();

    /* JADX INFO: renamed from: m */
    final Token.Doctype f186827m = new Token.Doctype();

    /* JADX INFO: renamed from: n */
    final Token.Comment f186828n = new Token.Comment();

    /* JADX INFO: renamed from: r */
    private int f186832r = -1;

    /* JADX INFO: renamed from: s */
    private final int[] f186833s = new int[1];

    /* JADX INFO: renamed from: t */
    private final int[] f186834t = new int[2];

    /* JADX INFO: renamed from: org.jsoup.parser.Tokeniser$1 */
    /* JADX INFO: loaded from: classes2.dex */
    static /* synthetic */ class C258391 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f186835a;

        static {
            int[] iArr = new int[TokeniserState.values().length];
            f186835a = iArr;
            try {
                iArr[TokeniserState.TagOpen.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f186835a[TokeniserState.Data.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    static {
        char[] cArr = {'\t', '\n', '\r', '\f', ' ', '<', '&'};
        f186813u = cArr;
        Arrays.sort(cArr);
    }

    Tokeniser(TreeBuilder treeBuilder) {
        Token.StartTag startTag = new Token.StartTag(treeBuilder);
        this.f186823i = startTag;
        this.f186825k = startTag;
        this.f186824j = new Token.EndTag(treeBuilder);
        this.f186815a = treeBuilder.f186908b;
        this.f186816b = treeBuilder.f186907a.m164560b();
    }

    /* JADX INFO: renamed from: d */
    private void m164673d(String str, Object... objArr) {
        if (this.f186816b.m164549b()) {
            this.f186816b.add(new ParseError(this.f186815a, String.format("Invalid character reference: " + str, objArr)));
        }
    }

    /* JADX INFO: renamed from: a */
    void m164674a(TokeniserState tokeniserState) {
        m164696x(tokeniserState);
        this.f186815a.m164410a();
    }

    /* JADX INFO: renamed from: b */
    String m164675b() {
        return this.f186829o;
    }

    /* JADX INFO: renamed from: c */
    String m164676c() {
        if (this.f186830p == null) {
            this.f186830p = "</" + this.f186829o;
        }
        return this.f186830p;
    }

    /* JADX INFO: renamed from: e */
    int[] m164677e(Character ch, boolean z2) {
        int iIntValue;
        if (this.f186815a.m164430w()) {
            return null;
        }
        if ((ch != null && ch.charValue() == this.f186815a.m164429v()) || this.f186815a.m164396I(f186813u)) {
            return null;
        }
        int[] iArr = this.f186833s;
        this.f186815a.m164390C();
        if (this.f186815a.m164391D("#")) {
            boolean zM164392E = this.f186815a.m164392E("X");
            CharacterReader characterReader = this.f186815a;
            String strM164418k = zM164392E ? characterReader.m164418k() : characterReader.m164417j();
            if (strM164418k.length() == 0) {
                m164673d("numeric reference with no numerals", new Object[0]);
                this.f186815a.m164406T();
                return null;
            }
            this.f186815a.m164409X();
            if (!this.f186815a.m164391D(Word.TAGS_SPLITTER)) {
                m164673d("missing semicolon on [&#%s]", strM164418k);
            }
            try {
                iIntValue = Integer.valueOf(strM164418k, zM164392E ? 16 : 10).intValue();
            } catch (NumberFormatException unused) {
                iIntValue = -1;
            }
            if (iIntValue == -1 || iIntValue > 1114111) {
                m164673d("character [%s] outside of valid range", Integer.valueOf(iIntValue));
                iArr[0] = 65533;
            } else {
                if (iIntValue >= 128) {
                    int[] iArr2 = f186814v;
                    if (iIntValue < iArr2.length + 128) {
                        m164673d("character [%s] is not a valid unicode code point", Integer.valueOf(iIntValue));
                        iIntValue = iArr2[iIntValue - 128];
                    }
                }
                iArr[0] = iIntValue;
            }
            return iArr;
        }
        String strM164420m = this.f186815a.m164420m();
        boolean zM164393F = this.f186815a.m164393F(';');
        if (!Entities.m164308f(strM164420m) && (!Entities.m164309g(strM164420m) || !zM164393F)) {
            this.f186815a.m164406T();
            if (zM164393F) {
                m164673d("invalid named reference [%s]", strM164420m);
            }
            return null;
        }
        if (z2 && (this.f186815a.m164400M() || this.f186815a.m164398K() || this.f186815a.m164395H(C13832nb.f102278T, '-', '_'))) {
            this.f186815a.m164406T();
            return null;
        }
        this.f186815a.m164409X();
        if (!this.f186815a.m164391D(Word.TAGS_SPLITTER)) {
            m164673d("missing semicolon on [&%s]", strM164420m);
        }
        int iM164306d = Entities.m164306d(strM164420m, this.f186834t);
        if (iM164306d == 1) {
            iArr[0] = this.f186834t[0];
            return iArr;
        }
        if (iM164306d == 2) {
            return this.f186834t;
        }
        Validate.m164093a("Unexpected characters returned for " + strM164420m);
        return this.f186834t;
    }

    /* JADX INFO: renamed from: f */
    void m164678f() {
        this.f186828n.mo164614r();
        this.f186828n.f186779h = true;
    }

    /* JADX INFO: renamed from: g */
    void m164679g() {
        this.f186828n.mo164614r();
    }

    /* JADX INFO: renamed from: h */
    void m164680h() {
        this.f186827m.mo164614r();
    }

    /* JADX INFO: renamed from: i */
    Token.Tag m164681i(boolean z2) {
        Token.Tag tagMo164614r = z2 ? this.f186823i.mo164614r() : this.f186824j.mo164614r();
        this.f186825k = tagMo164614r;
        return tagMo164614r;
    }

    /* JADX INFO: renamed from: j */
    void m164682j() {
        Token.m164599s(this.f186822h);
    }

    /* JADX INFO: renamed from: k */
    void m164683k(char c3) {
        if (this.f186820f == null) {
            this.f186820f = String.valueOf(c3);
        } else {
            if (this.f186821g.length() == 0) {
                this.f186821g.append(this.f186820f);
            }
            this.f186821g.append(c3);
        }
        this.f186826l.m164616u(this.f186832r);
        this.f186826l.m164606h(this.f186815a.m164403P());
    }

    /* JADX INFO: renamed from: l */
    void m164684l(String str) {
        if (this.f186820f == null) {
            this.f186820f = str;
        } else {
            if (this.f186821g.length() == 0) {
                this.f186821g.append(this.f186820f);
            }
            this.f186821g.append(str);
        }
        this.f186826l.m164616u(this.f186832r);
        this.f186826l.m164606h(this.f186815a.m164403P());
    }

    /* JADX INFO: renamed from: m */
    void m164685m(StringBuilder sb) {
        if (this.f186820f == null) {
            this.f186820f = sb.toString();
        } else {
            if (this.f186821g.length() == 0) {
                this.f186821g.append(this.f186820f);
            }
            this.f186821g.append((CharSequence) sb);
        }
        this.f186826l.m164616u(this.f186832r);
        this.f186826l.m164606h(this.f186815a.m164403P());
    }

    /* JADX INFO: renamed from: n */
    void m164686n(Token token) {
        Validate.m164094b(this.f186819e);
        this.f186818d = token;
        this.f186819e = true;
        token.m164616u(this.f186831q);
        token.m164606h(this.f186815a.m164403P());
        this.f186832r = -1;
        Token.TokenType tokenType = token.f186773b;
        if (tokenType == Token.TokenType.StartTag) {
            this.f186829o = ((Token.StartTag) token).f186785f;
            this.f186830p = null;
        } else if (tokenType == Token.TokenType.EndTag) {
            Token.EndTag endTag = (Token.EndTag) token;
            if (endTag.m164642I()) {
                m164692t("Attributes incorrectly present on end tag [/%s]", endTag.m164647N());
            }
        }
    }

    /* JADX INFO: renamed from: o */
    void m164687o(int[] iArr) {
        m164684l(new String(iArr, 0, iArr.length));
    }

    /* JADX INFO: renamed from: p */
    void m164688p() {
        m164686n(this.f186828n);
    }

    /* JADX INFO: renamed from: q */
    void m164689q() {
        m164686n(this.f186827m);
    }

    /* JADX INFO: renamed from: r */
    void m164690r() {
        this.f186825k.m164639F();
        m164686n(this.f186825k);
    }

    /* JADX INFO: renamed from: s */
    void m164691s(TokeniserState tokeniserState) {
        if (this.f186816b.m164549b()) {
            this.f186816b.add(new ParseError(this.f186815a, "Unexpectedly reached end of file (EOF) in input state [%s]", tokeniserState));
        }
    }

    /* JADX INFO: renamed from: t */
    void m164692t(String str, Object... objArr) {
        if (this.f186816b.m164549b()) {
            this.f186816b.add(new ParseError(this.f186815a, str, objArr));
        }
    }

    /* JADX INFO: renamed from: u */
    void m164693u(TokeniserState tokeniserState) {
        if (this.f186816b.m164549b()) {
            ParseErrorList parseErrorList = this.f186816b;
            CharacterReader characterReader = this.f186815a;
            parseErrorList.add(new ParseError(characterReader, "Unexpected character '%s' in input state [%s]", Character.valueOf(characterReader.m164429v()), tokeniserState));
        }
    }

    /* JADX INFO: renamed from: v */
    boolean m164694v() {
        return this.f186829o != null && this.f186825k.m164644K().equalsIgnoreCase(this.f186829o);
    }

    /* JADX INFO: renamed from: w */
    Token m164695w() {
        while (!this.f186819e) {
            this.f186817c.mo164709m(this, this.f186815a);
        }
        StringBuilder sb = this.f186821g;
        if (sb.length() != 0) {
            String string = sb.toString();
            sb.delete(0, sb.length());
            Token.Character characterM164619x = this.f186826l.m164619x(string);
            this.f186820f = null;
            return characterM164619x;
        }
        String str = this.f186820f;
        if (str == null) {
            this.f186819e = false;
            return this.f186818d;
        }
        Token.Character characterM164619x2 = this.f186826l.m164619x(str);
        this.f186820f = null;
        return characterM164619x2;
    }

    /* JADX INFO: renamed from: x */
    void m164696x(TokeniserState tokeniserState) {
        int i3 = C258391.f186835a[tokeniserState.ordinal()];
        if (i3 == 1) {
            this.f186831q = this.f186815a.m164403P();
        } else if (i3 == 2 && this.f186832r == -1) {
            this.f186832r = this.f186815a.m164403P();
        }
        this.f186817c = tokeniserState;
    }
}
