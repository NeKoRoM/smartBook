package com.facebook.ads.redexgen.core;

import com.facebook.ads.NativeAdBase;
import java.util.Arrays;
import javax.annotation.Nullable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.JQ */
/* JADX INFO: loaded from: assets/audience_network.dex */
public enum EnumC8227JQ {
    A05(0, NativeAdBase.MediaCacheFlag.NONE),
    A04(1, NativeAdBase.MediaCacheFlag.ALL);

    public static byte[] A02;
    public final long A00;
    public final NativeAdBase.MediaCacheFlag A01;

    public static String A01(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 19);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{117, -128, -128, -123, -122, -123, 124};
    }

    static {
        A02();
    }

    EnumC8227JQ(long j3, NativeAdBase.MediaCacheFlag mediaCacheFlag) {
        this.A00 = j3;
        this.A01 = mediaCacheFlag;
    }

    @Nullable
    public static EnumC8227JQ A00(NativeAdBase.MediaCacheFlag mediaCacheFlag) {
        for (EnumC8227JQ enumC8227JQ : values()) {
            if (enumC8227JQ.A01 == mediaCacheFlag) {
                return enumC8227JQ;
            }
        }
        return null;
    }
}
