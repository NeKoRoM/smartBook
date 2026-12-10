package com.google.android.exoplayer2.util;

import android.util.Pair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class CodecSpecificDataUtil {

    /* JADX INFO: renamed from: a */
    private static final byte[] f80428a = {0, 0, 0, 1};

    /* JADX INFO: renamed from: b */
    private static final String[] f80429b = {"", "A", "B", "C"};

    /* JADX INFO: renamed from: a */
    public static String m73613a(int i3, int i4, int i5) {
        return String.format("avc1.%02X%02X%02X", Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
    }

    /* JADX INFO: renamed from: b */
    public static List m73614b(boolean z2) {
        return Collections.singletonList(z2 ? new byte[]{1} : new byte[]{0});
    }

    /* JADX INFO: renamed from: c */
    public static String m73615c(int i3, boolean z2, int i4, int i5, int[] iArr, int i6) {
        StringBuilder sb = new StringBuilder(Util.m73963D("hvc1.%s%d.%X.%c%d", f80429b[i3], Integer.valueOf(i4), Integer.valueOf(i5), Character.valueOf(z2 ? 'H' : 'L'), Integer.valueOf(i6)));
        int length = iArr.length;
        while (length > 0 && iArr[length - 1] == 0) {
            length--;
        }
        for (int i7 = 0; i7 < length; i7++) {
            sb.append(String.format(".%02X", Integer.valueOf(iArr[i7])));
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: d */
    public static byte[] m73616d(byte[] bArr, int i3, int i4) {
        byte[] bArr2 = f80428a;
        byte[] bArr3 = new byte[bArr2.length + i4];
        System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
        System.arraycopy(bArr, i3, bArr3, bArr2.length, i4);
        return bArr3;
    }

    /* JADX INFO: renamed from: e */
    private static int m73617e(byte[] bArr, int i3) {
        int length = bArr.length - f80428a.length;
        while (i3 <= length) {
            if (m73619g(bArr, i3)) {
                return i3;
            }
            i3++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: f */
    public static Pair m73618f(byte[] bArr) {
        boolean z2;
        ParsableByteArray parsableByteArray = new ParsableByteArray(bArr);
        int i3 = 0;
        int i4 = 0;
        while (true) {
            int i5 = i4 + 3;
            if (i5 >= bArr.length) {
                z2 = false;
                break;
            }
            if (parsableByteArray.m73843K() == 1 && (bArr[i5] & 240) == 32) {
                z2 = true;
                break;
            }
            parsableByteArray.m73853U(parsableByteArray.m73859f() - 2);
            i4++;
        }
        Assertions.m73583b(z2, "Invalid input: VOL not found.");
        ParsableBitArray parsableBitArray = new ParsableBitArray(bArr);
        parsableBitArray.m73827r((i4 + 4) * 8);
        parsableBitArray.m73827r(1);
        parsableBitArray.m73827r(8);
        if (parsableBitArray.m73816g()) {
            parsableBitArray.m73827r(4);
            parsableBitArray.m73827r(3);
        }
        if (parsableBitArray.m73817h(4) == 15) {
            parsableBitArray.m73827r(8);
            parsableBitArray.m73827r(8);
        }
        if (parsableBitArray.m73816g()) {
            parsableBitArray.m73827r(2);
            parsableBitArray.m73827r(1);
            if (parsableBitArray.m73816g()) {
                parsableBitArray.m73827r(79);
            }
        }
        Assertions.m73583b(parsableBitArray.m73817h(2) == 0, "Only supports rectangular video object layer shape.");
        Assertions.m73582a(parsableBitArray.m73816g());
        int iM73817h = parsableBitArray.m73817h(16);
        Assertions.m73582a(parsableBitArray.m73816g());
        if (parsableBitArray.m73816g()) {
            Assertions.m73582a(iM73817h > 0);
            for (int i6 = iM73817h - 1; i6 > 0; i6 >>= 1) {
                i3++;
            }
            parsableBitArray.m73827r(i3);
        }
        Assertions.m73582a(parsableBitArray.m73816g());
        int iM73817h2 = parsableBitArray.m73817h(13);
        Assertions.m73582a(parsableBitArray.m73816g());
        int iM73817h3 = parsableBitArray.m73817h(13);
        Assertions.m73582a(parsableBitArray.m73816g());
        parsableBitArray.m73827r(1);
        return Pair.create(Integer.valueOf(iM73817h2), Integer.valueOf(iM73817h3));
    }

    /* JADX INFO: renamed from: g */
    private static boolean m73619g(byte[] bArr, int i3) {
        if (bArr.length - i3 <= f80428a.length) {
            return false;
        }
        int i4 = 0;
        while (true) {
            byte[] bArr2 = f80428a;
            if (i4 >= bArr2.length) {
                return true;
            }
            if (bArr[i3 + i4] != bArr2[i4]) {
                return false;
            }
            i4++;
        }
    }

    /* JADX INFO: renamed from: h */
    public static Pair m73620h(byte[] bArr) {
        ParsableByteArray parsableByteArray = new ParsableByteArray(bArr);
        parsableByteArray.m73853U(9);
        int iM73840H = parsableByteArray.m73840H();
        parsableByteArray.m73853U(20);
        return Pair.create(Integer.valueOf(parsableByteArray.m73844L()), Integer.valueOf(iM73840H));
    }

    /* JADX INFO: renamed from: i */
    public static boolean m73621i(List list) {
        return list.size() == 1 && ((byte[]) list.get(0)).length == 1 && ((byte[]) list.get(0))[0] == 1;
    }

    /* JADX INFO: renamed from: j */
    public static byte[][] m73622j(byte[] bArr) {
        if (!m73619g(bArr, 0)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int iM73617e = 0;
        do {
            arrayList.add(Integer.valueOf(iM73617e));
            iM73617e = m73617e(bArr, iM73617e + f80428a.length);
        } while (iM73617e != -1);
        byte[][] bArr2 = new byte[arrayList.size()][];
        int i3 = 0;
        while (i3 < arrayList.size()) {
            int iIntValue = ((Integer) arrayList.get(i3)).intValue();
            int iIntValue2 = (i3 < arrayList.size() + (-1) ? ((Integer) arrayList.get(i3 + 1)).intValue() : bArr.length) - iIntValue;
            byte[] bArr3 = new byte[iIntValue2];
            System.arraycopy(bArr, iIntValue, bArr3, 0, iIntValue2);
            bArr2[i3] = bArr3;
            i3++;
        }
        return bArr2;
    }
}
