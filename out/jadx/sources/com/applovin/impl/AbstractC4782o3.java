package com.applovin.impl;

import android.util.Pair;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.o3 */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AbstractC4782o3 {

    /* JADX INFO: renamed from: a */
    private static final byte[] f57065a = {0, 0, 0, 1};

    /* JADX INFO: renamed from: b */
    private static final String[] f57066b = {"", "A", "B", "C"};

    /* JADX INFO: renamed from: a */
    public static Pair m50357a(byte[] bArr) {
        C4177ah c4177ah = new C4177ah(bArr);
        c4177ah.m46093f(9);
        int iM46111w = c4177ah.m46111w();
        c4177ah.m46093f(20);
        return Pair.create(Integer.valueOf(c4177ah.m46072A()), Integer.valueOf(iM46111w));
    }

    /* JADX INFO: renamed from: a */
    public static String m50358a(int i3, int i4, int i5) {
        return String.format("avc1.%02X%02X%02X", Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
    }

    /* JADX INFO: renamed from: a */
    public static String m50359a(C4214bh c4214bh) {
        c4214bh.m46585d(24);
        int iM46582b = c4214bh.m46582b(2);
        boolean zM46584c = c4214bh.m46584c();
        int iM46582b2 = c4214bh.m46582b(5);
        int i3 = 0;
        for (int i4 = 0; i4 < 32; i4++) {
            if (c4214bh.m46584c()) {
                i3 |= 1 << i4;
            }
        }
        int i5 = 6;
        int[] iArr = new int[6];
        for (int i6 = 0; i6 < 6; i6++) {
            iArr[i6] = c4214bh.m46582b(8);
        }
        StringBuilder sb = new StringBuilder(AbstractC5288xp.m53934a("hvc1.%s%d.%X.%c%d", f57066b[iM46582b], Integer.valueOf(iM46582b2), Integer.valueOf(i3), Character.valueOf(zM46584c ? 'H' : 'L'), Integer.valueOf(c4214bh.m46582b(8))));
        while (i5 > 0 && iArr[i5 - 1] == 0) {
            i5--;
        }
        for (int i7 = 0; i7 < i5; i7++) {
            sb.append(String.format(".%02X", Integer.valueOf(iArr[i7])));
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public static List m50360a(boolean z2) {
        return Collections.singletonList(z2 ? new byte[]{1} : new byte[]{0});
    }

    /* JADX INFO: renamed from: a */
    public static boolean m50361a(List list) {
        return list.size() == 1 && ((byte[]) list.get(0)).length == 1 && ((byte[]) list.get(0))[0] == 1;
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m50362a(byte[] bArr, int i3, int i4) {
        byte[] bArr2 = f57065a;
        byte[] bArr3 = new byte[bArr2.length + i4];
        System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
        System.arraycopy(bArr, i3, bArr3, bArr2.length, i4);
        return bArr3;
    }
}
