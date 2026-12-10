package com.facebook.ads.redexgen.core;

import android.net.Uri;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.X2 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9064X2 implements InterfaceC8078Gz {
    public static byte[] A00;
    public static final InterfaceC8077Gy A01;
    public static final C9064X2 A02;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 65);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{95, 110, 118, 118, 98, 59, 104, 116, 110, 105, 120, 126};
    }

    static {
        A01();
        A02 = new C9064X2();
        A01 = new C9065X3();
    }

    public C9064X2() {
    }

    public /* synthetic */ C9064X2(C9065X3 c9065x3) {
        this();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8078Gz
    public final Uri A8c() {
        return null;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8078Gz
    public final long AEE(C8082H3 c8082h3) throws IOException {
        throw new IOException(A00(0, 12, 90));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8078Gz
    public final void close() throws IOException {
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8078Gz
    public final int read(byte[] bArr, int i3, int i4) throws IOException {
        throw new UnsupportedOperationException();
    }
}
