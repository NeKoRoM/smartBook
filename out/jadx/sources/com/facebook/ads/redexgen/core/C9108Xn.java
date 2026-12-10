package com.facebook.ads.redexgen.core;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xn */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9108Xn implements InterfaceC7885DV {
    public static byte[] A02;
    public MediaCodecInfo[] A00;
    public final int A01;

    static {
        A02();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 13);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{33, 55, 49, 39, 32, 55, Ascii.DEL, 34, 62, 51, 43, 48, 51, 49, 57};
    }

    public C9108Xn(boolean z2) {
        this.A01 = z2 ? 1 : 0;
    }

    private void A01() {
        if (this.A00 == null) {
            this.A00 = new MediaCodecList(this.A01).getCodecInfos();
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7885DV
    public final int A6s() {
        A01();
        return this.A00.length;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7885DV
    public final MediaCodecInfo A6t(int i3) {
        A01();
        return this.A00[i3];
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7885DV
    public final boolean A9g(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported(A00(0, 15, 95));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7885DV
    public final boolean AG5() {
        return true;
    }
}
