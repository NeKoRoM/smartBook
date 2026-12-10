package org.jsoup.parser;

import androidx.core.app.NotificationCompat;
import com.json.C12918ad;
import com.json.C13832nb;
import com.json.C14170v8;
import com.json.sdk.controller.InterfaceC14040f;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;
import org.jsoup.helper.Validate;
import org.jsoup.internal.Normalizer;

/* JADX INFO: loaded from: classes12.dex */
public class Tag implements Cloneable {

    /* JADX INFO: renamed from: m */
    private static final Map f186754m = new HashMap();

    /* JADX INFO: renamed from: n */
    private static final String[] f186755n;

    /* JADX INFO: renamed from: o */
    private static final String[] f186756o;

    /* JADX INFO: renamed from: p */
    private static final String[] f186757p;

    /* JADX INFO: renamed from: q */
    private static final String[] f186758q;

    /* JADX INFO: renamed from: r */
    private static final String[] f186759r;

    /* JADX INFO: renamed from: s */
    private static final String[] f186760s;

    /* JADX INFO: renamed from: t */
    private static final String[] f186761t;

    /* JADX INFO: renamed from: u */
    private static final Map f186762u;

    /* JADX INFO: renamed from: b */
    private String f186763b;

    /* JADX INFO: renamed from: c */
    private final String f186764c;

    /* JADX INFO: renamed from: d */
    private String f186765d;

    /* JADX INFO: renamed from: f */
    private boolean f186766f = true;

    /* JADX INFO: renamed from: g */
    private boolean f186767g = true;

    /* JADX INFO: renamed from: h */
    private boolean f186768h = false;

    /* JADX INFO: renamed from: i */
    private boolean f186769i = false;

    /* JADX INFO: renamed from: j */
    private boolean f186770j = false;

    /* JADX INFO: renamed from: k */
    private boolean f186771k = false;

    /* JADX INFO: renamed from: l */
    private boolean f186772l = false;

