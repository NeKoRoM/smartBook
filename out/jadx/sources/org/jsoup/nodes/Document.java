package org.jsoup.nodes;

import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import org.jsoup.helper.DataUtil;
import org.jsoup.internal.StringUtil;
import org.jsoup.parser.ParseSettings;
import org.jsoup.parser.Parser;
import org.jsoup.parser.Tag;
import org.jsoup.select.Evaluator;

/* JADX INFO: loaded from: classes.dex */
public class Document extends Element {

    /* JADX INFO: renamed from: r */
    private static final Evaluator f186560r = new Evaluator.Tag("title");

    /* JADX INFO: renamed from: m */
    private OutputSettings f186561m;

    /* JADX INFO: renamed from: n */
    private Parser f186562n;

    /* JADX INFO: renamed from: o */
    private QuirksMode f186563o;

    /* JADX INFO: renamed from: p */
    private final String f186564p;

    /* JADX INFO: renamed from: q */
    private boolean f186565q;

    /* JADX INFO: loaded from: classes6.dex */
    public static class OutputSettings implements Cloneable {

        /* JADX INFO: renamed from: c */
        private Charset f186567c;

        /* JADX INFO: renamed from: d */
        Entities.CoreCharset f186568d;

        /* JADX INFO: renamed from: b */
        private Entities.EscapeMode f186566b = Entities.EscapeMode.base;

        /* JADX INFO: renamed from: f */
        private final ThreadLocal f186569f = new ThreadLocal();

        /* JADX INFO: renamed from: g */
        private boolean f186570g = true;

        /* JADX INFO: renamed from: h */
        private boolean f186571h = false;

        /* JADX INFO: renamed from: i */
        private int f186572i = 1;

        /* JADX INFO: renamed from: j */
        private int f186573j = 30;

        /* JADX INFO: renamed from: k */
        private Syntax f186574k = Syntax.html;

        /* JADX INFO: loaded from: classes.dex */
        public enum Syntax {
            html,
            xml
        }

        public OutputSettings() {
            m164211b(DataUtil.f186502b);
        }

        /* JADX INFO: renamed from: a */
        public OutputSettings m164210a(String str) {
            m164211b(Charset.forName(str));
            return this;
        }

