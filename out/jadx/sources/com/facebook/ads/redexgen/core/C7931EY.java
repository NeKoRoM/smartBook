package com.facebook.ads.redexgen.core;

import android.util.Log;
import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.EY */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7931EY implements InterfaceC9157Ya {
    public static byte[] A05;
    public static String[] A06 = {"Xr6CfYARiXWi1tHF5rKzHnV8sizRHMyX", "wJO", "vhv6fx1WvUjVUT42a865NPYV6nOkfSqv", "ykO1A1PT3jL3Q8zq7D2WaGEX54xmjF9S", "j", "GNQC5jQwe2bl4DeUZLcdaEx2Qf8zZlwn", "pCroGV0GNScuUwFSTYQpDpdwc2fRC0On", "UPhRQNGhO5dHFWFW9SQSP3jiGA6NTJBd"};
    public final int A00;
    public final long A01;
    public final long A02;
    public final long A03;
    public final long[] A04;

    public static String A02(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 44);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A05 = new byte[]{84, 88, 9, Ascii.CAN, Ascii.f52492US, Ascii.SYN, 113, 53, 48, 37, 48, 113, 34, 56, 43, 52, 113, 60, 56, 34, 60, 48, 37, 50, 57, 107, 113, 52, 5, 2, Ascii.f52493VT, Utf8.REPLACEMENT_BYTE, 9, 9, 7, 9, Ascii.f52488RS};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 18 out of bounds for length 17
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // com.facebook.ads.redexgen.core.InterfaceC7798C6
    public final C7797C5 A8H(long j3) {
        double d3;
        if (!A9h()) {
            return new C7797C5(new C7799C7(0L, this.A02 + ((long) this.A00)));
        }
        long jA0E = AbstractC8161IK.A0E(j3, 0L, this.A03);
        double d4 = (jA0E * 100.0d) / this.A03;
        if (d4 <= 0.0d) {
            d3 = 0.0d;
        } else if (d4 >= 100.0d) {
            d3 = 256.0d;
        } else {
            int i3 = (int) d4;
            double d5 = this.A04[i3];
            d3 = (((i3 == 99 ? 256.0d : this.A04[i3 + 1]) - d5) * (d4 - ((double) i3))) + d5;
        }
        return new C7797C5(new C7799C7(jA0E, this.A02 + AbstractC8161IK.A0E(Math.round((d3 / 256.0d) * this.A01), this.A00, this.A01 - 1)));
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 15 out of bounds for length 15
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.restartVar(DebugInfoParser.java:193)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:141)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // com.facebook.ads.redexgen.core.InterfaceC9157Ya
    public final long A8W(long j3) {
        long j4 = j3 - this.A02;
        if (!A9h() || j4 <= this.A00) {
            return 0L;
        }
        double d3 = (j4 * 256.0d) / this.A01;
        int iA0B = AbstractC8161IK.A0B(this.A04, (long) d3, true, true);
        long jA00 = A00(iA0B);
        long j5 = this.A04[iA0B];
        long jA01 = A00(iA0B + 1);
        long j6 = iA0B == 99 ? 256L : this.A04[iA0B + 1];
        return Math.round((jA01 - jA00) * (j5 == j6 ? 0.0d : (d3 - j5) / (j6 - j5))) + jA00;
    }

    static {
        A03();
    }

    public C7931EY(long j3, int i3, long j4) {
        this(j3, i3, j4, -1L, null);
    }

    public C7931EY(long j3, int i3, long j4, long j5, long[] jArr) {
        this.A02 = j3;
        this.A00 = i3;
        this.A03 = j4;
        this.A01 = j5;
        this.A04 = jArr;
    }

    private long A00(int i3) {
        return (this.A03 * ((long) i3)) / 100;
    }

    public static C7931EY A01(long durationUs, long dataSize, C7795C3 c7795c3, C8145I4 c8145i4) {
        int iA0H;
        int i3 = c7795c3.A04;
        int i4 = c7795c3.A03;
        int iA08 = c8145i4.A08();
        if ((iA08 & 1) != 1 || (iA0H = c8145i4.A0H()) == 0) {
            return null;
        }
        long jA0F = AbstractC8161IK.A0F(iA0H, ((long) i3) * 1000000, i4);
        int i5 = iA08 & 6;
        if (A06[4].length() == 20) {
            throw new RuntimeException();
        }
        A06[4] = "W327rNxAr1Lp0kX";
        if (i5 != 6) {
            return new C7931EY(dataSize, c7795c3.A02, jA0F);
        }
        long jA0H = c8145i4.A0H();
        long[] jArr = new long[100];
        for (int i6 = 0; i6 < 100; i6++) {
            long jA0E = c8145i4.A0E();
            String[] strArr = A06;
            String str = strArr[6];
            String str2 = strArr[2];
            int iCharAt = str.charAt(6);
            int i7 = str2.charAt(6);
            if (iCharAt == i7) {
                throw new RuntimeException();
            }
            A06[7] = "SFqGi8tygZ59FROXyWZkbYPPfUMGUQ5V";
            jArr[i6] = jA0E;
        }
        if (durationUs != -1 && durationUs != dataSize + jA0H) {
            Log.w(A02(27, 10, 64), A02(2, 25, 125) + durationUs + A02(0, 2, 84) + (dataSize + jA0H));
        }
        return new C7931EY(dataSize, c7795c3.A02, jA0F, jA0H, jArr);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7798C6
    public final long A7F() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7798C6
    public final boolean A9h() {
        return this.A04 != null;
    }
}
