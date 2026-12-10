package com.facebook.ads.redexgen.core;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yi */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9165Yi extends AbstractC7803CB {
    public static byte[] A01;
    public static String[] A02 = {"swRCXzzYsYoP8OECiDxTO54f3LG38", "4mMxchX9eTKWcUMbEzzbeTKtMtPaQOs", "Xh7ZpLnI5g0AvtHLdYA6RWKofXnumxIG", "5RXJ", "Vqtapz8Iv", "pVwTkokalGpdr", "NZeIzFT7NtL3BMGbT6cfoawDteogj", "Nl9nBczWjc"};
    public long A00;

    public static String A04(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 123);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0A() {
        A01 = new byte[]{89, 106, 103, 86, 105, 94, 100, 99, 51, 50, 17, 41, 56, 37, 8, 37, 56, 37};
    }

    static {
        A0A();
    }

    public C9165Yi() {
        super(null);
        this.A00 = C16907C.TIME_UNSET;
    }

    public static int A00(C8145I4 c8145i4) {
        return c8145i4.A0E();
    }

    public static Boolean A01(C8145I4 c8145i4) {
        return Boolean.valueOf(c8145i4.A0E() == 1);
    }

    public static Double A02(C8145I4 c8145i4) {
        return Double.valueOf(Double.longBitsToDouble(c8145i4.A0L()));
    }

    public static Object A03(C8145I4 c8145i4, int i3) {
        switch (i3) {
            case 0:
                return A02(c8145i4);
            case 1:
                return A01(c8145i4);
            case 2:
                return A05(c8145i4);
            case 3:
                return A09(c8145i4);
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            default:
                return null;
            case 8:
                HashMap<String, Object> mapA08 = A08(c8145i4);
                if (A02[2].charAt(22) != 'K') {
                    throw new RuntimeException();
                }
                A02[2] = "Sxm2Bc4tXHoV7tL5LxeqP9KUDfvbsTCx";
                return mapA08;
            case 10:
                return A06(c8145i4);
            case 11:
                return A07(c8145i4);
        }
    }

    public static String A05(C8145I4 c8145i4) {
        int iA0I = c8145i4.A0I();
        int iA06 = c8145i4.A06();
        c8145i4.A0Z(iA0I);
        return new String(c8145i4.A00, iA06, iA0I);
    }

    public static ArrayList<Object> A06(C8145I4 c8145i4) {
        int iA0H = c8145i4.A0H();
        ArrayList<Object> arrayList = new ArrayList<>(iA0H);
        for (int i3 = 0; i3 < iA0H; i3++) {
            int count = A00(c8145i4);
            arrayList.add(A03(c8145i4, count));
        }
        return arrayList;
    }

    public static Date A07(C8145I4 c8145i4) {
        Date date = new Date((long) A02(c8145i4).doubleValue());
        c8145i4.A0Z(2);
        return date;
    }

    public static HashMap<String, Object> A08(C8145I4 c8145i4) {
        int iA0H = c8145i4.A0H();
        HashMap<String, Object> map = new HashMap<>(iA0H);
        for (int type = 0; type < iA0H; type++) {
            String key = A05(c8145i4);
            if (A02[5].length() == 3) {
                throw new RuntimeException();
            }
            String[] strArr = A02;
            strArr[1] = "s6CWgTXMjjwS89lYbS7BwJEShue9hkZ";
            strArr[3] = "FaY1";
            int count = A00(c8145i4);
            map.put(key, A03(c8145i4, count));
        }
        return map;
    }

    public static HashMap<String, Object> A09(C8145I4 c8145i4) {
        HashMap<String, Object> map = new HashMap<>();
        while (true) {
            String strA05 = A05(c8145i4);
            int iA00 = A00(c8145i4);
            if (iA00 == 9) {
                return map;
            }
            map.put(strA05, A03(c8145i4, iA00));
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC7803CB
    public final void A0B(C8145I4 c8145i4, long j3) throws C7670A0 {
        if (A00(c8145i4) == 2) {
            if (!A04(8, 10, 73).equals(A05(c8145i4)) || A00(c8145i4) != 8) {
                return;
            }
            Map<String, Object> metadata = A08(c8145i4);
            String name = A04(0, 8, 122);
            if (metadata.containsKey(name)) {
                double durationSeconds = ((Double) metadata.get(name)).doubleValue();
                if (durationSeconds > 0.0d) {
                    this.A00 = (long) (1000000.0d * durationSeconds);
                    return;
                }
                return;
            }
            return;
        }
        throw new C7670A0();
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC7803CB
    public final boolean A0C(C8145I4 c8145i4) {
        return true;
    }

    public final long A0D() {
        return this.A00;
    }
}
