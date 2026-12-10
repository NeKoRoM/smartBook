package androidx.media3.extractor.text.webvtt;

import android.text.TextUtils;
import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Ascii;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes9.dex */
@UnstableApi
public final class WebvttCssStyle {

    /* JADX INFO: renamed from: f */
    private int f45170f;

    /* JADX INFO: renamed from: h */
    private int f45172h;

    /* JADX INFO: renamed from: o */
    private float f45179o;

    /* JADX INFO: renamed from: a */
    private String f45165a = "";

    /* JADX INFO: renamed from: b */
    private String f45166b = "";

    /* JADX INFO: renamed from: c */
    private Set f45167c = Collections.emptySet();

    /* JADX INFO: renamed from: d */
    private String f45168d = "";

    /* JADX INFO: renamed from: e */
    private String f45169e = null;

    /* JADX INFO: renamed from: g */
    private boolean f45171g = false;

    /* JADX INFO: renamed from: i */
    private boolean f45173i = false;

    /* JADX INFO: renamed from: j */
    private int f45174j = -1;

    /* JADX INFO: renamed from: k */
    private int f45175k = -1;

    /* JADX INFO: renamed from: l */
    private int f45176l = -1;

    /* JADX INFO: renamed from: m */
    private int f45177m = -1;

    /* JADX INFO: renamed from: n */
    private int f45178n = -1;

    /* JADX INFO: renamed from: p */
    private int f45180p = -1;

    /* JADX INFO: renamed from: q */
    private boolean f45181q = false;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface FontSizeUnit {
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface StyleFlags {
    }

    /* JADX INFO: renamed from: B */
    private static int m38183B(int i3, String str, String str2, int i4) {
        if (str.isEmpty() || i3 == -1) {
            return i3;
        }
        if (str.equals(str2)) {
            return i3 + i4;
        }
        return -1;
    }

    /* JADX INFO: renamed from: A */
    public WebvttCssStyle m38184A(boolean z2) {
        this.f45175k = z2 ? 1 : 0;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public int m38185a() {
        if (this.f45173i) {
            return this.f45172h;
        }
        throw new IllegalStateException("Background color not defined.");
    }

    /* JADX INFO: renamed from: b */
    public boolean m38186b() {
        return this.f45181q;
    }

    /* JADX INFO: renamed from: c */
    public int m38187c() {
        if (this.f45171g) {
            return this.f45170f;
        }
        throw new IllegalStateException("Font color not defined");
    }

    /* JADX INFO: renamed from: d */
    public String m38188d() {
        return this.f45169e;
    }

    /* JADX INFO: renamed from: e */
    public float m38189e() {
        return this.f45179o;
    }

    /* JADX INFO: renamed from: f */
    public int m38190f() {
        return this.f45178n;
    }

    /* JADX INFO: renamed from: g */
    public int m38191g() {
        return this.f45180p;
    }

    /* JADX INFO: renamed from: h */
    public int m38192h(String str, String str2, Set set, String str3) {
        if (this.f45165a.isEmpty() && this.f45166b.isEmpty() && this.f45167c.isEmpty() && this.f45168d.isEmpty()) {
            return TextUtils.isEmpty(str2) ? 1 : 0;
        }
        int iM38183B = m38183B(m38183B(m38183B(0, this.f45165a, str, 1073741824), this.f45166b, str2, 2), this.f45168d, str3, 4);
        if (iM38183B == -1 || !set.containsAll(this.f45167c)) {
            return 0;
        }
        return iM38183B + (this.f45167c.size() * 4);
    }

    /* JADX INFO: renamed from: i */
    public int m38193i() {
        int i3 = this.f45176l;
        if (i3 == -1 && this.f45177m == -1) {
            return -1;
        }
        return (i3 == 1 ? 1 : 0) | (this.f45177m == 1 ? 2 : 0);
    }

    /* JADX INFO: renamed from: j */
    public boolean m38194j() {
        return this.f45173i;
    }

    /* JADX INFO: renamed from: k */
    public boolean m38195k() {
        return this.f45171g;
    }

    /* JADX INFO: renamed from: l */
    public boolean m38196l() {
        return this.f45174j == 1;
    }

    /* JADX INFO: renamed from: m */
    public boolean m38197m() {
        return this.f45175k == 1;
    }

    /* JADX INFO: renamed from: n */
    public WebvttCssStyle m38198n(int i3) {
        this.f45172h = i3;
        this.f45173i = true;
        return this;
    }

    /* JADX INFO: renamed from: o */
    public WebvttCssStyle m38199o(boolean z2) {
        this.f45176l = z2 ? 1 : 0;
        return this;
    }

    /* JADX INFO: renamed from: p */
    public WebvttCssStyle m38200p(boolean z2) {
        this.f45181q = z2;
        return this;
    }

    /* JADX INFO: renamed from: q */
    public WebvttCssStyle m38201q(int i3) {
        this.f45170f = i3;
        this.f45171g = true;
        return this;
    }

    /* JADX INFO: renamed from: r */
    public WebvttCssStyle m38202r(String str) {
        this.f45169e = str == null ? null : Ascii.m79169e(str);
        return this;
    }

    /* JADX INFO: renamed from: s */
    public WebvttCssStyle m38203s(float f3) {
        this.f45179o = f3;
        return this;
    }

    /* JADX INFO: renamed from: t */
    public WebvttCssStyle m38204t(int i3) {
        this.f45178n = i3;
        return this;
    }

    /* JADX INFO: renamed from: u */
    public WebvttCssStyle m38205u(boolean z2) {
        this.f45177m = z2 ? 1 : 0;
        return this;
    }

    /* JADX INFO: renamed from: v */
    public WebvttCssStyle m38206v(int i3) {
        this.f45180p = i3;
        return this;
    }

    /* JADX INFO: renamed from: w */
    public void m38207w(String[] strArr) {
        this.f45167c = new HashSet(Arrays.asList(strArr));
    }

    /* JADX INFO: renamed from: x */
    public void m38208x(String str) {
        this.f45165a = str;
    }

    /* JADX INFO: renamed from: y */
    public void m38209y(String str) {
        this.f45166b = str;
    }

    /* JADX INFO: renamed from: z */
    public void m38210z(String str) {
        this.f45168d = str;
    }
}
