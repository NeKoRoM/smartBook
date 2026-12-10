package com.applovin.impl;

/* JADX INFO: renamed from: com.applovin.impl.w6 */
/* JADX INFO: loaded from: classes4.dex */
public final class C5232w6 {

    /* JADX INFO: renamed from: a */
    public final int f60014a;

    /* JADX INFO: renamed from: b */
    public final int f60015b;

    /* JADX INFO: renamed from: c */
    public final String f60016c;

    private C5232w6(int i3, int i4, String str) {
        this.f60014a = i3;
        this.f60015b = i4;
        this.f60016c = str;
    }

    /* JADX INFO: renamed from: a */
    public static C5232w6 m53372a(C4177ah c4177ah) {
        String str;
        c4177ah.m46095g(2);
        int iM46111w = c4177ah.m46111w();
        int i3 = iM46111w >> 1;
        int iM46111w2 = ((c4177ah.m46111w() >> 3) & 31) | ((iM46111w & 1) << 5);
        if (i3 == 4 || i3 == 5 || i3 == 7) {
            str = "dvhe";
        } else if (i3 == 8) {
            str = "hev1";
        } else {
            if (i3 != 9) {
                return null;
            }
            str = "avc3";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(".0");
        sb.append(i3);
        sb.append(iM46111w2 >= 10 ? "." : ".0");
        sb.append(iM46111w2);
        return new C5232w6(i3, iM46111w2, sb.toString());
    }
}
