package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: loaded from: classes11.dex */
public final class nt1 {

    /* JADX INFO: renamed from: h */
    private static final Comparator<C22145a> f156006h = new Comparator() { // from class: com.yandex.mobile.ads.impl.po2
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return nt1.m139224a((nt1.C22145a) obj, (nt1.C22145a) obj2);
        }
    };

    /* JADX INFO: renamed from: i */
    private static final Comparator<C22145a> f156007i = new Comparator() { // from class: com.yandex.mobile.ads.impl.qo2
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return nt1.m139225b((nt1.C22145a) obj, (nt1.C22145a) obj2);
        }
    };

    /* JADX INFO: renamed from: a */
    private final int f156008a;

    /* JADX INFO: renamed from: e */
    private int f156012e;

    /* JADX INFO: renamed from: f */
    private int f156013f;

    /* JADX INFO: renamed from: g */
    private int f156014g;

    /* JADX INFO: renamed from: c */
    private final C22145a[] f156010c = new C22145a[5];

    /* JADX INFO: renamed from: b */
    private final ArrayList<C22145a> f156009b = new ArrayList<>();

    /* JADX INFO: renamed from: d */
    private int f156011d = -1;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.nt1$a */
    /* JADX INFO: loaded from: classes9.dex */
    static class C22145a {

        /* JADX INFO: renamed from: a */
        public int f156015a;

        /* JADX INFO: renamed from: b */
        public int f156016b;

        /* JADX INFO: renamed from: c */
        public float f156017c;

        private C22145a() {
        }
    }

    public nt1(int i3) {
        this.f156008a = i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ int m139224a(C22145a c22145a, C22145a c22145a2) {
        return c22145a.f156015a - c22145a2.f156015a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ int m139225b(C22145a c22145a, C22145a c22145a2) {
        return Float.compare(c22145a.f156017c, c22145a2.f156017c);
    }

    /* JADX INFO: renamed from: a */
    public final float m139228a() {
        if (this.f156011d != 0) {
            Collections.sort(this.f156009b, f156007i);
            this.f156011d = 0;
        }
        float f3 = 0.5f * this.f156013f;
        int i3 = 0;
        for (int i4 = 0; i4 < this.f156009b.size(); i4++) {
            C22145a c22145a = this.f156009b.get(i4);
            i3 += c22145a.f156016b;
            if (i3 >= f3) {
                return c22145a.f156017c;
            }
        }
        if (this.f156009b.isEmpty()) {
            return Float.NaN;
        }
        ArrayList<C22145a> arrayList = this.f156009b;
        return arrayList.get(arrayList.size() - 1).f156017c;
    }

    /* JADX INFO: renamed from: a */
    public final void m139229a(int i3, float f3) {
        C22145a c22145a;
        if (this.f156011d != 1) {
            Collections.sort(this.f156009b, f156006h);
            this.f156011d = 1;
        }
        int i4 = this.f156014g;
        if (i4 > 0) {
            C22145a[] c22145aArr = this.f156010c;
            int i5 = i4 - 1;
            this.f156014g = i5;
            c22145a = c22145aArr[i5];
        } else {
            c22145a = new C22145a();
        }
        int i6 = this.f156012e;
        this.f156012e = i6 + 1;
        c22145a.f156015a = i6;
        c22145a.f156016b = i3;
        c22145a.f156017c = f3;
        this.f156009b.add(c22145a);
        this.f156013f += i3;
        while (true) {
            int i7 = this.f156013f;
            int i8 = this.f156008a;
            if (i7 <= i8) {
                return;
            }
            int i9 = i7 - i8;
            C22145a c22145a2 = this.f156009b.get(0);
            int i10 = c22145a2.f156016b;
            if (i10 <= i9) {
                this.f156013f -= i10;
                this.f156009b.remove(0);
                int i11 = this.f156014g;
                if (i11 < 5) {
                    C22145a[] c22145aArr2 = this.f156010c;
                    this.f156014g = i11 + 1;
                    c22145aArr2[i11] = c22145a2;
                }
            } else {
                c22145a2.f156016b = i10 - i9;
                this.f156013f -= i9;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m139230b() {
        this.f156009b.clear();
        this.f156011d = -1;
        this.f156012e = 0;
        this.f156013f = 0;
    }
}
