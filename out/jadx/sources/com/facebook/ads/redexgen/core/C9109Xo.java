package com.facebook.ads.redexgen.core;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xo */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9109Xo implements InterfaceC7885DV {
    public static byte[] A00;

    static {
        A01();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 47);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{73, 86, 91, 90, 80, Ascii.DLE, 94, 73, 92};
    }

    public C9109Xo() {
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7885DV
    public final int A6s() {
        return MediaCodecList.getCodecCount();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7885DV
    public final MediaCodecInfo A6t(int i3) {
        return MediaCodecList.getCodecInfoAt(i3);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7885DV
    public final boolean A9g(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return A00(0, 9, 16).equals(str);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7885DV
    public final boolean AG5() {
        return false;
    }
}
