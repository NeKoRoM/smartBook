package com.facebook.ads.redexgen.core;

import android.media.MediaFormat;
import com.facebook.ads.internal.exoplayer2.thirdparty.video.ColorInfo;
import com.json.InterfaceC13347c3;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.DX */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC7887DX {
    public static byte[] A00;

    static {
        A01();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 81);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{-33, -21, -24, -21, -18, -87, -18, -35, -22, -29, -31, -8, 4, 1, 4, 7, -62, 8, 9, -10, 3, -7, -10, 7, -7, -15, -3, -6, -3, 0, -69, 2, 0, -17, -4, 1, -12, -13, 0, 35, 51, 36, -19, -9, -13, 1, -68, 2, 3, -16, 3, -8, -14, -68, -8, -3, -11, -2};
    }

    public static void A02(MediaFormat mediaFormat, ColorInfo colorInfo) {
        if (colorInfo != null) {
            A04(mediaFormat, A00(25, 14, 61), colorInfo.A03);
            A04(mediaFormat, A00(11, 14, 68), colorInfo.A02);
            A04(mediaFormat, A00(0, 11, 43), colorInfo.A01);
            A05(mediaFormat, A00(43, 15, 62), colorInfo.A04);
        }
    }

    public static void A03(MediaFormat mediaFormat, String str, float f3) {
        if (f3 != -1.0f) {
            mediaFormat.setFloat(str, f3);
        }
    }

    public static void A04(MediaFormat mediaFormat, String str, int i3) {
        if (i3 != -1) {
            mediaFormat.setInteger(str, i3);
        }
    }

    public static void A05(MediaFormat mediaFormat, String str, byte[] bArr) {
        if (bArr != null) {
            mediaFormat.setByteBuffer(str, ByteBuffer.wrap(bArr));
        }
    }

    public static void A06(MediaFormat mediaFormat, List<byte[]> list) {
        for (int i3 = 0; i3 < i; i3++) {
            mediaFormat.setByteBuffer(A00(39, 4, InterfaceC13347c3.d.b.f99518i) + i3, ByteBuffer.wrap(list.get(i3)));
        }
    }
}
