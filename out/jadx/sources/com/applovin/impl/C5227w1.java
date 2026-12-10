package com.applovin.impl;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.w1 */
/* JADX INFO: loaded from: classes4.dex */
public final class C5227w1 {

    /* JADX INFO: renamed from: a */
    public final List f59936a;

    /* JADX INFO: renamed from: b */
    public final int f59937b;

    /* JADX INFO: renamed from: c */
    public final int f59938c;

    /* JADX INFO: renamed from: d */
    public final int f59939d;

    /* JADX INFO: renamed from: e */
    public final float f59940e;

    /* JADX INFO: renamed from: f */
    public final String f59941f;

    private C5227w1(List list, int i3, int i4, int i5, float f3, String str) {
        this.f59936a = list;
        this.f59937b = i3;
        this.f59938c = i4;
        this.f59939d = i5;
        this.f59940e = f3;
        this.f59941f = str;
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m53296a(C4177ah c4177ah) {
        int iM46074C = c4177ah.m46074C();
        int iM46088d = c4177ah.m46088d();
        c4177ah.m46095g(iM46074C);
        return AbstractC4782o3.m50362a(c4177ah.m46087c(), iM46088d, iM46074C);
    }

    /* JADX INFO: renamed from: b */
    public static C5227w1 m53297b(C4177ah c4177ah) throws C4250ch {
        String strM50358a;
        int i3;
        int i4;
        float f3;
        try {
            c4177ah.m46095g(4);
            int iM46111w = (c4177ah.m46111w() & 3) + 1;
            if (iM46111w == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int iM46111w2 = c4177ah.m46111w() & 31;
            for (int i5 = 0; i5 < iM46111w2; i5++) {
                arrayList.add(m53296a(c4177ah));
            }
            int iM46111w3 = c4177ah.m46111w();
            for (int i6 = 0; i6 < iM46111w3; i6++) {
                arrayList.add(m53296a(c4177ah));
            }
            if (iM46111w2 > 0) {
                AbstractC5315yf.b bVarM54165c = AbstractC5315yf.m54165c((byte[]) arrayList.get(0), iM46111w, ((byte[]) arrayList.get(0)).length);
                int i7 = bVarM54165c.f60668e;
                int i8 = bVarM54165c.f60669f;
                float f4 = bVarM54165c.f60670g;
                strM50358a = AbstractC4782o3.m50358a(bVarM54165c.f60664a, bVarM54165c.f60665b, bVarM54165c.f60666c);
                i3 = i7;
                i4 = i8;
                f3 = f4;
            } else {
                strM50358a = null;
                i3 = -1;
                i4 = -1;
                f3 = 1.0f;
            }
            return new C5227w1(arrayList, iM46111w, i3, i4, f3, strM50358a);
        } catch (ArrayIndexOutOfBoundsException e3) {
            throw C4250ch.m46849a("Error parsing AVC config", e3);
        }
    }
}
