package androidx.media3.extractor.text.ttml;

import android.text.Layout;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes11.dex */
final class TtmlStyle {

    /* JADX INFO: renamed from: a */
    private String f45129a;

    /* JADX INFO: renamed from: b */
    private int f45130b;

    /* JADX INFO: renamed from: c */
    private boolean f45131c;

    /* JADX INFO: renamed from: d */
    private int f45132d;

    /* JADX INFO: renamed from: e */
    private boolean f45133e;

    /* JADX INFO: renamed from: k */
    private float f45139k;

    /* JADX INFO: renamed from: l */
    private String f45140l;

    /* JADX INFO: renamed from: o */
    private Layout.Alignment f45143o;

    /* JADX INFO: renamed from: p */
    private Layout.Alignment f45144p;

    /* JADX INFO: renamed from: r */
    private TextEmphasis f45146r;

    /* JADX INFO: renamed from: f */
    private int f45134f = -1;

    /* JADX INFO: renamed from: g */
    private int f45135g = -1;

    /* JADX INFO: renamed from: h */
    private int f45136h = -1;

    /* JADX INFO: renamed from: i */
    private int f45137i = -1;

    /* JADX INFO: renamed from: j */
    private int f45138j = -1;

    /* JADX INFO: renamed from: m */
    private int f45141m = -1;

    /* JADX INFO: renamed from: n */
    private int f45142n = -1;

    /* JADX INFO: renamed from: q */
    private int f45145q = -1;

