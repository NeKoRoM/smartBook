package com.google.android.exoplayer2.text.webvtt;

import android.text.TextUtils;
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

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public final class WebvttCssStyle {

    /* JADX INFO: renamed from: f */
    private int f79162f;

    /* JADX INFO: renamed from: h */
    private int f79164h;

    /* JADX INFO: renamed from: o */
    private float f79171o;

    /* JADX INFO: renamed from: a */
    private String f79157a = "";

    /* JADX INFO: renamed from: b */
    private String f79158b = "";

    /* JADX INFO: renamed from: c */
    private Set f79159c = Collections.emptySet();

    /* JADX INFO: renamed from: d */
    private String f79160d = "";

    /* JADX INFO: renamed from: e */
    private String f79161e = null;

    /* JADX INFO: renamed from: g */
    private boolean f79163g = false;

    /* JADX INFO: renamed from: i */
    private boolean f79165i = false;

    /* JADX INFO: renamed from: j */
    private int f79166j = -1;

    /* JADX INFO: renamed from: k */
    private int f79167k = -1;

    /* JADX INFO: renamed from: l */
    private int f79168l = -1;

    /* JADX INFO: renamed from: m */
    private int f79169m = -1;

    /* JADX INFO: renamed from: n */
    private int f79170n = -1;

    /* JADX INFO: renamed from: p */
    private int f79172p = -1;

    /* JADX INFO: renamed from: q */
    private boolean f79173q = false;

    /* JADX INFO: loaded from: classes3.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface FontSizeUnit {
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface StyleFlags {
    }

    /* JADX INFO: renamed from: B */
    private static int m72518B(int i3, String str, String str2, int i4) {
        if (str.isEmpty() || i3 == -1) {
            return i3;
        }
        if (str.equals(str2)) {
            return i3 + i4;
        }
        return -1;
    }

    /* JADX INFO: renamed from: A */
    public WebvttCssStyle m72519A(boolean z2) {
        this.f79167k = z2 ? 1 : 0;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public int m72520a() {
        if (this.f79165i) {
            return this.f79164h;
        }
        throw new IllegalStateException("Background color not defined.");
    }

    /* JADX INFO: renamed from: b */
    public boolean m72521b() {
        return this.f79173q;
    }

    /* JADX INFO: renamed from: c */
    public int m72522c() {
        if (this.f79163g) {
            return this.f79162f;
        }
        throw new IllegalStateException("Font color not defined");
    }

    /* JADX INFO: renamed from: d */
    public String m72523d() {
        return this.f79161e;
    }

    /* JADX INFO: renamed from: e */
    public float m72524e() {
        return this.f79171o;
    }

    /* JADX INFO: renamed from: f */
    public int m72525f() {
        return this.f79170n;
    }

    /* JADX INFO: renamed from: g */
    public int m72526g() {
        return this.f79172p;
    }

    /* JADX INFO: renamed from: h */
    public int m72527h(String str, String str2, Set set, String str3) {
        if (this.f79157a.isEmpty() && this.f79158b.isEmpty() && this.f79159c.isEmpty() && this.f79160d.isEmpty()) {
            return TextUtils.isEmpty(str2) ? 1 : 0;
        }
        int iM72518B = m72518B(m72518B(m72518B(0, this.f79157a, str, 1073741824), this.f79158b, str2, 2), this.f79160d, str3, 4);
        if (iM72518B == -1 || !set.containsAll(this.f79159c)) {
            return 0;
        }
        return iM72518B + (this.f79159c.size() * 4);
    }

    /* JADX INFO: renamed from: i */
    public int m72528i() {
        int i3 = this.f79168l;
        if (i3 == -1 && this.f79169m == -1) {
            return -1;
        }
        return (i3 == 1 ? 1 : 0) | (this.f79169m == 1 ? 2 : 0);
    }

    /* JADX INFO: renamed from: j */
    public boolean m72529j() {
        return this.f79165i;
    }

    /* JADX INFO: renamed from: k */
    public boolean m72530k() {
        return this.f79163g;
    }

    /* JADX INFO: renamed from: l */
    public boolean m72531l() {
        return this.f79166j == 1;
    }

    /* JADX INFO: renamed from: m */
    public boolean m72532m() {
        return this.f79167k == 1;
    }

    /* JADX INFO: renamed from: n */
    public WebvttCssStyle m72533n(int i3) {
        this.f79164h = i3;
        this.f79165i = true;
        return this;
    }

    /* JADX INFO: renamed from: o */
    public WebvttCssStyle m72534o(boolean z2) {
        this.f79168l = z2 ? 1 : 0;
        return this;
    }

    /* JADX INFO: renamed from: p */
    public WebvttCssStyle m72535p(boolean z2) {
        this.f79173q = z2;
        return this;
    }

    /* JADX INFO: renamed from: q */
    public WebvttCssStyle m72536q(int i3) {
        this.f79162f = i3;
        this.f79163g = true;
        return this;
    }

    /* JADX INFO: renamed from: r */
    public WebvttCssStyle m72537r(String str) {
        this.f79161e = str == null ? null : Ascii.m79169e(str);
        return this;
    }

    /* JADX INFO: renamed from: s */
    public WebvttCssStyle m72538s(float f3) {
        this.f79171o = f3;
        return this;
    }

    /* JADX INFO: renamed from: t */
    public WebvttCssStyle m72539t(int i3) {
        this.f79170n = i3;
        return this;
    }

    /* JADX INFO: renamed from: u */
    public WebvttCssStyle m72540u(boolean z2) {
        this.f79169m = z2 ? 1 : 0;
        return this;
    }

    /* JADX INFO: renamed from: v */
    public WebvttCssStyle m72541v(int i3) {
        this.f79172p = i3;
        return this;
    }

    /* JADX INFO: renamed from: w */
    public void m72542w(String[] strArr) {
        this.f79159c = new HashSet(Arrays.asList(strArr));
    }

    /* JADX INFO: renamed from: x */
    public void m72543x(String str) {
        this.f79157a = str;
    }

    /* JADX INFO: renamed from: y */
    public void m72544y(String str) {
        this.f79158b = str;
    }

    /* JADX INFO: renamed from: z */
    public void m72545z(String str) {
        this.f79160d = str;
    }
}
