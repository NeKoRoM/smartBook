package com.applovin.impl;

import android.text.TextUtils;
import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.applovin.impl.vr */
/* JADX INFO: loaded from: classes10.dex */
public final class C5216vr {

    /* JADX INFO: renamed from: f */
    private int f59905f;

    /* JADX INFO: renamed from: h */
    private int f59907h;

    /* JADX INFO: renamed from: o */
    private float f59914o;

    /* JADX INFO: renamed from: a */
    private String f59900a = "";

    /* JADX INFO: renamed from: b */
    private String f59901b = "";

    /* JADX INFO: renamed from: c */
    private Set f59902c = Collections.emptySet();

    /* JADX INFO: renamed from: d */
    private String f59903d = "";

    /* JADX INFO: renamed from: e */
    private String f59904e = null;

    /* JADX INFO: renamed from: g */
    private boolean f59906g = false;

    /* JADX INFO: renamed from: i */
    private boolean f59908i = false;

    /* JADX INFO: renamed from: j */
    private int f59909j = -1;

    /* JADX INFO: renamed from: k */
    private int f59910k = -1;

    /* JADX INFO: renamed from: l */
    private int f59911l = -1;

    /* JADX INFO: renamed from: m */
    private int f59912m = -1;

    /* JADX INFO: renamed from: n */
    private int f59913n = -1;

    /* JADX INFO: renamed from: p */
    private int f59915p = -1;

    /* JADX INFO: renamed from: q */
    private boolean f59916q = false;

    /* JADX INFO: renamed from: a */
    private static int m53259a(int i3, String str, String str2, int i4) {
        if (str.isEmpty() || i3 == -1) {
            return i3;
        }
        if (str.equals(str2)) {
            return i3 + i4;
        }
        return -1;
    }

    /* JADX INFO: renamed from: a */
    public int m53260a() {
        if (this.f59908i) {
            return this.f59907h;
        }
        throw new IllegalStateException("Background color not defined.");
    }

    /* JADX INFO: renamed from: a */
    public int m53261a(String str, String str2, Set set, String str3) {
        if (this.f59900a.isEmpty() && this.f59901b.isEmpty() && this.f59902c.isEmpty() && this.f59903d.isEmpty()) {
            return TextUtils.isEmpty(str2) ? 1 : 0;
        }
        int iM53259a = m53259a(m53259a(m53259a(0, this.f59900a, str, 1073741824), this.f59901b, str2, 2), this.f59903d, str3, 4);
        if (iM53259a == -1 || !set.containsAll(this.f59902c)) {
            return 0;
        }
        return iM53259a + (this.f59902c.size() * 4);
    }

    /* JADX INFO: renamed from: a */
    public C5216vr m53262a(float f3) {
        this.f59914o = f3;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C5216vr m53263a(int i3) {
        this.f59907h = i3;
        this.f59908i = true;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C5216vr m53264a(String str) {
        this.f59904e = str == null ? null : Ascii.toLowerCase(str);
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C5216vr m53265a(boolean z2) {
        this.f59911l = z2 ? 1 : 0;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public void m53266a(String[] strArr) {
        this.f59902c = new HashSet(Arrays.asList(strArr));
    }

    /* JADX INFO: renamed from: b */
    public C5216vr m53267b(int i3) {
        this.f59905f = i3;
        this.f59906g = true;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public C5216vr m53268b(boolean z2) {
        this.f59916q = z2;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public void m53269b(String str) {
        this.f59900a = str;
    }

    /* JADX INFO: renamed from: b */
    public boolean m53270b() {
        return this.f59916q;
    }

    /* JADX INFO: renamed from: c */
    public int m53271c() {
        if (this.f59906g) {
            return this.f59905f;
        }
        throw new IllegalStateException("Font color not defined");
    }

    /* JADX INFO: renamed from: c */
    public C5216vr m53272c(int i3) {
        this.f59913n = i3;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public C5216vr m53273c(boolean z2) {
        this.f59912m = z2 ? 1 : 0;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public void m53274c(String str) {
        this.f59901b = str;
    }

    /* JADX INFO: renamed from: d */
    public C5216vr m53275d(int i3) {
        this.f59915p = i3;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public C5216vr m53276d(boolean z2) {
        this.f59910k = z2 ? 1 : 0;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public String m53277d() {
        return this.f59904e;
    }

    /* JADX INFO: renamed from: d */
    public void m53278d(String str) {
        this.f59903d = str;
    }

    /* JADX INFO: renamed from: e */
    public float m53279e() {
        return this.f59914o;
    }

    /* JADX INFO: renamed from: f */
    public int m53280f() {
        return this.f59913n;
    }

    /* JADX INFO: renamed from: g */
    public int m53281g() {
        return this.f59915p;
    }

    /* JADX INFO: renamed from: h */
    public int m53282h() {
        int i3 = this.f59911l;
        if (i3 == -1 && this.f59912m == -1) {
            return -1;
        }
        return (i3 == 1 ? 1 : 0) | (this.f59912m == 1 ? 2 : 0);
    }

    /* JADX INFO: renamed from: i */
    public boolean m53283i() {
        return this.f59908i;
    }

    /* JADX INFO: renamed from: j */
    public boolean m53284j() {
        return this.f59906g;
    }

    /* JADX INFO: renamed from: k */
    public boolean m53285k() {
        return this.f59909j == 1;
    }

    /* JADX INFO: renamed from: l */
    public boolean m53286l() {
        return this.f59910k == 1;
    }
}
