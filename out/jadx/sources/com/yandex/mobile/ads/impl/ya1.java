package com.yandex.mobile.ads.impl;

import android.graphics.Bitmap;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes8.dex */
public final class ya1 extends as1 {

    /* JADX INFO: renamed from: m */
    private final ca1 f161336m = new ca1();

    /* JADX INFO: renamed from: n */
    private final ca1 f161337n = new ca1();

    /* JADX INFO: renamed from: o */
    private final C22823a f161338o = new C22823a();

    /* JADX INFO: renamed from: p */
    @Nullable
    private Inflater f161339p;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ya1$a */
    /* JADX INFO: loaded from: classes13.dex */
    private static final class C22823a {

        /* JADX INFO: renamed from: a */
        private final ca1 f161340a = new ca1();

        /* JADX INFO: renamed from: b */
        private final int[] f161341b = new int[256];

        /* JADX INFO: renamed from: c */
        private boolean f161342c;

        /* JADX INFO: renamed from: d */
        private int f161343d;

        /* JADX INFO: renamed from: e */
        private int f161344e;

        /* JADX INFO: renamed from: f */
        private int f161345f;

        /* JADX INFO: renamed from: g */
        private int f161346g;

        /* JADX INFO: renamed from: h */
        private int f161347h;

        /* JADX INFO: renamed from: i */
        private int f161348i;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:20:0x0095  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v23 */
    @Override // com.yandex.mobile.ads.impl.as1
    /* JADX INFO: renamed from: a */
    protected final kw1 mo134083a(byte[] bArr, int i3, boolean z2) throws mw1 {
        ArrayList arrayList;
        ?? r3;
        C22460ss c22460ssM140852a;
        ca1 ca1Var;
        int iM134782t;
        ca1 ca1Var2;
        int iM134763d;
        int iM134765e;
        int iM134785w;
        this.f161336m.m134756a(i3, bArr);
        ca1 ca1Var3 = this.f161336m;
        if (ca1Var3.m134753a() > 0 && ca1Var3.m134769g() == 120) {
            if (this.f161339p == null) {
                this.f161339p = new Inflater();
            }
            if (u12.m141301a(ca1Var3, this.f161337n, this.f161339p)) {
                ca1Var3.m134756a(this.f161337n.m134765e(), this.f161337n.m134762c());
            }
        }
        C22823a c22823a = this.f161338o;
        int i4 = 0;
        c22823a.f161343d = 0;
        c22823a.f161344e = 0;
        c22823a.f161345f = 0;
        c22823a.f161346g = 0;
        c22823a.f161347h = 0;
        c22823a.f161348i = 0;
        c22823a.f161340a.m134761c(0);
        c22823a.f161342c = false;
        ArrayList arrayList2 = new ArrayList();
        while (this.f161336m.m134753a() >= 3) {
            ca1 ca1Var4 = this.f161336m;
            C22823a c22823a2 = this.f161338o;
            int iM134765e2 = ca1Var4.m134765e();
            int iM134782t2 = ca1Var4.m134782t();
            int iM134788z = ca1Var4.m134788z();
            int iM134763d2 = ca1Var4.m134763d() + iM134788z;
            if (iM134763d2 > iM134765e2) {
                ca1Var4.m134766e(iM134765e2);
                arrayList = arrayList2;
                c22460ssM140852a = null;
            } else {
                if (iM134782t2 != 128) {
                    switch (iM134782t2) {
                        case 20:
                            c22823a2.getClass();
                            if (iM134788z % 5 == 2) {
                                ca1Var4.m134768f(2);
                                Arrays.fill(c22823a2.f161341b, i4);
                                int i5 = iM134788z / 5;
                                int i6 = 0;
                                while (i6 < i5) {
                                    int iM134782t3 = ca1Var4.m134782t();
                                    int iM134782t4 = ca1Var4.m134782t();
                                    int iM134782t5 = ca1Var4.m134782t();
                                    int iM134782t6 = ca1Var4.m134782t();
                                    int iM134782t7 = ca1Var4.m134782t();
                                    ArrayList arrayList3 = arrayList2;
                                    double d3 = iM134782t4;
                                    double d4 = iM134782t5 - 128;
                                    ca1 ca1Var5 = ca1Var4;
                                    int i7 = i5;
                                    double d5 = iM134782t6 - 128;
                                    int[] iArr = c22823a2.f161341b;
                                    int i8 = u12.f159069a;
                                    iArr[iM134782t3] = Math.max(0, Math.min((int) ((d5 * 1.772d) + d3), 255)) | (Math.max(0, Math.min((int) ((1.402d * d4) + d3), 255)) << 16) | (iM134782t7 << 24) | (Math.max(0, Math.min((int) ((d3 - (0.34414d * d5)) - (d4 * 0.71414d)), 255)) << 8);
                                    i6++;
                                    arrayList2 = arrayList3;
                                    i5 = i7;
                                    ca1Var4 = ca1Var5;
                                }
                                arrayList = arrayList2;
                                ca1Var2 = ca1Var4;
                                c22823a2.f161342c = true;
                            } else {
                                arrayList = arrayList2;
                                ca1Var2 = ca1Var4;
                            }
                            break;
                        case 21:
                            c22823a2.getClass();
                            if (iM134788z >= 4) {
                                ca1Var4.m134768f(3);
                                int i9 = iM134788z - 4;
                                if (!((ca1Var4.m134782t() & 128) != 0)) {
                                    iM134763d = c22823a2.f161340a.m134763d();
                                    iM134765e = c22823a2.f161340a.m134765e();
                                    if (iM134763d < iM134765e && i9 > 0) {
                                        int iMin = Math.min(i9, iM134765e - iM134763d);
                                        ca1Var4.m134758a(c22823a2.f161340a.m134762c(), iM134763d, iMin);
                                        c22823a2.f161340a.m134766e(iM134763d + iMin);
                                    }
                                } else if (i9 >= 7 && (iM134785w = ca1Var4.m134785w()) >= 4) {
                                    c22823a2.f161347h = ca1Var4.m134788z();
                                    c22823a2.f161348i = ca1Var4.m134788z();
                                    c22823a2.f161340a.m134761c(iM134785w - 4);
                                    i9 = iM134788z - 11;
                                    iM134763d = c22823a2.f161340a.m134763d();
                                    iM134765e = c22823a2.f161340a.m134765e();
                                    if (iM134763d < iM134765e) {
                                        int iMin2 = Math.min(i9, iM134765e - iM134763d);
                                        ca1Var4.m134758a(c22823a2.f161340a.m134762c(), iM134763d, iMin2);
                                        c22823a2.f161340a.m134766e(iM134763d + iMin2);
                                    }
                                }
                            }
                            arrayList = arrayList2;
                            ca1Var2 = ca1Var4;
                            break;
                        case 22:
                            c22823a2.getClass();
                            if (iM134788z >= 19) {
                                c22823a2.f161343d = ca1Var4.m134788z();
                                c22823a2.f161344e = ca1Var4.m134788z();
                                ca1Var4.m134768f(11);
                                c22823a2.f161345f = ca1Var4.m134788z();
                                c22823a2.f161346g = ca1Var4.m134788z();
                            }
                            arrayList = arrayList2;
                            ca1Var2 = ca1Var4;
                            break;
                        default:
                            arrayList = arrayList2;
                            ca1Var2 = ca1Var4;
                            break;
                    }
                    ca1Var = ca1Var2;
                    c22460ssM140852a = null;
                } else {
                    arrayList = arrayList2;
                    if (c22823a2.f161343d == 0 || c22823a2.f161344e == 0 || c22823a2.f161347h == 0 || c22823a2.f161348i == 0 || c22823a2.f161340a.m134765e() == 0 || c22823a2.f161340a.m134763d() != c22823a2.f161340a.m134765e() || !c22823a2.f161342c) {
                        r3 = 0;
                        c22460ssM140852a = null;
                    } else {
                        c22823a2.f161340a.m134766e(0);
                        int i10 = c22823a2.f161347h * c22823a2.f161348i;
                        int[] iArr2 = new int[i10];
                        int i11 = 0;
                        while (i11 < i10) {
                            int iM134782t8 = c22823a2.f161340a.m134782t();
                            if (iM134782t8 != 0) {
                                iM134782t = i11 + 1;
                                iArr2[i11] = c22823a2.f161341b[iM134782t8];
                            } else {
                                int iM134782t9 = c22823a2.f161340a.m134782t();
                                if (iM134782t9 != 0) {
                                    iM134782t = ((iM134782t9 & 64) == 0 ? iM134782t9 & 63 : ((iM134782t9 & 63) << 8) | c22823a2.f161340a.m134782t()) + i11;
                                    Arrays.fill(iArr2, i11, iM134782t, (iM134782t9 & 128) == 0 ? 0 : c22823a2.f161341b[c22823a2.f161340a.m134782t()]);
                                }
                            }
                            i11 = iM134782t;
                        }
                        c22460ssM140852a = new C22460ss.a().m140850a(Bitmap.createBitmap(iArr2, c22823a2.f161347h, c22823a2.f161348i, Bitmap.Config.ARGB_8888)).m140855b(c22823a2.f161345f / c22823a2.f161343d).m140856b(0).m140849a(0, c22823a2.f161346g / c22823a2.f161344e).m140848a(0).m140862d(c22823a2.f161347h / c22823a2.f161343d).m140847a(c22823a2.f161348i / c22823a2.f161344e).m140852a();
                        r3 = 0;
                    }
                    c22823a2.f161343d = r3;
                    c22823a2.f161344e = r3;
                    c22823a2.f161345f = r3;
                    c22823a2.f161346g = r3;
                    c22823a2.f161347h = r3;
                    c22823a2.f161348i = r3;
                    c22823a2.f161340a.m134761c(r3);
                    c22823a2.f161342c = r3;
                    ca1Var = ca1Var4;
                }
                ca1Var.m134766e(iM134763d2);
            }
            arrayList2 = arrayList;
            if (c22460ssM140852a != null) {
                arrayList2.add(c22460ssM140852a);
            }
            i4 = 0;
        }
        return new za1(Collections.unmodifiableList(arrayList2));
    }
}
