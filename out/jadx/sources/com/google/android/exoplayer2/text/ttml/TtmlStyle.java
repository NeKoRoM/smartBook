package com.google.android.exoplayer2.text.ttml;

import android.text.Layout;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
final class TtmlStyle {

    /* JADX INFO: renamed from: a */
    private String f79118a;

    /* JADX INFO: renamed from: b */
    private int f79119b;

    /* JADX INFO: renamed from: c */
    private boolean f79120c;

    /* JADX INFO: renamed from: d */
    private int f79121d;

    /* JADX INFO: renamed from: e */
    private boolean f79122e;

    /* JADX INFO: renamed from: k */
    private float f79128k;

    /* JADX INFO: renamed from: l */
    private String f79129l;

    /* JADX INFO: renamed from: o */
    private Layout.Alignment f79132o;

    /* JADX INFO: renamed from: p */
    private Layout.Alignment f79133p;

    /* JADX INFO: renamed from: r */
    private TextEmphasis f79135r;

    /* JADX INFO: renamed from: f */
    private int f79123f = -1;

    /* JADX INFO: renamed from: g */
    private int f79124g = -1;

    /* JADX INFO: renamed from: h */
    private int f79125h = -1;

    /* JADX INFO: renamed from: i */
    private int f79126i = -1;

    /* JADX INFO: renamed from: j */
    private int f79127j = -1;

    /* JADX INFO: renamed from: m */
    private int f79130m = -1;

    /* JADX INFO: renamed from: n */
    private int f79131n = -1;

    /* JADX INFO: renamed from: q */
    private int f79134q = -1;

