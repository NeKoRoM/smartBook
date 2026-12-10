package com.facebook.ads.redexgen.core;

import android.net.Uri;
import io.appmetrica.analytics.BuildConfig;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.H3 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8082H3 {
    public static byte[] A07;
    public final int A00;
    public final long A01;
    public final long A02;
    public final long A03;
    public final Uri A04;
    public final String A05;
    public final byte[] A06;

    static {
        A01();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 105);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A07 = new byte[]{111, 99, 110, 75, 94, 75, 121, 90, 79, 73, 113, 71};
    }

    public C8082H3(Uri uri, long j3, long j4, long j5, String str, int i3) {
        this(uri, null, j3, j4, j5, str, i3);
    }

    public C8082H3(Uri uri, long j3, long j4, String str) {
        this(uri, j3, j3, j4, str, 0);
    }

    public C8082H3(Uri uri, long j3, long j4, String str, int i3) {
        this(uri, j3, j3, j4, str, i3);
    }

    public C8082H3(Uri uri, byte[] bArr, long j3, long j4, long j5, String str, int i3) {
        boolean z2 = true;
        AbstractC8120Hf.A03(j3 >= 0);
        AbstractC8120Hf.A03(j4 >= 0);
        if (j5 <= 0 && j5 != -1) {
            z2 = false;
        }
        AbstractC8120Hf.A03(z2);
        this.A04 = uri;
        this.A06 = bArr;
        this.A01 = j3;
        this.A03 = j4;
        this.A02 = j5;
        this.A05 = str;
        this.A00 = i3;
    }

    public final boolean A02(int i3) {
        return (this.A00 & i3) == i3;
    }

    public final String toString() {
        StringBuilder sbAppend = new StringBuilder().append(A00(2, 9, 67)).append(this.A04);
        String strA00 = A00(0, 2, 42);
        return sbAppend.append(strA00).append(Arrays.toString(this.A06)).append(strA00).append(this.A01).append(strA00).append(this.A03).append(strA00).append(this.A02).append(strA00).append(this.A05).append(strA00).append(this.A00).append(A00(11, 1, BuildConfig.API_LEVEL)).toString();
    }
}