        /* JADX INFO: renamed from: b */
        public OutputSettings m164211b(Charset charset) {
            this.f186567c = charset;
            this.f186568d = Entities.CoreCharset.m164312b(charset.name());
            return this;
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public OutputSettings clone() {
            try {
                OutputSettings outputSettings = (OutputSettings) super.clone();
                outputSettings.m164210a(this.f186567c.name());
                outputSettings.f186566b = Entities.EscapeMode.valueOf(this.f186566b.name());
                return outputSettings;
            } catch (CloneNotSupportedException e3) {
                throw new RuntimeException(e3);
            }
        }

        /* JADX INFO: renamed from: d */
        CharsetEncoder m164213d() {
            CharsetEncoder charsetEncoder = (CharsetEncoder) this.f186569f.get();
            return charsetEncoder != null ? charsetEncoder : m164219m();
        }

        /* JADX INFO: renamed from: e */
        public OutputSettings m164214e(Entities.EscapeMode escapeMode) {
            this.f186566b = escapeMode;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public Entities.EscapeMode m164215f() {
            return this.f186566b;
        }

        /* JADX INFO: renamed from: h */
        public int m164216h() {
            return this.f186572i;
        }

        /* JADX INFO: renamed from: i */
        public int m164217i() {
            return this.f186573j;
        }

        /* JADX INFO: renamed from: l */
        public boolean m164218l() {
            return this.f186571h;
        }

        /* JADX INFO: renamed from: m */
        CharsetEncoder m164219m() {
            CharsetEncoder charsetEncoderNewEncoder = this.f186567c.newEncoder();
            this.f186569f.set(charsetEncoderNewEncoder);
            return charsetEncoderNewEncoder;
        }

        /* JADX INFO: renamed from: n */
        public OutputSettings m164220n(boolean z2) {
            this.f186570g = z2;
            return this;
        }

        /* JADX INFO: renamed from: o */
        public boolean m164221o() {
            return this.f186570g;
        }

        /* JADX INFO: renamed from: p */
        public Syntax m164222p() {
            return this.f186574k;
        }

        /* JADX INFO: renamed from: q */
        public OutputSettings m164223q(Syntax syntax) {
            this.f186574k = syntax;
            if (syntax == Syntax.xml) {
                m164214e(Entities.EscapeMode.xhtml);
            }
            return this;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public enum QuirksMode {
        noQuirks,
        quirks,
        limitedQuirks
    }

    public Document(String str) {
        this("http://www.w3.org/1999/xhtml", str);
    }

    public Document(String str, String str2) {
        super(Tag.m164571I("#root", str, ParseSettings.f186746c), str2);
        this.f186561m = new OutputSettings();
        this.f186563o = QuirksMode.noQuirks;
        this.f186565q = false;
        this.f186564p = str2;
        this.f186562n = Parser.m164557d();
    }

    /* JADX INFO: renamed from: r1 */
    private Element m164196r1() {
        for (Element elementM164302z0 = m164302z0(); elementM164302z0 != null; elementM164302z0 = elementM164302z0.m164258Q0()) {
            if (elementM164302z0.m164334A("html")) {
                return elementM164302z0;
            }
        }
        return m164277i0("html");
    }

    @Override // org.jsoup.nodes.Element, org.jsoup.nodes.Node
    /* JADX INFO: renamed from: C */
    public String mo164183C() {
        return "#document";
    }

    @Override // org.jsoup.nodes.Node
    /* JADX INFO: renamed from: G */
    public String mo164197G() {
        return super.m164252G0();
    }

    /* JADX INFO: renamed from: o1 */
    public Element m164199o1() {
        Element elementM164196r1 = m164196r1();
        for (Element elementM164302z0 = elementM164196r1.m164302z0(); elementM164302z0 != null; elementM164302z0 = elementM164302z0.m164258Q0()) {
            if (elementM164302z0.m164334A("body") || elementM164302z0.m164334A("frameset")) {
                return elementM164302z0;
            }
        }
        return elementM164196r1.m164277i0("body");
    }

    @Override // org.jsoup.nodes.Element
    /* JADX INFO: renamed from: p1, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public Document mo164188o() {
        Document document = (Document) super.mo164188o();
        document.f186561m = this.f186561m.clone();
        return document;
    }

    /* JADX INFO: renamed from: q1 */
    public Element m164201q1() {
        Element elementM164196r1 = m164196r1();
        for (Element elementM164302z0 = elementM164196r1.m164302z0(); elementM164302z0 != null; elementM164302z0 = elementM164302z0.m164258Q0()) {
            if (elementM164302z0.m164334A(TtmlNode.TAG_HEAD)) {
                return elementM164302z0;
            }
        }
        return elementM164196r1.m164263V0(TtmlNode.TAG_HEAD);
    }

    /* JADX INFO: renamed from: s1 */
    public OutputSettings m164203s1() {
        return this.f186561m;
    }

    /* JADX INFO: renamed from: t1 */
    public Document m164204t1(Parser parser) {
        this.f186562n = parser;
        return this;
    }

    /* JADX INFO: renamed from: u1 */
    public Parser m164205u1() {
        return this.f186562n;
    }

    /* JADX INFO: renamed from: v1 */
    public QuirksMode m164206v1() {
        return this.f186563o;
    }

    /* JADX INFO: renamed from: w1 */
    public Document m164207w1(QuirksMode quirksMode) {
        this.f186563o = quirksMode;
        return this;
    }

    @Override // org.jsoup.nodes.Element
    /* JADX INFO: renamed from: x1, reason: merged with bridge method [inline-methods] */
    public Document mo164198d1() {
        Document document = new Document(m164276h1().m164586D(), mo164271f());
        Attributes attributes = this.f186588i;
        if (attributes != null) {
            document.f186588i = attributes.clone();
        }
        document.f186561m = this.f186561m.clone();
        return document;
    }

    /* JADX INFO: renamed from: y1 */
    public String m164209y1() {
        Element elementM164268c1 = m164201q1().m164268c1(f186560r);
        return elementM164268c1 != null ? StringUtil.m164126l(elementM164268c1.m164280j1()).trim() : "";
    }
}
