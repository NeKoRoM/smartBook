package com.facebook.ads.redexgen.core;

import android.util.Pair;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9z */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C76699z {
    public static String[] A0C = {"SD", "YErhAKhoPoHO5JcEqCBGFqT2VStp1TyC", "4nv8DO5j3lb6Mdbyys8fgVzZqlsTdLry", "qjEmQJ3wIXjwZ0GHyvyvCADunUAuqpjO", "GXkzr7370MakhENzuenfkB0eq9kFXv2R", "1aejgQpeBJQ", "itEEkzdbLzIQ5uhNoBodYKCVqRWw6l67", "d1pp0oBGZIx5DTsWzGpHk31c0cFELqne"};
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public C76679x A04;
    public C76679x A05;
    public C76679x A06;
    public AbstractC7692AM A07;
    public Object A08;
    public boolean A09;
    public final C7690AK A0A = new C7690AK();
    public final C7691AL A0B = new C7691AL();

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 22 out of bounds for length 22
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private C76689y A02(int i3, long j3, long j4) {
        C7952Et c7952Et = new C7952Et(i3, j4);
        this.A07.A09(c7952Et.A02, this.A0A);
        int iA04 = this.A0A.A04(j3);
        long jA09 = iA04 == -1 ? Long.MIN_VALUE : this.A0A.A09(iA04);
        boolean zA0A = A0A(c7952Et, jA09);
        return new C76689y(c7952Et, j3, jA09, C16907C.TIME_UNSET, jA09 == Long.MIN_VALUE ? this.A0A.A07() : jA09, zA0A, A0B(c7952Et, zA0A));
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 19 out of bounds for length 18
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private C76689y A03(C76679x c76679x, long j3) {
        long jLongValue;
        C76689y c76689y = c76679x.A02;
        if (c76689y.A06) {
            int iA03 = this.A07.A03(c76689y.A04.A02, this.A0A, this.A0B, this.A01, this.A09);
            if (iA03 == -1) {
                return null;
            }
            int i3 = this.A07.A0A(iA03, this.A0A, true).A00;
            Object obj = this.A0A.A03;
            long j4 = c76689y.A04.A03;
            if (this.A07.A0B(i3, this.A0B).A00 == iA03) {
                Pair<Integer, Long> pairA08 = this.A07.A08(this.A0B, this.A0A, i3, C16907C.TIME_UNSET, Math.max(0L, (c76679x.A07() + c76689y.A01) - j3));
                if (pairA08 == null) {
                    String[] strArr = A0C;
                    if (strArr[2].charAt(19) != strArr[4].charAt(19)) {
                        throw new RuntimeException();
                    }
                    A0C[5] = "RfWnK2Yyhbj";
                    return null;
                }
                iA03 = ((Integer) pairA08.first).intValue();
                jLongValue = ((Long) pairA08.second).longValue();
                if (c76679x.A01 == null || !c76679x.A01.A09.equals(obj)) {
                    j4 = this.A02;
                    this.A02 = j4 + 1;
                } else {
                    j4 = c76679x.A01.A02.A04.A03;
                }
                String[] strArr2 = A0C;
                if (strArr2[7].charAt(25) == strArr2[6].charAt(25)) {
                    throw new RuntimeException();
                }
                A0C[0] = "9O";
            } else {
                jLongValue = 0;
            }
            return A06(A07(iA03, jLongValue, j4), jLongValue, jLongValue);
        }
        C7952Et c7952Et = c76689y.A04;
        this.A07.A09(c7952Et.A02, this.A0A);
        if (c7952Et.A01()) {
            int i4 = c7952Et.A00;
            int iA01 = this.A0A.A01(i4);
            if (iA01 != -1) {
                int iA04 = this.A0A.A03(i4, c7952Et.A01);
                if (iA04 >= iA01) {
                    return A02(c7952Et.A02, c76689y.A00, c7952Et.A03);
                }
                if (this.A0A.A0E(i4, iA04)) {
                    return A01(c7952Et.A02, i4, iA04, c76689y.A00, c7952Et.A03);
                }
                return null;
            }
            String[] strArr3 = A0C;
            if (strArr3[2].charAt(19) != strArr3[4].charAt(19)) {
                return null;
            }
            String[] strArr4 = A0C;
            strArr4[7] = "7zgqZ6WWzHmmqPblEioaJN2bcKHGrBAI";
            strArr4[6] = "Cs5FGi3SA7t6W0gmOhYnK70NiHLGkBqx";
            return null;
        }
        if (c76689y.A02 != Long.MIN_VALUE) {
            int iA05 = this.A0A.A05(c76689y.A02);
            if (iA05 == -1) {
                return A02(c7952Et.A02, c76689y.A02, c7952Et.A03);
            }
            int iA02 = this.A0A.A02(iA05);
            if (this.A0A.A0E(iA05, iA02)) {
                return A01(c7952Et.A02, iA05, iA02, c76689y.A02, c7952Et.A03);
            }
            return null;
        }
        int iA00 = this.A0A.A00();
        String[] strArr5 = A0C;
        if (strArr5[3].charAt(8) != strArr5[1].charAt(8)) {
            A0C[0] = "wj";
            if (iA00 == 0) {
                return null;
            }
        } else if (iA00 == 0) {
            return null;
        }
        int i5 = iA00 - 1;
        C7690AK c7690ak = this.A0A;
        if (A0C[0].length() != 2) {
            throw new RuntimeException();
        }
        String[] strArr6 = A0C;
        strArr6[3] = "VmafS5x0USKT3bX56Sh5G7yfuCiR0ECp";
        strArr6[1] = "jdmLnQmjPF3iio1UvFs2J48PpGnAnjtG";
        if (c7690ak.A09(i5) != Long.MIN_VALUE || this.A0A.A0D(i5)) {
            return null;
        }
        int iA06 = this.A0A.A02(i5);
        if (!this.A0A.A0E(i5, iA06)) {
            return null;
        }
        return A01(c7952Et.A02, i5, iA06, this.A0A.A07(), c7952Et.A03);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 20 out of bounds for length 19
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private C76689y A04(C76689y c76689y, C7952Et c7952Et) {
        long jA07;
        long j3 = c76689y.A03;
        long j4 = c76689y.A02;
        boolean zA0A = A0A(c7952Et, j4);
        boolean zA0B = A0B(c7952Et, zA0A);
        this.A07.A09(c7952Et.A02, this.A0A);
        if (c7952Et.A01()) {
            jA07 = this.A0A.A0A(c7952Et.A00, c7952Et.A01);
        } else {
            jA07 = j4 == Long.MIN_VALUE ? this.A0A.A07() : j4;
        }
        return new C76689y(c7952Et, j3, j4, c76689y.A00, jA07, zA0A, zA0B);
    }

    private long A00(int i3) {
        Object obj = this.A07.A0A(i3, this.A0A, true).A03;
        int holderWindowIndex = this.A0A.A00;
        Object periodUid = this.A08;
        if (periodUid != null) {
            AbstractC7692AM abstractC7692AM = this.A07;
            Object periodUid2 = this.A08;
            int oldFrontPeriodIndex = abstractC7692AM.A04(periodUid2);
            if (oldFrontPeriodIndex != -1 && this.A07.A09(oldFrontPeriodIndex, this.A0A).A00 == holderWindowIndex) {
                return this.A03;
            }
        }
        for (C76679x c76679xA0E = A0E(); c76679xA0E != null; c76679xA0E = c76679xA0E.A01) {
            Object periodUid3 = c76679xA0E.A09;
            if (periodUid3.equals(obj)) {
                return c76679xA0E.A02.A04.A03;
            }
        }
        for (C76679x c76679xA0E2 = A0E(); c76679xA0E2 != null; c76679xA0E2 = c76679xA0E2.A01) {
            AbstractC7692AM abstractC7692AM2 = this.A07;
            Object periodUid4 = c76679xA0E2.A09;
            int iA04 = abstractC7692AM2.A04(periodUid4);
            if (iA04 != -1 && this.A07.A09(iA04, this.A0A).A00 == holderWindowIndex) {
                return c76679xA0E2.A02.A04.A03;
            }
        }
        long j3 = this.A02;
        long j4 = 1 + j3;
        String[] strArr = A0C;
        String str = strArr[3];
        String str2 = strArr[1];
        int windowIndex = str.charAt(8);
        if (windowIndex == str2.charAt(8)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0C;
        strArr2[2] = "2Y54STJJyMHaXaS5RPefAOPYISy1E85Y";
        strArr2[4] = "6EgyLqFQ36hKoQjXu3lfzUAUfA5pLivv";
        this.A02 = j4;
        return j3;
    }

    private C76689y A01(int i3, int i4, int i5, long j3, long j4) {
        long jA06;
        C7952Et c7952Et = new C7952Et(i3, i4, i5, j4);
        boolean zA0A = A0A(c7952Et, Long.MIN_VALUE);
        boolean zA0B = A0B(c7952Et, zA0A);
        long jA0A = this.A07.A09(c7952Et.A02, this.A0A).A0A(c7952Et.A00, c7952Et.A01);
        if (i5 == this.A0A.A02(i4)) {
            C7690AK c7690ak = this.A0A;
            if (A0C[5].length() != 11) {
                throw new RuntimeException();
            }
            String[] strArr = A0C;
            strArr[7] = "IhCnEfnszwyWWR41sH3i20r6eCOdziXa";
            strArr[6] = "l3K1PshDhrbGMMnMidrkvh7uV3bNc5yZ";
            jA06 = c7690ak.A06();
        } else {
            jA06 = 0;
        }
        return new C76689y(c7952Et, jA06, Long.MIN_VALUE, j3, jA0A, zA0A, zA0B);
    }

    private C76689y A05(C7671A1 c7671a1) {
        return A06(c7671a1.A04, c7671a1.A01, c7671a1.A02);
    }

    private C76689y A06(C7952Et c7952Et, long j3, long j4) {
        this.A07.A09(c7952Et.A02, this.A0A);
        if (c7952Et.A01()) {
            if (this.A0A.A0E(c7952Et.A00, c7952Et.A01)) {
                return A01(c7952Et.A02, c7952Et.A00, c7952Et.A01, j3, c7952Et.A03);
            }
            String[] strArr = A0C;
            if (strArr[7].charAt(25) == strArr[6].charAt(25)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0C;
            strArr2[2] = "AzfkTkyDGbg2im4f3QyfDnjEgxrRqpBB";
            strArr2[4] = "KpnticVnfLOfZpXrv5gfFtiDgljdRFm8";
            return null;
        }
        return A02(c7952Et.A02, j4, c7952Et.A03);
    }

    private C7952Et A07(int i3, long j3, long j4) {
        this.A07.A09(i3, this.A0A);
        int iA05 = this.A0A.A05(j3);
        if (iA05 == -1) {
            return new C7952Et(i3, j4);
        }
        return new C7952Et(i3, iA05, this.A0A.A02(iA05), j4);
    }

    private boolean A08() {
        C76679x c76679xA0E = A0E();
        if (c76679xA0E == null) {
            return true;
        }
        while (true) {
            int iA03 = this.A07.A03(c76679xA0E.A02.A04.A02, this.A0A, this.A0B, this.A01, this.A09);
            while (lastValidPeriodHolder != null && !c76679xA0E.A02.A06) {
                c76679xA0E = c76679xA0E.A01;
            }
            if (iA03 == -1) {
                break;
            }
            C76679x lastValidPeriodHolder = c76679xA0E.A01;
            if (lastValidPeriodHolder == null) {
                break;
            }
            C76679x lastValidPeriodHolder2 = c76679xA0E.A01;
            if (lastValidPeriodHolder2.A02.A04.A02 != iA03) {
                break;
            }
            c76679xA0E = c76679xA0E.A01;
        }
        boolean readingPeriodRemoved = A0S(c76679xA0E);
        c76679xA0E.A02 = A04(c76679xA0E.A02, c76679xA0E.A02.A04);
        return (readingPeriodRemoved && A0P()) ? false : true;
    }

    private boolean A09(C76679x c76679x, C76689y c76689y) {
        C76689y c76689y2 = c76679x.A02;
        return c76689y2.A03 == c76689y.A03 && c76689y2.A02 == c76689y.A02 && c76689y2.A04.equals(c76689y.A04);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x006e  */
    private boolean A0A(C7952Et c7952Et, long j3) {
        int adGroupCount;
        int adGroupCount2 = this.A07.A09(c7952Et.A02, this.A0A).A00();
        if (adGroupCount2 == 0) {
            return true;
        }
        int i3 = adGroupCount2 - 1;
        boolean zA01 = c7952Et.A01();
        long jA09 = this.A0A.A09(i3);
        if (A0C[5].length() != 11) {
            throw new RuntimeException();
        }
        String[] strArr = A0C;
        strArr[2] = "Hc3aCU8VvQ7fMwIReaFfVUkP2Qt6QnfB";
        strArr[4] = "AI0v3pGWOJlJlSG7sCXfeKphukfOjim0";
        if (jA09 != Long.MIN_VALUE) {
            return !zA01 && j3 == Long.MIN_VALUE;
        }
        int postrollAdCount = this.A0A.A01(i3);
        if (postrollAdCount == -1) {
            return false;
        }
        if (zA01) {
            int i4 = c7952Et.A00;
            if (A0C[5].length() != 11) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0C;
            strArr2[2] = "QtVqnRQedw8mZcoThXsfzsvUlAmleI46";
            strArr2[4] = "4SM7fHGVCS5a0RahBL1f2ORniSun8Kda";
            if (i4 == i3 && c7952Et.A01 == postrollAdCount - 1) {
                adGroupCount = 1;
            } else {
                adGroupCount = 0;
            }
        } else {
            adGroupCount = 0;
        }
        if (adGroupCount == 0) {
            return !zA01 && this.A0A.A02(i3) == postrollAdCount;
        }
        return true;
    }

    private boolean A0B(C7952Et c7952Et, boolean z2) {
        return !this.A07.A0B(this.A07.A09(c7952Et.A02, this.A0A).A00, this.A0B).A08 && this.A07.A0F(c7952Et.A02, this.A0A, this.A0B, this.A01, this.A09) && z2;
    }

    public final C76679x A0C() {
        if (this.A05 != null) {
            if (this.A05 == this.A06) {
                this.A06 = this.A05.A01;
            }
            this.A05.A0D();
            this.A00--;
            int i3 = this.A00;
            if (A0C[0].length() != 2) {
                throw new RuntimeException();
            }
            String[] strArr = A0C;
            strArr[2] = "fHZ2t8GiDHbFn4NJmwYfIeU3TMjbrGb5";
            strArr[4] = "gVIXRXuUbCo6Jg17uj0fHWePWtEZtbid";
            if (i3 == 0) {
                this.A04 = null;
                this.A08 = this.A05.A09;
                this.A03 = this.A05.A02.A04.A03;
            }
            this.A05 = this.A05.A01;
        } else {
            this.A05 = this.A04;
            this.A06 = this.A04;
        }
        C76679x c76679x = this.A05;
        String[] strArr2 = A0C;
        if (strArr2[3].charAt(8) == strArr2[1].charAt(8)) {
            return c76679x;
        }
        String[] strArr3 = A0C;
        strArr3[7] = "Ws6vUc5hx67maGB8HH1cEpAr34Q1TMnp";
        strArr3[6] = "cQMmMd0UHrRlmvgDuZLAY44xPtqD6N6M";
        return c76679x;
    }

    public final C76679x A0D() {
        AbstractC8120Hf.A04((this.A06 == null || this.A06.A01 == null) ? false : true);
        this.A06 = this.A06.A01;
        return this.A06;
    }

    public final C76679x A0E() {
        return A0P() ? this.A05 : this.A04;
    }

    public final C76679x A0F() {
        return this.A04;
    }

    public final C76679x A0G() {
        return this.A05;
    }

    public final C76679x A0H() {
        return this.A06;
    }

    public final C76689y A0I(long j3, C7671A1 c7671a1) {
        if (this.A04 == null) {
            return A05(c7671a1);
        }
        return A03(this.A04, j3);
    }

    public final C76689y A0J(C76689y c76689y, int i3) {
        return A04(c76689y, c76689y.A04.A00(i3));
    }

    public final InterfaceC9092XU A0K(InterfaceC7685AF[] interfaceC7685AFArr, AbstractC8067Go abstractC8067Go, InterfaceC8070Gr interfaceC8070Gr, InterfaceC7954Ev interfaceC7954Ev, Object obj, C76689y c76689y) {
        long jA07;
        if (this.A04 != null) {
            jA07 = this.A04.A07() + this.A04.A02.A01;
        } else {
            jA07 = c76689y.A03;
        }
        C76679x c76679x = new C76679x(interfaceC7685AFArr, jA07, abstractC8067Go, interfaceC8070Gr, interfaceC7954Ev, obj, c76689y);
        if (this.A04 != null) {
            AbstractC8120Hf.A04(A0P());
            this.A04.A01 = c76679x;
        }
        this.A08 = null;
        this.A04 = c76679x;
        this.A00++;
        String[] strArr = A0C;
        if (strArr[7].charAt(25) == strArr[6].charAt(25)) {
            throw new RuntimeException();
        }
        A0C[0] = "lD";
        return c76679x.A08;
    }

    public final C7952Et A0L(int i3, long j3) {
        return A07(i3, j3, A00(i3));
    }

    public final void A0M(long j3) {
        if (this.A04 != null) {
            this.A04.A0G(j3);
        }
    }

    public final void A0N(AbstractC7692AM abstractC7692AM) {
        this.A07 = abstractC7692AM;
    }

    public final void A0O(boolean z2) {
        C76679x c76679xA0E = A0E();
        if (c76679xA0E != null) {
            this.A08 = z2 ? c76679xA0E.A09 : null;
            this.A03 = c76679xA0E.A02.A04.A03;
            c76679xA0E.A0D();
            A0S(c76679xA0E);
        } else if (!z2) {
            this.A08 = null;
        }
        this.A05 = null;
        this.A04 = null;
        this.A06 = null;
        this.A00 = 0;
    }

    public final boolean A0P() {
        return this.A05 != null;
    }

    public final boolean A0Q() {
        return this.A04 == null || (!this.A04.A02.A05 && this.A04.A0H() && this.A04.A02.A01 != C16907C.TIME_UNSET && this.A00 < 100);
    }

    public final boolean A0R(int i3) {
        this.A01 = i3;
        return A08();
    }

    public final boolean A0S(C76679x c76679x) {
        AbstractC8120Hf.A04(c76679x != null);
        boolean z2 = false;
        this.A04 = c76679x;
        while (c76679x.A01 != null) {
            c76679x = c76679x.A01;
            if (c76679x == this.A06) {
                this.A06 = this.A05;
                z2 = true;
            }
            c76679x.A0D();
            this.A00--;
        }
        this.A04.A01 = null;
        return z2;
    }

    public final boolean A0T(InterfaceC9092XU interfaceC9092XU) {
        return this.A04 != null && this.A04.A08 == interfaceC9092XU;
    }

    public final boolean A0U(C7952Et c7952Et, long j3) {
        int iA03 = c7952Et.A02;
        C76679x c76679x = null;
        for (C76679x c76679xA0E = A0E(); c76679xA0E != null; c76679xA0E = c76679xA0E.A01) {
            if (c76679x == null) {
                c76679xA0E.A02 = A0J(c76679xA0E.A02, iA03);
            } else {
                if (iA03 == -1 || !c76679xA0E.A09.equals(this.A07.A0A(iA03, this.A0A, true).A03)) {
                    return true ^ A0S(c76679x);
                }
                C76689y c76689yA03 = A03(c76679x, j3);
                if (A0C[5].length() != 11) {
                    throw new RuntimeException();
                }
                String[] strArr = A0C;
                strArr[2] = "815hHLFNQOCwx2WJokef24TLOsZ1d1uP";
                strArr[4] = "NoWRN646BC2VXV8taBUfsEmBKdMT4cIO";
                if (c76689yA03 == null) {
                    return true ^ A0S(c76679x);
                }
                c76679xA0E.A02 = A0J(c76679xA0E.A02, iA03);
                if (!A09(c76679xA0E, c76689yA03)) {
                    return true ^ A0S(c76679x);
                }
            }
            if (c76679xA0E.A02.A06) {
                iA03 = this.A07.A03(iA03, this.A0A, this.A0B, this.A01, this.A09);
            }
            c76679x = c76679xA0E;
            if (A0C[5].length() != 11) {
                throw new RuntimeException();
            }
            A0C[0] = "i7";
        }
        return true;
    }

    public final boolean A0V(boolean z2) {
        this.A09 = z2;
        return A08();
    }
}