    static {
        String[] strArr = {"html", TtmlNode.TAG_HEAD, "body", "frameset", "script", "noscript", TtmlNode.TAG_STYLE, "meta", "link", "title", "frame", "noframes", "section", "nav", "aside", "hgroup", "header", "footer", TtmlNode.TAG_P, "h1", "h2", "h3", "h4", "h5", "h6", "ul", "ol", "pre", TtmlNode.TAG_DIV, "blockquote", "hr", "address", "figure", "figcaption", "form", "fieldset", "ins", "del", "dl", C12918ad.f95470l0, "dd", "li", C13832nb.f102275Q, "caption", "thead", "tfoot", "tbody", "colgroup", "col", "tr", "th", "td", "video", "audio", "canvas", "details", "menu", "plaintext", "template", "article", C14170v8.h.f104162Z, "svg", "math", TtmlNode.CENTER, "template", "dir", "applet", "marquee", "listing"};
        f186755n = strArr;
        String[] strArr2 = {"object", "base", "font", TtmlNode.TAG_TT, "i", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "u", "big", "small", "em", "strong", "dfn", "code", "samp", "kbd", "var", "cite", "abbr", "time", "acronym", "mark", "ruby", "rt", "rp", "rtc", "a", "img", TtmlNode.TAG_BR, "wbr", "map", CampaignEx.JSON_KEY_AD_Q, "sub", "sup", "bdo", "iframe", "embed", TtmlNode.TAG_SPAN, "input", "select", "textarea", "label", "button", "optgroup", "option", "legend", "datalist", "keygen", "output", NotificationCompat.CATEGORY_PROGRESS, "meter", "area", "param", "source", "track", "summary", InterfaceC14040f.b.f103172g, C14170v8.h.f104137G, "area", "basefont", "bgsound", "menuitem", "param", "source", "track", "data", "bdi", "s", "strike", "nobr", "rb", "text", "mi", "mo", "msup", "mn", "mtext"};
        f186756o = strArr2;
        String[] strArr3 = {"meta", "link", "base", "frame", "img", TtmlNode.TAG_BR, "wbr", "embed", "hr", "input", "keygen", "col", InterfaceC14040f.b.f103172g, C14170v8.h.f104137G, "area", "basefont", "bgsound", "menuitem", "param", "source", "track"};
        f186757p = strArr3;
        String[] strArr4 = {"title", "a", TtmlNode.TAG_P, "h1", "h2", "h3", "h4", "h5", "h6", "pre", "address", "li", "th", "td", "script", TtmlNode.TAG_STYLE, "ins", "del", "s"};
        f186758q = strArr4;
        String[] strArr5 = {"pre", "plaintext", "title", "textarea"};
        f186759r = strArr5;
        String[] strArr6 = {"button", "fieldset", "input", "keygen", "object", "output", "select", "textarea"};
        f186760s = strArr6;
        String[] strArr7 = {"input", "keygen", "object", "select", "textarea"};
        f186761t = strArr7;
        HashMap map = new HashMap();
        f186762u = map;
        map.put("http://www.w3.org/1998/Math/MathML", new String[]{"math", "mi", "mo", "msup", "mn", "mtext"});
        map.put("http://www.w3.org/2000/svg", new String[]{"svg", "text"});
        m164570H(strArr, new Consumer() { // from class: org.jsoup.parser.a
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                Tag.m164581v((Tag) obj);
            }
        });
        m164570H(strArr2, new Consumer() { // from class: org.jsoup.parser.b
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                Tag.m164582w((Tag) obj);
            }
        });
        m164570H(strArr3, new Consumer() { // from class: org.jsoup.parser.c
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((Tag) obj).f186768h = true;
            }
        });
        m164570H(strArr4, new Consumer() { // from class: org.jsoup.parser.d
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((Tag) obj).f186767g = false;
            }
        });
        m164570H(strArr5, new Consumer() { // from class: org.jsoup.parser.e
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((Tag) obj).f186770j = true;
            }
        });
        m164570H(strArr6, new Consumer() { // from class: org.jsoup.parser.f
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((Tag) obj).f186771k = true;
            }
        });
        m164570H(strArr7, new Consumer() { // from class: org.jsoup.parser.g
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((Tag) obj).f186772l = true;
            }
        });
        for (final Map.Entry entry : map.entrySet()) {
            m164570H((String[]) entry.getValue(), new Consumer() { // from class: org.jsoup.parser.h
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    Tag.m164569C(entry, (Tag) obj);
                }
            });
        }
    }

    private Tag(String str, String str2) {
        this.f186763b = str;
        this.f186764c = Normalizer.m164112a(str);
        this.f186765d = str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public static /* synthetic */ void m164569C(Map.Entry entry, Tag tag) {
        tag.f186765d = (String) entry.getKey();
    }

    /* JADX INFO: renamed from: H */
    private static void m164570H(String[] strArr, Consumer consumer) {
        for (String str : strArr) {
            Map map = f186754m;
            Tag tag = (Tag) map.get(str);
            if (tag == null) {
                tag = new Tag(str, "http://www.w3.org/1999/xhtml");
                map.put(tag.f186763b, tag);
            }
            consumer.accept(tag);
        }
    }

    /* JADX INFO: renamed from: I */
    public static Tag m164571I(String str, String str2, ParseSettings parseSettings) {
        Validate.m164099g(str);
        Validate.m164101i(str2);
        Map map = f186754m;
        Tag tag = (Tag) map.get(str);
        if (tag != null && tag.f186765d.equals(str2)) {
            return tag;
        }
        String strM164554d = parseSettings.m164554d(str);
        Validate.m164099g(strM164554d);
        String strM164112a = Normalizer.m164112a(strM164554d);
        Tag tag2 = (Tag) map.get(strM164112a);
        if (tag2 == null || !tag2.f186765d.equals(str2)) {
            Tag tag3 = new Tag(strM164554d, str2);
            tag3.f186766f = false;
            return tag3;
        }
        if (!parseSettings.m164556f() || strM164554d.equals(strM164112a)) {
            return tag2;
        }
        Tag tagClone = tag2.clone();
        tagClone.f186763b = strM164554d;
        return tagClone;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m164580t(String str) {
        return f186754m.containsKey(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m164581v(Tag tag) {
        tag.f186766f = true;
        tag.f186767g = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public static /* synthetic */ void m164582w(Tag tag) {
        tag.f186766f = false;
        tag.f186767g = false;
    }

    /* JADX INFO: renamed from: D */
    public String m164586D() {
        return this.f186765d;
    }

    /* JADX INFO: renamed from: E */
    public String m164587E() {
        return this.f186764c;
    }

    /* JADX INFO: renamed from: F */
    public boolean m164588F() {
        return this.f186770j;
    }

    /* JADX INFO: renamed from: G */
    Tag m164589G() {
        this.f186769i = true;
        return this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Tag)) {
            return false;
        }
        Tag tag = (Tag) obj;
        return this.f186763b.equals(tag.f186763b) && this.f186768h == tag.f186768h && this.f186767g == tag.f186767g && this.f186766f == tag.f186766f && this.f186770j == tag.f186770j && this.f186769i == tag.f186769i && this.f186771k == tag.f186771k && this.f186772l == tag.f186772l;
    }

    public int hashCode() {
        return (((((((((((((this.f186763b.hashCode() * 31) + (this.f186766f ? 1 : 0)) * 31) + (this.f186767g ? 1 : 0)) * 31) + (this.f186768h ? 1 : 0)) * 31) + (this.f186769i ? 1 : 0)) * 31) + (this.f186770j ? 1 : 0)) * 31) + (this.f186771k ? 1 : 0)) * 31) + (this.f186772l ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Tag clone() {
        try {
            return (Tag) super.clone();
        } catch (CloneNotSupportedException e3) {
            throw new RuntimeException(e3);
        }
    }

    /* JADX INFO: renamed from: m */
    public boolean m164591m() {
        return this.f186767g;
    }

    /* JADX INFO: renamed from: n */
    public String m164592n() {
        return this.f186763b;
    }

    /* JADX INFO: renamed from: o */
    public boolean m164593o() {
        return this.f186766f;
    }

    /* JADX INFO: renamed from: p */
    public boolean m164594p() {
        return this.f186768h;
    }

    /* JADX INFO: renamed from: q */
    public boolean m164595q() {
        return this.f186771k;
    }

    /* JADX INFO: renamed from: r */
    public boolean m164596r() {
        return !this.f186766f;
    }

    /* JADX INFO: renamed from: s */
    public boolean m164597s() {
        return f186754m.containsKey(this.f186763b);
    }

    public String toString() {
        return this.f186763b;
    }

    /* JADX INFO: renamed from: u */
    public boolean m164598u() {
        return this.f186768h || this.f186769i;
    }
}
