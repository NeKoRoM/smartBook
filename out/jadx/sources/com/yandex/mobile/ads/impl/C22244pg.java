package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.pg */
/* JADX INFO: loaded from: classes5.dex */
public final class C22244pg {

    /* JADX INFO: renamed from: a */
    public final List<byte[]> f156708a;

    /* JADX INFO: renamed from: b */
    public final int f156709b;

    /* JADX INFO: renamed from: c */
    public final int f156710c;

    /* JADX INFO: renamed from: d */
    public final int f156711d;

    /* JADX INFO: renamed from: e */
    public final float f156712e;

    /* JADX INFO: renamed from: f */
    @Nullable
    public final String f156713f;

    private C22244pg(ArrayList arrayList, int i3, int i4, int i5, float f3, @Nullable String str) {
        this.f156708a = arrayList;
        this.f156709b = i3;
        this.f156710c = i4;
        this.f156711d = i5;
        this.f156712e = f3;
        this.f156713f = str;
    }

    /* JADX INFO: renamed from: a */
    public static C22244pg m139790a(ca1 ca1Var) throws ga1 {
        String str;
        int i3;
        int i4;
        float f3;
        try {
            ca1Var.m134768f(4);
            int iM134782t = (ca1Var.m134782t() & 3) + 1;
            if (iM134782t == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int iM134782t2 = ca1Var.m134782t() & 31;
            for (int i5 = 0; i5 < iM134782t2; i5++) {
                int iM134788z = ca1Var.m134788z();
                int iM134763d = ca1Var.m134763d();
                ca1Var.m134768f(iM134788z);
                arrayList.add(C21560eo.m135881a(ca1Var.m134762c(), iM134763d, iM134788z));
            }
            int iM134782t3 = ca1Var.m134782t();
            for (int i6 = 0; i6 < iM134782t3; i6++) {
                int iM134788z2 = ca1Var.m134788z();
                int iM134763d2 = ca1Var.m134763d();
                ca1Var.m134768f(iM134788z2);
                arrayList.add(C21560eo.m135881a(ca1Var.m134762c(), iM134763d2, iM134788z2));
            }
            if (iM134782t2 > 0) {
                dz0.C21511c c21511cM135618b = dz0.m135618b((byte[]) arrayList.get(0), iM134782t, ((byte[]) arrayList.get(0)).length);
                int i7 = c21511cM135618b.f151755e;
                int i8 = c21511cM135618b.f151756f;
                float f4 = c21511cM135618b.f151757g;
                str = String.format("avc1.%02X%02X%02X", Integer.valueOf(c21511cM135618b.f151751a), Integer.valueOf(c21511cM135618b.f151752b), Integer.valueOf(c21511cM135618b.f151753c));
                i4 = i8;
                f3 = f4;
                i3 = i7;
            } else {
                str = null;
                i3 = -1;
                i4 = -1;
                f3 = 1.0f;
            }
            return new C22244pg(arrayList, iM134782t, i3, i4, f3, str);
        } catch (ArrayIndexOutOfBoundsException e3) {
            throw ga1.m136630a("Error parsing AVC config", e3);
        }
    }
}
