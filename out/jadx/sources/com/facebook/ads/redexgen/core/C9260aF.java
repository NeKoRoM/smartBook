package com.facebook.ads.redexgen.core;

import android.text.TextUtils;
import com.facebook.ads.NativeAdBase;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aF */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9260aF implements InterfaceC71901x {
    public static byte[] A03;
    public static String[] A04 = {"2TNZv5rtJTplZyjTIrSAFwUR6QP", "UjegX20Mk8HUIHIT", "Ti96PrkTuXG6IMzmEs5GDJe0LgUxYJn1", "WKFIsio5", "sT4eIPa9", "0D70Whi8Ioa2N41OWBvmw3gUZoSjgMHO", "iH11Sl", "erLbaj7N4o7d5mJ3hEM6"};
    public C74265o A00;
    public C9237Zs A01;
    public final NativeAdBase.MediaCacheFlag A02;

    public static String A02(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i3, i3 + i4);
        int i6 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A04[6].length() == 1) {
                throw new RuntimeException();
            }
            A04[0] = "MdmGKNh4C3mG92xgGyorPLR3SXO";
            if (i6 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 88);
            i6++;
        }
    }

    public static void A03() {
        A03 = new byte[]{-26, -39, -20, -31, -18, -35, -28, -35, -38, -35, -34, -26, -35};
    }

    static {
        A03();
    }

    public C9260aF(C74265o c74265o, C9237Zs c9237Zs, NativeAdBase.MediaCacheFlag mediaCacheFlag) {
        this.A00 = c74265o;
        this.A01 = c9237Zs;
        this.A02 = mediaCacheFlag;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC71901x
    public final void ABs(C8242Jg c8242Jg) {
        AbstractC8285KP.A00(new C9263aI(this, c8242Jg));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC71901x
    public final void ACq(List<C9396cU> list) {
        C74786f manager = new C74786f(this.A01);
        String firstRequestId = A02(6, 7, 23);
        for (C9396cU c9396cU : list) {
            if (A02(6, 7, 23).equals(firstRequestId)) {
                firstRequestId = c9396cU.A0G();
            }
            if (this.A02.equals(NativeAdBase.MediaCacheFlag.ALL)) {
                if (c9396cU.A0E().A0F() != null) {
                    manager.A0b(new C74766d(c9396cU.A0E().A0F().getUrl(), c9396cU.A0E().A0F().getHeight(), c9396cU.A0E().A0F().getWidth(), c9396cU.A0G(), A02(0, 6, 32)));
                }
                if (c9396cU.A0E().A0E() != null) {
                    manager.A0b(new C74766d(c9396cU.A0E().A0E().getUrl(), c9396cU.A0E().A0E().getHeight(), c9396cU.A0E().A0E().getWidth(), c9396cU.A0G(), A02(0, 6, 32)));
                }
                if (!TextUtils.isEmpty(c9396cU.A0E().A0b())) {
                    manager.A0a(new C74746b(c9396cU.A0E().A0b(), c9396cU.A0G(), A02(0, 6, 32), c9396cU.A0E().A0A()));
                }
            }
        }
        manager.A0W(new C9261aG(this, list), new C74716Y(firstRequestId, A02(0, 6, 32)));
    }
}
