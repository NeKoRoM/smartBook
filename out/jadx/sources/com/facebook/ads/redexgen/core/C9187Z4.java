package com.facebook.ads.redexgen.core;

import android.os.SystemClock;
import android.util.Log;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Z4 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9187Z4 implements InterfaceC7729Ax {
    public static byte[] A01;
    public final /* synthetic */ C9186Z3 A00;

    static {
        A01();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 9);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{56, 44, -97, -45, -62, -57, -51, -78, -48, -65, -63, -55, -90, -60, -53, -52, -49, -58, -53, -60, 125, -58, -54, -51, -52, -48, -48, -58, -65, -55, -42, 125, -55, -66, -49, -60, -62, 125, -66, -46, -63, -58, -52, 125, -55, -66, -47, -62, -53, -64, -42, -105, 125, -92, -63, -58, -61, -70, -64, -58, -60, 113, -78, -58, -75, -70, -64, 113, -59, -70, -66, -74, -60, -59, -78, -66, -63, 113, 121, -73, -61, -78, -66, -74, 113, -63, -64, -60, -70, -59, -70, -64, -65, 113, -66, -70, -60, -66, -78, -59, -76, -71, 122, -117, 113, 118, -109, -104, -107, -116, -110, -104, -106, 67, -124, -104, -121, -116, -110, 67, -105, -116, -112, -120, -106, -105, -124, -112, -109, 67, 75, -106, -100, -106, -105, -120, -112, 67, -122, -113, -110, -122, -114, 67, -112, -116, -106, -112, -124, -105, -122, -117, 76, 93, 67};
    }

    public C9187Z4(C9186Z3 c9186z3) {
        this.A00 = c9186z3;
    }

    public /* synthetic */ C9187Z4(C9186Z3 c9186z3, C7732B0 c7732b0) {
        this(c9186z3);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7729Ax
    public final void ACM(long j3) {
        Log.w(A00(2, 10, 85), A00(12, 41, 84) + j3);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7729Ax
    public final void ADB(long j3, long j4, long j5, long j6) {
        StringBuilder sbAppend = new StringBuilder().append(A00(53, 52, 72)).append(j3);
        String strA00 = A00(0, 2, 3);
        String string = sbAppend.append(strA00).append(j4).append(strA00).append(j5).append(strA00).append(j6).append(strA00).append(this.A00.A03()).append(strA00).append(this.A00.A04()).toString();
        if (!C9186Z3.A0q) {
            String message = A00(2, 10, 85);
            Log.w(message, string);
            return;
        }
        throw new C7735B3(string, null);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7729Ax
    public final void ADk(long j3, long j4, long j5, long j6) {
        StringBuilder sbAppend = new StringBuilder().append(A00(105, 50, 26)).append(j3);
        String strA00 = A00(0, 2, 3);
        String string = sbAppend.append(strA00).append(j4).append(strA00).append(j5).append(strA00).append(j6).append(strA00).append(this.A00.A03()).append(strA00).append(this.A00.A04()).toString();
        if (!C9186Z3.A0q) {
            String message = A00(2, 10, 85);
            Log.w(message, string);
            return;
        }
        throw new C7735B3(string, null);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7729Ax
    public final void ADt(int i3, long j3) {
        if (this.A00.A0R != null) {
            this.A00.A0R.ADu(i3, j3, SystemClock.elapsedRealtime() - this.A00.A0E);
        }
    }
}
