package com.facebook.ads.redexgen.core;

import android.util.SparseArray;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.YA */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9131YA implements InterfaceC7870DG {
    public static byte[] A02;
    public static String[] A03 = {"cIjxyHfF4Na70tICip7PjClMAECqLvv0", "9aUAN45Mq7beaYYSufaRXM2isnlLIkV", "GuAir45aTTB50QXIHWfmC0qQ4cZq0cFY", "OsaiShoZ91YGkIKMbq6YsdhM0xqeQg5", "wBv9up3nepL5Ac8Xs16wGAkzLLltYgux", "zowfRFb8Dia0VESuGHm8djXuo2UZUy6k", "uBL8Vc0B5ju99YZh9bBxt9eVlbaSb0DY", "BNCmp3pud8dxM9Up6jxNWO9qhbdYLcuY"};
    public final int A00;
    public final List<Format> A01;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private C7866DC A00(C7869DF c7869df) {
        String strA01;
        int i3;
        if (A03(32)) {
            return new C7866DC(this.A01);
        }
        C8145I4 c8145i4 = new C8145I4(c7869df.A03);
        List<Format> arrayList = this.A01;
        while (true) {
            int iA04 = c8145i4.A04();
            if (A03[4].charAt(8) != 'e') {
                throw new RuntimeException();
            }
            A03[4] = "YsEgYg82e8potbHC6n5ts5MsX7rqhB3Q";
            if (iA04 <= 0) {
                return new C7866DC(arrayList);
            }
            int iA0E = c8145i4.A0E();
            int iA06 = c8145i4.A06() + c8145i4.A0E();
            if (iA0E == 134) {
                arrayList = new ArrayList<>();
                int iA0E2 = c8145i4.A0E() & 31;
                for (int i4 = 0; i4 < iA0E2; i4++) {
                    String strA0S = c8145i4.A0S(3);
                    int iA0E3 = c8145i4.A0E();
                    if ((iA0E3 & 128) != 0) {
                        strA01 = A01(19, 19, 62);
                        i3 = iA0E3 & 63;
                    } else {
                        strA01 = A01(0, 19, 79);
                        i3 = 1;
                    }
                    arrayList.add(Format.A08(null, strA01, null, -1, 0, strA0S, i3, null));
                    c8145i4.A0Z(2);
                }
            }
            c8145i4.A0Y(iA06);
        }
    }

    public static String A01(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 88);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{118, 103, 103, 123, 126, 116, 118, 99, 126, 120, 121, 56, 116, 114, 118, 58, 33, 39, 47, 7, Ascii.SYN, Ascii.SYN, 10, Ascii.f52489SI, 5, 7, Ascii.DC2, Ascii.f52489SI, 9, 8, 73, 5, 3, 7, 75, 81, 86, 94};
    }

    static {
        A02();
    }

    public C9131YA() {
        this(0);
    }

    public C9131YA(int i3) {
        this(i3, Collections.emptyList());
    }

    public C9131YA(int i3, List<Format> list) {
        this.A00 = i3;
        if (!A03(32) && list.isEmpty()) {
            list = Collections.singletonList(Format.A00(null, A01(0, 19, 79), 0, null));
        }
        this.A01 = list;
    }

    private boolean A03(int i3) {
        return (this.A00 & i3) != 0;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7870DG
    public final SparseArray<InterfaceC7872DI> A4z() {
        return new SparseArray<>();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7870DG
    public final InterfaceC7872DI A55(int i3, C7869DF c7869df) {
        switch (i3) {
            case 2:
                return new C9122Y1(new C9128Y7());
            case 3:
            case 4:
                return new C9122Y1(new C9123Y2(c7869df.A01));
            case 15:
                if (A03(2)) {
                    return null;
                }
                return new C9122Y1(new C9132YB(false, c7869df.A01));
            case 17:
                if (A03(2)) {
                    return null;
                }
                return new C9122Y1(new C9124Y3(c7869df.A01));
            case 21:
                return new C9122Y1(new C9125Y4());
            case 27:
                if (A03(4)) {
                    return null;
                }
                return new C9122Y1(new C9127Y6(A00(c7869df), A03(1), A03(8)));
            case 36:
                return new C9122Y1(new C9126Y5(A00(c7869df)));
            case TsExtractor.TS_STREAM_TYPE_DVBSUBS /* 89 */:
                return new C9122Y1(new C9129Y8(c7869df.A02));
            case TsExtractor.TS_STREAM_TYPE_AC3 /* 129 */:
            case TsExtractor.TS_STREAM_TYPE_E_AC3 /* 135 */:
                return new C9122Y1(new C9135YE(c7869df.A01));
            case TsExtractor.TS_STREAM_TYPE_HDMV_DTS /* 130 */:
            case TsExtractor.TS_STREAM_TYPE_DTS /* 138 */:
                return new C9122Y1(new C9130Y9(c7869df.A01));
            case TsExtractor.TS_STREAM_TYPE_SPLICE_INFO /* 134 */:
                if (A03(16)) {
                    return null;
                }
                return new C9119Xy(new C9118Xx());
            default:
                return null;
        }
    }
}