    /* JADX INFO: renamed from: s */
    private float f45147s = Float.MAX_VALUE;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface FontSizeUnit {
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface RubyType {
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface StyleFlags {
    }

    /* JADX INFO: renamed from: r */
    private TtmlStyle m38126r(TtmlStyle ttmlStyle, boolean z2) {
        int i3;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (ttmlStyle != null) {
            if (!this.f45131c && ttmlStyle.f45131c) {
                m38159w(ttmlStyle.f45130b);
            }
            if (this.f45136h == -1) {
                this.f45136h = ttmlStyle.f45136h;
            }
            if (this.f45137i == -1) {
                this.f45137i = ttmlStyle.f45137i;
            }
            if (this.f45129a == null && (str = ttmlStyle.f45129a) != null) {
                this.f45129a = str;
            }
            if (this.f45134f == -1) {
                this.f45134f = ttmlStyle.f45134f;
            }
            if (this.f45135g == -1) {
                this.f45135g = ttmlStyle.f45135g;
            }
            if (this.f45142n == -1) {
                this.f45142n = ttmlStyle.f45142n;
            }
            if (this.f45143o == null && (alignment2 = ttmlStyle.f45143o) != null) {
                this.f45143o = alignment2;
            }
            if (this.f45144p == null && (alignment = ttmlStyle.f45144p) != null) {
                this.f45144p = alignment;
            }
            if (this.f45145q == -1) {
                this.f45145q = ttmlStyle.f45145q;
            }
            if (this.f45138j == -1) {
                this.f45138j = ttmlStyle.f45138j;
                this.f45139k = ttmlStyle.f45139k;
            }
            if (this.f45146r == null) {
                this.f45146r = ttmlStyle.f45146r;
            }
            if (this.f45147s == Float.MAX_VALUE) {
                this.f45147s = ttmlStyle.f45147s;
            }
            if (z2 && !this.f45133e && ttmlStyle.f45133e) {
                m38157u(ttmlStyle.f45132d);
            }
            if (z2 && this.f45141m == -1 && (i3 = ttmlStyle.f45141m) != -1) {
                this.f45141m = i3;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: A */
    public TtmlStyle m38127A(String str) {
        this.f45140l = str;
        return this;
    }

    /* JADX INFO: renamed from: B */
    public TtmlStyle m38128B(boolean z2) {
        this.f45137i = z2 ? 1 : 0;
        return this;
    }

    /* JADX INFO: renamed from: C */
    public TtmlStyle m38129C(boolean z2) {
        this.f45134f = z2 ? 1 : 0;
        return this;
    }

    /* JADX INFO: renamed from: D */
    public TtmlStyle m38130D(Layout.Alignment alignment) {
        this.f45144p = alignment;
        return this;
    }

    /* JADX INFO: renamed from: E */
    public TtmlStyle m38131E(int i3) {
        this.f45142n = i3;
        return this;
    }

    /* JADX INFO: renamed from: F */
    public TtmlStyle m38132F(int i3) {
        this.f45141m = i3;
        return this;
    }

    /* JADX INFO: renamed from: G */
    public TtmlStyle m38133G(float f3) {
        this.f45147s = f3;
        return this;
    }

    /* JADX INFO: renamed from: H */
    public TtmlStyle m38134H(Layout.Alignment alignment) {
        this.f45143o = alignment;
        return this;
    }

    /* JADX INFO: renamed from: I */
    public TtmlStyle m38135I(boolean z2) {
        this.f45145q = z2 ? 1 : 0;
        return this;
    }

    /* JADX INFO: renamed from: J */
    public TtmlStyle m38136J(TextEmphasis textEmphasis) {
        this.f45146r = textEmphasis;
        return this;
    }

    /* JADX INFO: renamed from: K */
    public TtmlStyle m38137K(boolean z2) {
        this.f45135g = z2 ? 1 : 0;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public TtmlStyle m38138a(TtmlStyle ttmlStyle) {
        return m38126r(ttmlStyle, true);
    }

    /* JADX INFO: renamed from: b */
    public int m38139b() {
        if (this.f45133e) {
            return this.f45132d;
        }
        throw new IllegalStateException("Background color has not been defined.");
    }

    /* JADX INFO: renamed from: c */
    public int m38140c() {
        if (this.f45131c) {
            return this.f45130b;
        }
        throw new IllegalStateException("Font color has not been defined.");
    }

    /* JADX INFO: renamed from: d */
    public String m38141d() {
        return this.f45129a;
    }

    /* JADX INFO: renamed from: e */
    public float m38142e() {
        return this.f45139k;
    }

    /* JADX INFO: renamed from: f */
    public int m38143f() {
        return this.f45138j;
    }

    /* JADX INFO: renamed from: g */
    public String m38144g() {
        return this.f45140l;
    }

    /* JADX INFO: renamed from: h */
    public Layout.Alignment m38145h() {
        return this.f45144p;
    }

    /* JADX INFO: renamed from: i */
    public int m38146i() {
        return this.f45142n;
    }

    /* JADX INFO: renamed from: j */
    public int m38147j() {
        return this.f45141m;
    }

    /* JADX INFO: renamed from: k */
    public float m38148k() {
        return this.f45147s;
    }

    /* JADX INFO: renamed from: l */
    public int m38149l() {
        int i3 = this.f45136h;
        if (i3 == -1 && this.f45137i == -1) {
            return -1;
        }
        return (i3 == 1 ? 1 : 0) | (this.f45137i == 1 ? 2 : 0);
    }

    /* JADX INFO: renamed from: m */
    public Layout.Alignment m38150m() {
        return this.f45143o;
    }

    /* JADX INFO: renamed from: n */
    public boolean m38151n() {
        return this.f45145q == 1;
    }

    /* JADX INFO: renamed from: o */
    public TextEmphasis m38152o() {
        return this.f45146r;
    }

    /* JADX INFO: renamed from: p */
    public boolean m38153p() {
        return this.f45133e;
    }

    /* JADX INFO: renamed from: q */
    public boolean m38154q() {
        return this.f45131c;
    }

    /* JADX INFO: renamed from: s */
    public boolean m38155s() {
        return this.f45134f == 1;
    }

    /* JADX INFO: renamed from: t */
    public boolean m38156t() {
        return this.f45135g == 1;
    }

    /* JADX INFO: renamed from: u */
    public TtmlStyle m38157u(int i3) {
        this.f45132d = i3;
        this.f45133e = true;
        return this;
    }

    /* JADX INFO: renamed from: v */
    public TtmlStyle m38158v(boolean z2) {
        this.f45136h = z2 ? 1 : 0;
        return this;
    }

    /* JADX INFO: renamed from: w */
    public TtmlStyle m38159w(int i3) {
        this.f45130b = i3;
        this.f45131c = true;
        return this;
    }

    /* JADX INFO: renamed from: x */
    public TtmlStyle m38160x(String str) {
        this.f45129a = str;
        return this;
    }

    /* JADX INFO: renamed from: y */
    public TtmlStyle m38161y(float f3) {
        this.f45139k = f3;
        return this;
    }

    /* JADX INFO: renamed from: z */
    public TtmlStyle m38162z(int i3) {
        this.f45138j = i3;
        return this;
    }
}
