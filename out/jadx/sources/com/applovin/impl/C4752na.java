package com.applovin.impl;

import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.na */
/* JADX INFO: loaded from: classes.dex */
public final class C4752na {

    /* JADX INFO: renamed from: a */
    public final List f56883a;

    /* JADX INFO: renamed from: b */
    public final int f56884b;

    /* JADX INFO: renamed from: c */
    public final String f56885c;

    private C4752na(List list, int i3, String str) {
        this.f56883a = list;
        this.f56884b = i3;
        this.f56885c = str;
    }

    /* JADX INFO: renamed from: a */
    public static C4752na m50223a(C4177ah c4177ah) throws C4250ch {
        try {
            c4177ah.m46095g(21);
            int iM46111w = c4177ah.m46111w() & 3;
            int iM46111w2 = c4177ah.m46111w();
            int iM46088d = c4177ah.m46088d();
            int i3 = 0;
            for (int i4 = 0; i4 < iM46111w2; i4++) {
                c4177ah.m46095g(1);
                int iM46074C = c4177ah.m46074C();
                for (int i5 = 0; i5 < iM46074C; i5++) {
                    int iM46074C2 = c4177ah.m46074C();
                    i3 += iM46074C2 + 4;
                    c4177ah.m46095g(iM46074C2);
                }
            }
            c4177ah.m46093f(iM46088d);
            byte[] bArr = new byte[i3];
            String strM50359a = null;
            int i6 = 0;
            for (int i7 = 0; i7 < iM46111w2; i7++) {
                int iM46111w3 = c4177ah.m46111w() & 127;
                int iM46074C3 = c4177ah.m46074C();
                for (int i8 = 0; i8 < iM46074C3; i8++) {
                    int iM46074C4 = c4177ah.m46074C();
                    byte[] bArr2 = AbstractC5315yf.f60657a;
                    System.arraycopy(bArr2, 0, bArr, i6, bArr2.length);
                    int length = i6 + bArr2.length;
                    System.arraycopy(c4177ah.m46087c(), c4177ah.m46088d(), bArr, length, iM46074C4);
                    if (iM46111w3 == 33 && i8 == 0) {
                        strM50359a = AbstractC4782o3.m50359a(new C4214bh(bArr, length, length + iM46074C4));
                    }
                    i6 = length + iM46074C4;
                    c4177ah.m46095g(iM46074C4);
                }
            }
            return new C4752na(i3 == 0 ? null : Collections.singletonList(bArr), iM46111w + 1, strM50359a);
        } catch (ArrayIndexOutOfBoundsException e3) {
            throw C4250ch.m46849a("Error parsing HEVC config", e3);
        }
    }
}
