package com.yandex.mobile.ads.impl;

import android.text.TextUtils;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class yb2 {

    /* JADX INFO: renamed from: f */
    @ColorInt
    private int f161379f;

    /* JADX INFO: renamed from: h */
    private int f161381h;

    /* JADX INFO: renamed from: o */
    private float f161388o;

    /* JADX INFO: renamed from: a */
    private String f161374a = "";

    /* JADX INFO: renamed from: b */
    private String f161375b = "";

    /* JADX INFO: renamed from: c */
    private Set<String> f161376c = Collections.emptySet();

    /* JADX INFO: renamed from: d */
    private String f161377d = "";

    /* JADX INFO: renamed from: e */
    @Nullable
    private String f161378e = null;

    /* JADX INFO: renamed from: g */
    private boolean f161380g = false;

    /* JADX INFO: renamed from: i */
    private boolean f161382i = false;

    /* JADX INFO: renamed from: j */
    private int f161383j = -1;

    /* JADX INFO: renamed from: k */
    private int f161384k = -1;

    /* JADX INFO: renamed from: l */
    private int f161385l = -1;

    /* JADX INFO: renamed from: m */
    private int f161386m = -1;

    /* JADX INFO: renamed from: n */
    private int f161387n = -1;

    /* JADX INFO: renamed from: p */
    private int f161389p = -1;

    /* JADX INFO: renamed from: q */
    private boolean f161390q = false;

    /* JADX INFO: renamed from: a */
    public final int m143146a() {
        if (this.f161382i) {
            return this.f161381h;
        }
        throw new IllegalStateException("Background color not defined.");
    }

    /* JADX INFO: renamed from: a */
    public final int m143147a(@Nullable String str, @Nullable String str2, Set<String> set, @Nullable String str3) {
        int i3;
        if (this.f161374a.isEmpty() && this.f161375b.isEmpty() && this.f161376c.isEmpty() && this.f161377d.isEmpty()) {
            return TextUtils.isEmpty(str2) ? 1 : 0;
        }
        String str4 = this.f161374a;
        if (str4.isEmpty()) {
            i3 = 0;
        } else {
            i3 = str4.equals(str) ? 1073741824 : -1;
        }
        String str5 = this.f161375b;
        if (!str5.isEmpty() && i3 != -1) {
            i3 = str5.equals(str2) ? i3 + 2 : -1;
        }
        String str6 = this.f161377d;
        if (!str6.isEmpty() && i3 != -1) {
            i3 = str6.equals(str3) ? i3 + 4 : -1;
        }
        if (i3 == -1 || !set.containsAll(this.f161376c)) {
            return 0;
        }
        return (this.f161376c.size() * 4) + i3;
    }

    /* JADX INFO: renamed from: a */
    public final void m143148a(float f3) {
        this.f161388o = f3;
    }

    /* JADX INFO: renamed from: a */
    public final void m143149a(int i3) {
        this.f161381h = i3;
        this.f161382i = true;
    }

    /* JADX INFO: renamed from: a */
    public final void m143150a(@Nullable String str) {
        this.f161378e = C21863je.m137755b(str);
    }

    /* JADX INFO: renamed from: a */
    public final void m143151a(boolean z2) {
        this.f161390q = z2;
    }

    /* JADX INFO: renamed from: a */
    public final void m143152a(String[] strArr) {
        this.f161376c = new HashSet(Arrays.asList(strArr));
    }

    /* JADX INFO: renamed from: b */
    public final void m143153b(int i3) {
        this.f161379f = i3;
        this.f161380g = true;
    }

    /* JADX INFO: renamed from: b */
    public final void m143154b(String str) {
        this.f161374a = str;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m143155b() {
        return this.f161390q;
    }

    /* JADX INFO: renamed from: c */
    public final int m143156c() {
        if (this.f161380g) {
            return this.f161379f;
        }
        throw new IllegalStateException("Font color not defined");
    }

    /* JADX INFO: renamed from: c */
    public final void m143157c(int i3) {
        this.f161387n = i3;
    }

    /* JADX INFO: renamed from: c */
    public final void m143158c(String str) {
        this.f161375b = str;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public final String m143159d() {
        return this.f161378e;
    }

    /* JADX INFO: renamed from: d */
    public final void m143160d(int i3) {
        this.f161389p = i3;
    }

    /* JADX INFO: renamed from: d */
    public final void m143161d(String str) {
        this.f161377d = str;
    }

    /* JADX INFO: renamed from: e */
    public final float m143162e() {
        return this.f161388o;
    }

    /* JADX INFO: renamed from: f */
    public final int m143163f() {
        return this.f161387n;
    }

    /* JADX INFO: renamed from: g */
    public final int m143164g() {
        return this.f161389p;
    }

    /* JADX INFO: renamed from: h */
    public final int m143165h() {
        int i3 = this.f161385l;
        if (i3 == -1 && this.f161386m == -1) {
            return -1;
        }
        return (i3 == 1 ? 1 : 0) | (this.f161386m == 1 ? 2 : 0);
    }

    /* JADX INFO: renamed from: i */
    public final boolean m143166i() {
        return this.f161382i;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m143167j() {
        return this.f161380g;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m143168k() {
        return this.f161383j == 1;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m143169l() {
        return this.f161384k == 1;
    }

    /* JADX INFO: renamed from: m */
    public final void m143170m() {
        this.f161385l = 1;
    }

    /* JADX INFO: renamed from: n */
    public final void m143171n() {
        this.f161386m = 1;
    }

    /* JADX INFO: renamed from: o */
    public final void m143172o() {
        this.f161384k = 1;
    }
}
