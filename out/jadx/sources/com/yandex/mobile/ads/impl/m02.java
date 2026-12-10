package com.yandex.mobile.ads.impl;

import android.text.Layout;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes11.dex */
final class m02 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private String f155298a;

    /* JADX INFO: renamed from: b */
    private int f155299b;

    /* JADX INFO: renamed from: c */
    private boolean f155300c;

    /* JADX INFO: renamed from: d */
    private int f155301d;

    /* JADX INFO: renamed from: e */
    private boolean f155302e;

    /* JADX INFO: renamed from: k */
    private float f155308k;

    /* JADX INFO: renamed from: l */
    @Nullable
    private String f155309l;

    /* JADX INFO: renamed from: o */
    @Nullable
    private Layout.Alignment f155312o;

    /* JADX INFO: renamed from: p */
    @Nullable
    private Layout.Alignment f155313p;

    /* JADX INFO: renamed from: r */
    @Nullable
    private ox1 f155315r;

    /* JADX INFO: renamed from: f */
    private int f155303f = -1;

    /* JADX INFO: renamed from: g */
    private int f155304g = -1;

    /* JADX INFO: renamed from: h */
    private int f155305h = -1;

    /* JADX INFO: renamed from: i */
    private int f155306i = -1;

    /* JADX INFO: renamed from: j */
    private int f155307j = -1;

    /* JADX INFO: renamed from: m */
    private int f155310m = -1;

    /* JADX INFO: renamed from: n */
    private int f155311n = -1;

    /* JADX INFO: renamed from: q */
    private int f155314q = -1;

    /* JADX INFO: renamed from: s */
    private float f155316s = Float.MAX_VALUE;

    /* JADX INFO: renamed from: a */
    public final int m138706a() {
        if (this.f155302e) {
            return this.f155301d;
        }
        throw new IllegalStateException("Background color has not been defined.");
    }

    /* JADX INFO: renamed from: a */
    public final m02 m138707a(@Nullable Layout.Alignment alignment) {
        this.f155313p = alignment;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public final m02 m138708a(@Nullable m02 m02Var) {
        int i3;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (m02Var != null) {
            if (!this.f155300c && m02Var.f155300c) {
                this.f155299b = m02Var.f155299b;
                this.f155300c = true;
            }
            if (this.f155305h == -1) {
                this.f155305h = m02Var.f155305h;
            }
            if (this.f155306i == -1) {
                this.f155306i = m02Var.f155306i;
            }
            if (this.f155298a == null && (str = m02Var.f155298a) != null) {
                this.f155298a = str;
            }
            if (this.f155303f == -1) {
                this.f155303f = m02Var.f155303f;
            }
            if (this.f155304g == -1) {
                this.f155304g = m02Var.f155304g;
            }
            if (this.f155311n == -1) {
                this.f155311n = m02Var.f155311n;
            }
            if (this.f155312o == null && (alignment2 = m02Var.f155312o) != null) {
                this.f155312o = alignment2;
            }
            if (this.f155313p == null && (alignment = m02Var.f155313p) != null) {
                this.f155313p = alignment;
            }
            if (this.f155314q == -1) {
                this.f155314q = m02Var.f155314q;
            }
            if (this.f155307j == -1) {
                this.f155307j = m02Var.f155307j;
                this.f155308k = m02Var.f155308k;
            }
            if (this.f155315r == null) {
                this.f155315r = m02Var.f155315r;
            }
            if (this.f155316s == Float.MAX_VALUE) {
                this.f155316s = m02Var.f155316s;
            }
            if (!this.f155302e && m02Var.f155302e) {
                this.f155301d = m02Var.f155301d;
                this.f155302e = true;
            }
            if (this.f155310m == -1 && (i3 = m02Var.f155310m) != -1) {
                this.f155310m = i3;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: a */
    public final m02 m138709a(@Nullable ox1 ox1Var) {
        this.f155315r = ox1Var;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public final m02 m138710a(@Nullable String str) {
        this.f155298a = str;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public final m02 m138711a(boolean z2) {
        this.f155305h = z2 ? 1 : 0;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public final void m138712a(float f3) {
        this.f155308k = f3;
    }

    /* JADX INFO: renamed from: a */
    public final void m138713a(int i3) {
        this.f155301d = i3;
        this.f155302e = true;
    }

    /* JADX INFO: renamed from: b */
    public final int m138714b() {
        if (this.f155300c) {
            return this.f155299b;
        }
        throw new IllegalStateException("Font color has not been defined.");
    }

    /* JADX INFO: renamed from: b */
    public final m02 m138715b(float f3) {
        this.f155316s = f3;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final m02 m138716b(@Nullable Layout.Alignment alignment) {
        this.f155312o = alignment;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final m02 m138717b(@Nullable String str) {
        this.f155309l = str;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final m02 m138718b(boolean z2) {
        this.f155306i = z2 ? 1 : 0;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final void m138719b(int i3) {
        this.f155299b = i3;
        this.f155300c = true;
    }

    /* JADX INFO: renamed from: c */
    public final m02 m138720c(boolean z2) {
        this.f155303f = z2 ? 1 : 0;
        return this;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final String m138721c() {
        return this.f155298a;
    }

    /* JADX INFO: renamed from: c */
    public final void m138722c(int i3) {
        this.f155307j = i3;
    }

    /* JADX INFO: renamed from: d */
    public final float m138723d() {
        return this.f155308k;
    }

    /* JADX INFO: renamed from: d */
    public final m02 m138724d(int i3) {
        this.f155311n = i3;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public final m02 m138725d(boolean z2) {
        this.f155314q = z2 ? 1 : 0;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public final int m138726e() {
        return this.f155307j;
    }

    /* JADX INFO: renamed from: e */
    public final m02 m138727e(int i3) {
        this.f155310m = i3;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public final m02 m138728e(boolean z2) {
        this.f155304g = z2 ? 1 : 0;
        return this;
    }

    @Nullable
    /* JADX INFO: renamed from: f */
    public final String m138729f() {
        return this.f155309l;
    }

    @Nullable
    /* JADX INFO: renamed from: g */
    public final Layout.Alignment m138730g() {
        return this.f155313p;
    }

    /* JADX INFO: renamed from: h */
    public final int m138731h() {
        return this.f155311n;
    }

    /* JADX INFO: renamed from: i */
    public final int m138732i() {
        return this.f155310m;
    }

    /* JADX INFO: renamed from: j */
    public final float m138733j() {
        return this.f155316s;
    }

    /* JADX INFO: renamed from: k */
    public final int m138734k() {
        int i3 = this.f155305h;
        if (i3 == -1 && this.f155306i == -1) {
            return -1;
        }
        return (i3 == 1 ? 1 : 0) | (this.f155306i == 1 ? 2 : 0);
    }

    @Nullable
    /* JADX INFO: renamed from: l */
    public final Layout.Alignment m138735l() {
        return this.f155312o;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m138736m() {
        return this.f155314q == 1;
    }

    @Nullable
    /* JADX INFO: renamed from: n */
    public final ox1 m138737n() {
        return this.f155315r;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m138738o() {
        return this.f155302e;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m138739p() {
        return this.f155300c;
    }

    /* JADX INFO: renamed from: q */
    public final boolean m138740q() {
        return this.f155303f == 1;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m138741r() {
        return this.f155304g == 1;
    }
}
