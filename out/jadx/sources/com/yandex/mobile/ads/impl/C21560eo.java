package com.yandex.mobile.ads.impl;

import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.eo */
/* JADX INFO: loaded from: classes8.dex */
public final class C21560eo {

    /* JADX INFO: renamed from: a */
    private static final byte[] f152033a = {0, 0, 0, 1};

    /* JADX INFO: renamed from: b */
    private static final String[] f152034b = {"", "A", "B", "C"};

    /* JADX INFO: renamed from: a */
    public static String m135879a(int i3, boolean z2, int i4, int i5, int[] iArr, int i6) {
        Object[] objArr = {f152034b[i3], Integer.valueOf(i4), Integer.valueOf(i5), Character.valueOf(z2 ? 'H' : 'L'), Integer.valueOf(i6)};
        int i7 = u12.f159069a;
        StringBuilder sb = new StringBuilder(String.format(Locale.US, "hvc1.%s%d.%X.%c%d", objArr));
        int length = iArr.length;
        while (length > 0 && iArr[length - 1] == 0) {
            length--;
        }
        for (int i8 = 0; i8 < length; i8++) {
            sb.append(String.format(".%02X", Integer.valueOf(iArr[i8])));
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public static boolean m135880a(List<byte[]> list) {
        return list.size() == 1 && list.get(0).length == 1 && list.get(0)[0] == 1;
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m135881a(byte[] bArr, int i3, int i4) {
        byte[] bArr2 = new byte[i4 + 4];
        System.arraycopy(f152033a, 0, bArr2, 0, 4);
        System.arraycopy(bArr, i3, bArr2, 4, i4);
        return bArr2;
    }
}
