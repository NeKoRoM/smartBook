package com.facebook.ads.redexgen.core;

import android.os.Handler;
import android.os.Looper;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.InterfaceC13347c3;
import java.util.Arrays;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.65 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C744365 {
    public static byte[] A07;
    public static String[] A08 = {"AnF1hfDBxlCdLbiDFLPUuTr8rEIYbsCs", "DcTEZsyKQaFycdRSUI2qHgy2Whp5epDQ", "oumPRRvCFD06iOY6OIziseOiJT3r0Y1F", "T68w1lZpg2aHhxWtuqshCv95QbfqOWN4", "NXTzrqYb1pzocIC4FPaomVlkuxRd4v50", "22ngLnp9x9FhYwfhJQ2wIkSm", "Bx3CPZoq94eNKBlojUhsqxvx", "nU7JTpeEhpBFqPr5yRkbJ9HjbOYUZCS7"};
    public final Handler A00;
    public final InterfaceC744264 A01;
    public final C74786f A02;
    public final String A03;
    public final String A04;
    public final JSONObject A05;
    public final boolean A06;

    public static String A03(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 61);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A07 = new byte[]{Ascii.f52490SO, 32, 32, Ascii.DC2, 33, 32, -85, -82, -79, -86, -37, -33, -45, -39, -41, -61, -74, -79, -78, -68};
    }

    static {
        A07();
    }

    public C744365(C74786f c74786f, JSONObject jSONObject, String str, String str2, boolean z2, InterfaceC744264 interfaceC744264) {
        this.A02 = c74786f;
        this.A05 = jSONObject;
        this.A03 = str;
        this.A04 = str2;
        this.A06 = z2 && A0A(this.A05);
        this.A01 = interfaceC744264;
        this.A00 = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A09(boolean z2, C744163 c744163) {
        String strA03 = A03(6, 4, 8);
        String strA04 = A03(15, 5, 16);
        String strA05 = A03(10, 5, 53);
        if (z2) {
            if (strA05.equals(c744163.A02)) {
                this.A02.A0c(new C74766d(c744163.A03, -1, -1, this.A04, this.A03));
                return;
            } else if (strA04.equals(c744163.A02)) {
                this.A02.A0Z(new C74746b(c744163.A03, this.A04, this.A03));
                return;
            } else {
                if (!strA03.equals(c744163.A02)) {
                    return;
                }
                this.A02.A0Y(new C74746b(c744163.A03, this.A04, this.A03));
                return;
            }
        }
        boolean zEquals = strA05.equals(c744163.A02);
        String[] strArr = A08;
        if (strArr[0].charAt(19) == strArr[7].charAt(19)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A08;
        strArr2[1] = "flwbx6LrQCqeci7k9ke6latQGKdtr0Wf";
        strArr2[4] = "KvRVuDaSTwPscix8AFjTqHYTdR1zRqiC";
        if (zEquals) {
            this.A02.A0b(new C74766d(c744163.A03, -1, -1, this.A04, this.A03));
        } else if (strA04.equals(c744163.A02)) {
            this.A02.A0a(new C74746b(c744163.A03, this.A04, this.A03));
        } else {
            if (!strA03.equals(c744163.A02)) {
                return;
            }
            this.A02.A0X(new C74746b(c744163.A03, this.A04, this.A03));
        }
    }

    public static boolean A0A(JSONObject jSONObject) {
        return jSONObject != null && jSONObject.has(A03(0, 6, InterfaceC13347c3.d.b.f99519j));
    }

    public final void A0B() {
        if (!this.A06) {
            this.A01.ABC();
        }
        ExecutorC8390M8.A06.execute(new C9255aA(this));
    }
}
