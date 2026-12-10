package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes11.dex */
public final class qb0 {

    /* JADX INFO: renamed from: a */
    public final List<byte[]> f157233a;

    /* JADX INFO: renamed from: b */
    public final int f157234b;

    /* JADX INFO: renamed from: c */
    public final float f157235c;

    /* JADX INFO: renamed from: d */
    @Nullable
    public final String f157236d;

    private qb0(List list, int i3, float f3, @Nullable String str) {
        this.f157233a = list;
        this.f157234b = i3;
        this.f157235c = f3;
        this.f157236d = str;
    }

    /* JADX INFO: renamed from: a */
    public static qb0 m140018a(ca1 ca1Var) throws ga1 {
        try {
            ca1Var.m134768f(21);
            int iM134782t = ca1Var.m134782t() & 3;
            int iM134782t2 = ca1Var.m134782t();
            int iM134763d = ca1Var.m134763d();
            int i3 = 0;
            int i4 = 0;
            for (int i5 = 0; i5 < iM134782t2; i5++) {
                ca1Var.m134768f(1);
                int iM134788z = ca1Var.m134788z();
                for (int i6 = 0; i6 < iM134788z; i6++) {
                    int iM134788z2 = ca1Var.m134788z();
                    i4 += iM134788z2 + 4;
                    ca1Var.m134768f(iM134788z2);
                }
            }
            ca1Var.m134766e(iM134763d);
            byte[] bArr = new byte[i4];
            float f3 = 1.0f;
            String strM135879a = null;
            int i7 = 0;
            int i8 = 0;
            while (i7 < iM134782t2) {
                int iM134782t3 = ca1Var.m134782t() & 127;
                int iM134788z3 = ca1Var.m134788z();
                int i9 = 0;
                while (i9 < iM134788z3) {
                    int iM134788z4 = ca1Var.m134788z();
                    System.arraycopy(dz0.f151738a, i3, bArr, i8, 4);
                    int i10 = i8 + 4;
                    System.arraycopy(ca1Var.m134762c(), ca1Var.m134763d(), bArr, i10, iM134788z4);
                    if (iM134782t3 == 33 && i9 == 0) {
                        dz0.C21509a c21509aM135616a = dz0.m135616a(bArr, i10, i10 + iM134788z4);
                        float f4 = c21509aM135616a.f151748g;
                        strM135879a = C21560eo.m135879a(c21509aM135616a.f151742a, c21509aM135616a.f151743b, c21509aM135616a.f151744c, c21509aM135616a.f151745d, c21509aM135616a.f151746e, c21509aM135616a.f151747f);
                        f3 = f4;
                    }
                    i8 = i10 + iM134788z4;
                    ca1Var.m134768f(iM134788z4);
                    i9++;
                    iM134782t2 = iM134782t2;
                    i3 = 0;
                }
                i7++;
                i3 = 0;
            }
            return new qb0(i4 == 0 ? Collections.emptyList() : Collections.singletonList(bArr), iM134782t + 1, f3, strM135879a);
        } catch (ArrayIndexOutOfBoundsException e3) {
            throw ga1.m136630a("Error parsing HEVC config", e3);
        }
    }
}