    /* JADX INFO: renamed from: s */
    private float f79136s = Float.MAX_VALUE;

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
    private TtmlStyle m72460r(TtmlStyle ttmlStyle, boolean z2) {
        int i3;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (ttmlStyle != null) {
            if (!this.f79120c && ttmlStyle.f79120c) {
                m72493w(ttmlStyle.f79119b);
            }
            if (this.f79125h == -1) {
                this.f79125h = ttmlStyle.f79125h;
            }
            if (this.f79126i == -1) {
                this.f79126i = ttmlStyle.f79126i;
            }
            if (this.f79118a == null && (str = ttmlStyle.f79118a) != null) {
                this.f79118a = str;
            }
            if (this.f79123f == -1) {
                this.f79123f = ttmlStyle.f79123f;
            }
            if (this.f79124g == -1) {
                this.f79124g = ttmlStyle.f79124g;
            }
            if (this.f79131n == -1) {
                this.f79131n = ttmlStyle.f79131n;
            }
            if (this.f79132o == null && (alignment2 = ttmlStyle.f79132o) != null) {
                this.f79132o = alignment2;
            }
            if (this.f79133p == null && (alignment = ttmlStyle.f79133p) != null) {
                this.f79133p = alignment;
            }
            if (this.f79134q == -1) {
                this.f79134q = ttmlStyle.f79134q;
            }
            if (this.f79127j == -1) {
                this.f79127j = ttmlStyle.f79127j;
                this.f79128k = ttmlStyle.f79128k;
            }
            if (this.f79135r == null) {
                this.f79135r = ttmlStyle.f79135r;
            }
            if (this.f79136s == Float.MAX_VALUE) {
                this.f79136s = ttmlStyle.f79136s;
            }
            if (z2 && !this.f79122e && ttmlStyle.f79122e) {
                m72491u(ttmlStyle.f79121d);
            }
            if (z2 && this.f79130m == -1 && (i3 = ttmlStyle.f79130m) != -1) {
                this.f79130m = i3;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: A */
    public TtmlStyle m72461A(String str) {
        this.f79129l = str;
        return this;
    }

    /* JADX INFO: renamed from: B */
    public TtmlStyle m72462B(boolean z2) {
        this.f79126i = z2 ? 1 : 0;
        return this;
    }

    /* JADX INFO: renamed from: C */
    public TtmlStyle m72463C(boolean z2) {
        this.f79123f = z2 ? 1 : 0;
        return this;
    }

    /* JADX INFO: renamed from: D */
    public TtmlStyle m72464D(Layout.Alignment alignment) {
        this.f79133p = alignment;
        return this;
    }

    /* JADX INFO: renamed from: E */
    public TtmlStyle m72465E(int i3) {
        this.f79131n = i3;
        return this;
    }

    /* JADX INFO: renamed from: F */
    public TtmlStyle m72466F(int i3) {
        this.f79130m = i3;
        return this;
    }

    /* JADX INFO: renamed from: G */
    public TtmlStyle m72467G(float f3) {
        this.f79136s = f3;
        return this;
    }

    /* JADX INFO: renamed from: H */
    public TtmlStyle m72468H(Layout.Alignment alignment) {
        this.f79132o = alignment;
        return this;
    }

    /* JADX INFO: renamed from: I */
    public TtmlStyle m72469I(boolean z2) {
        this.f79134q = z2 ? 1 : 0;
        return this;
    }

    /* JADX INFO: renamed from: J */
    public TtmlStyle m72470J(TextEmphasis textEmphasis) {
        this.f79135r = textEmphasis;
        return this;
    }

    /* JADX INFO: renamed from: K */
    public TtmlStyle m72471K(boolean z2) {
        this.f79124g = z2 ? 1 : 0;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public TtmlStyle m72472a(TtmlStyle ttmlStyle) {
        return m72460r(ttmlStyle, true);
    }

    /* JADX INFO: renamed from: b */
    public int m72473b() {
        if (this.f79122e) {
            return this.f79121d;
        }
        throw new IllegalStateException("Background color has not been defined.");
    }

    /* JADX INFO: renamed from: c */
    public int m72474c() {
        if (this.f79120c) {
            return this.f79119b;
        }
        throw new IllegalStateException("Font color has not been defined.");
    }

    /* JADX INFO: renamed from: d */
    public String m72475d() {
        return this.f79118a;
    }

    /* JADX INFO: renamed from: e */
    public float m72476e() {
        return this.f79128k;
    }

    /* JADX INFO: renamed from: f */
    public int m72477f() {
        return this.f79127j;
    }

    /* JADX INFO: renamed from: g */
    public String m72478g() {
        return this.f79129l;
    }

    /* JADX INFO: renamed from: h */
    public Layout.Alignment m72479h() {
        return this.f79133p;
    }

    /* JADX INFO: renamed from: i */
    public int m72480i() {
        return this.f79131n;
    }

    /* JADX INFO: renamed from: j */
    public int m72481j() {
        return this.f79130m;
    }

    /* JADX INFO: renamed from: k */
    public float m72482k() {
        return this.f79136s;
    }

    /* JADX INFO: renamed from: l */
    public int m72483l() {
        int i3 = this.f79125h;
        if (i3 == -1 && this.f79126i == -1) {
            return -1;
        }
        return (i3 == 1 ? 1 : 0) | (this.f79126i == 1 ? 2 : 0);
    }

    /* JADX INFO: renamed from: m */
    public Layout.Alignment m72484m() {
        return this.f79132o;
    }

    /* JADX INFO: renamed from: n */
    public boolean m72485n() {
        return this.f79134q == 1;
    }

    /* JADX INFO: renamed from: o */
    public TextEmphasis m72486o() {
        return this.f79135r;
    }

    /* JADX INFO: renamed from: p */
    public boolean m72487p() {
        return this.f79122e;
    }

    /* JADX INFO: renamed from: q */
    public boolean m72488q() {
        return this.f79120c;
    }

    /* JADX INFO: renamed from: s */
    public boolean m72489s() {
        return this.f79123f == 1;
    }

    /* JADX INFO: renamed from: t */
    public boolean m72490t() {
        return this.f79124g == 1;
    }

    /* JADX INFO: renamed from: u */
    public TtmlStyle m72491u(int i3) {
        this.f79121d = i3;
        this.f79122e = true;
        return this;
    }

    /* JADX INFO: renamed from: v */
    public TtmlStyle m72492v(boolean z2) {
        this.f79125h = z2 ? 1 : 0;
        return this;
    }

    /* JADX INFO: renamed from: w */
    public TtmlStyle m72493w(int i3) {
        this.f79119b = i3;
        this.f79120c = true;
        return this;
    }

    /* JADX INFO: renamed from: x */
    public TtmlStyle m72494x(String str) {
        this.f79118a = str;
        return this;
    }

    /* JADX INFO: renamed from: y */
    public TtmlStyle m72495y(float f3) {
        this.f79128k = f3;
        return this;
    }

    /* JADX INFO: renamed from: z */
    public TtmlStyle m72496z(int i3) {
        this.f79127j = i3;
        return this;
    }
}
