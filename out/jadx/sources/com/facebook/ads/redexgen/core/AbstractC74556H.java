package com.facebook.ads.redexgen.core;

import android.text.TextUtils;
import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6H */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC74556H {
    public static byte[] A00;
    public static String[] A01 = {"T8", "", "As3hIStO2xNa0GSSHrkEVjQu", "DXoFAMJTZKDaTyX0if7pZrkyLA7XvGsC", "niDMG5wZxQy0H8acRFWa8hH2XuraMrTN", "878XRXnWNCNw6FCwqGtfz4QO6Hd03tfb", "ID5FT62NpqbpmPra08cWCCHJVsi2pDHC", "txdj"};
    public static final AtomicReference<C74536F> A02;
    public static final AtomicReference<String> A03;

    public static String A04(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
        int i6 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A01[7].length() != 4) {
                throw new RuntimeException();
            }
            A01[6] = "PcSdqCtN9qYKSfDsPVWrfTZjyuiu0dLa";
            if (i6 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 86);
            i6++;
        }
    }

    public static void A05() {
        A00 = new byte[]{19, Ascii.ESC, Ascii.SYN, 17, 33, 40, Ascii.ETB, 36, 36, Ascii.ESC, Ascii.SYN, Ascii.ETB, 17, Ascii.f52489SI, Ascii.CAN, Ascii.f52489SI, Ascii.f52483FS, 19, Ascii.f52480CR, 43, 38, 40, 35, 33, 49, 56, 39, 52, 52, 43, 38, 39};
    }

    static {
        A05();
        A02 = new AtomicReference<>();
        A03 = new AtomicReference<>(A04(0, 0, 12));
    }

    public static C74536F A00() {
        C74536F advertisingIdInfo = A02.get();
        if (advertisingIdInfo == null) {
            return C74536F.A00();
        }
        return advertisingIdInfo;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000a, code lost:
    
        if (android.text.TextUtils.isEmpty(r6.A03()) != false) goto L5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C74536F A01(C75317j c75317j, C74536F c74536f) {
        if (c74536f != null) {
            try {
            } catch (Throwable t2) {
                c75317j.A07().AA0(A04(12, 7, 84), AbstractC75628E.A1Q, new C75638F(t2));
            }
        }
        return AbstractC74606N.A00(c75317j);
        return c74536f;
    }

    public static C74536F A02(C75317j c75317j, C74536F c74536f, C74546G c74546g) {
        C74566I c74566iA00 = null;
        try {
            if (AbstractC8186Il.A06(c75317j) && (c74536f == null || TextUtils.isEmpty(c74536f.A03()))) {
                c74566iA00 = AbstractC74576J.A00(c75317j.getContentResolver());
            }
        } catch (Throwable th) {
            c75317j.A07().AA0(A04(12, 7, 84), AbstractC75628E.A1S, new C75638F(th));
        }
        if (c74566iA00 != null && c74566iA00.A01 != null) {
            A03.set(c74566iA00.A01);
            c74546g.A05(c74566iA00.A01);
        }
        if (c74536f == null && c74566iA00 != null && !TextUtils.isEmpty(c74566iA00.A00)) {
            return new C74536F(c74566iA00.A00, c74566iA00.A02, EnumC74526E.A04);
        }
        return c74536f;
    }

    public static String A03() {
        String attributionId = A03.get();
        if (attributionId == null) {
            return A04(0, 0, 12);
        }
        return attributionId;
    }

    public static void A06(C74546G c74546g) {
        A02.set(c74546g.A02());
        A03.set(c74546g.A03());
    }

    public static void A07(C75317j c75317j) {
        long jA01;
        C74536F advertisingIdInfo;
        try {
            C74546G c74546g = new C74546G(c75317j);
            A06(c74546g);
            if (A08()) {
                return;
            }
            C74536F advertisingIdInfo2 = A02.get();
            if (advertisingIdInfo2 != null && !TextUtils.isEmpty(advertisingIdInfo2.A03())) {
                jA01 = advertisingIdInfo2.A01();
            } else {
                jA01 = -1;
            }
            if (jA01 > 0 && System.currentTimeMillis() - jA01 < AbstractC8186Il.A00(c75317j)) {
                return;
            }
            if (AbstractC8186Il.A07(c75317j)) {
                advertisingIdInfo = A01(c75317j, A02(c75317j, null, c74546g));
            } else {
                advertisingIdInfo = A02(c75317j, A01(c75317j, null), c74546g);
            }
            if (advertisingIdInfo != null && !TextUtils.isEmpty(advertisingIdInfo.A03())) {
                A02.set(advertisingIdInfo);
                c74546g.A04(advertisingIdInfo);
            }
        } catch (Throwable t2) {
            c75317j.A07().AA0(A04(12, 7, 84), AbstractC75628E.A1R, new C75638F(t2));
        }
    }

    public static boolean A08() {
        boolean z2 = false;
        boolean updated = C8327L7.A04();
        if (updated) {
            String strA04 = A04(0, 12, 92);
            boolean updated2 = C8327L7.A05(strA04);
            if (updated2) {
                A03.set(C8327L7.A01(strA04));
                z2 = true;
            }
        }
        boolean zA04 = C8327L7.A04();
        if (A01[7].length() != 4) {
            throw new RuntimeException();
        }
        A01[6] = "Cpq5b7Aomj18wFHDN8BPNJlk9AiHAVMm";
        if (!zA04) {
            return z2;
        }
        String strA05 = A04(19, 13, 108);
        boolean updated3 = C8327L7.A05(strA05);
        if (updated3) {
            String strA01 = C8327L7.A01(strA05);
            AtomicReference<C74536F> atomicReference = A02;
            if (strA01 == null) {
                if (A01[7].length() != 4) {
                    A01[7] = "Ywke";
                    strA01 = A04(0, 0, 2);
                } else {
                    A01[5] = "aB8iQRCNNWTx0AWcZvgXlT81SikGsrWB";
                    strA01 = A04(0, 0, 12);
                }
            }
            atomicReference.set(new C74536F(strA01, false, EnumC74526E.A03));
            return true;
        }
        return z2;
    }
}
