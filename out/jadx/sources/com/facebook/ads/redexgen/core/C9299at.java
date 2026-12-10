package com.facebook.ads.redexgen.core;

import android.content.Context;
import android.graphics.PointF;
import android.os.Parcelable;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.androidx.support.p193v7.widget.LinearLayoutManager$SavedState;
import com.facebook.ads.internal.util.parcelable.WrappedParcelable;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.at */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9299at extends AbstractC73644o implements InterfaceC737650 {
    public static byte[] A0F;
    public static String[] A0G = {"ZTDwmEtle1avZIcEXO6Ngzge8j05pfT9", "s1YfUPq4amp3sGXTr0KOnMWCCCkrB2x5", "RLSriKm", "hA4l3MFFurEjuKvfb479JjwTp2cnC09n", "5GFF521rSn4TdhEStccPhauxYrt7NMVp", "XQN2s9DMc1xKucEpv2CitIAcNHBR8E7y", "8ubGCSX", "EFysGv6XChRnXfWxG2n7d2ksHTdYT6om"};
    public int A00;
    public int A01;
    public int A02;
    public LinearLayoutManager$SavedState A03;
    public AbstractC73484Y A04;
    public boolean A05;
    public int A06;
    public C73444T A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public final C73424R A0D;
    public final C73434S A0E;

    public static String A0T(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0F, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 91);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0V() {
        A0F = new byte[]{Ascii.f52492US, Ascii.CAN, 0, Ascii.ETB, Ascii.SUB, Ascii.f52492US, Ascii.DC2, 86, Ascii.f52481EM, 4, Ascii.f52492US, 19, Ascii.CAN, 2, Ascii.ETB, 2, Ascii.f52492US, Ascii.f52481EM, Ascii.CAN, 76};
    }

    static {
        A0V();
    }

    public C9299at(Context context) {
        this(context, 1, false);
    }

    public C9299at(Context context, int i3, boolean z2) {
        this.A0A = false;
        this.A05 = false;
        this.A0C = false;
        this.A0B = true;
        this.A01 = -1;
        this.A02 = Integer.MIN_VALUE;
        this.A03 = null;
        this.A0D = new C73424R(this);
        this.A0E = new C73434S();
        this.A06 = 2;
        A2A(i3);
        A0h(z2);
        A1R(true);
    }

    private final int A04(int i3, C73724w c73724w, C737953 c737953) {
        if (A0W() == 0 || i3 == 0) {
            return 0;
        }
        this.A07.A0B = true;
        A29();
        int absDy = i3 > 0 ? 1 : -1;
        int consumed = Math.abs(i3);
        A0Y(absDy, consumed, true, c737953);
        int i4 = this.A07.A07;
        int layoutDirection = A08(c73724w, this.A07, c737953, false);
        int i5 = i4 + layoutDirection;
        if (i5 < 0) {
            return 0;
        }
        int absDy2 = consumed > i5 ? absDy * i5 : i3;
        int layoutDirection2 = -absDy2;
        this.A04.A0J(layoutDirection2);
        this.A07.A04 = absDy2;
        return absDy2;
    }

    private int A05(int i3, C73724w c73724w, C737953 c737953, boolean z2) {
        int fixOffset;
        int gap = this.A04.A07() - i3;
        if (gap > 0) {
            int i4 = -A04(-gap, c73724w, c737953);
            int i5 = i3 + i4;
            if (z2 && (fixOffset = this.A04.A07() - i5) > 0) {
                this.A04.A0J(fixOffset);
                return fixOffset + i4;
            }
            return i4;
        }
        return 0;
    }

    private int A06(int i3, C73724w c73724w, C737953 c737953, boolean z2) {
        int iA0A;
        int gap = i3 - this.A04.A0A();
        if (gap > 0) {
            int i4 = -A04(gap, c73724w, c737953);
            int i5 = i3 + i4;
            if (z2 && (iA0A = i5 - this.A04.A0A()) > 0) {
                this.A04.A0J(-iA0A);
                return i4 - iA0A;
            }
            return i4;
        }
        return 0;
    }

    private final int A08(C73724w c73724w, C73444T c73444t, C737953 c737953, boolean z2) {
        int i3 = c73444t.A00;
        int start = c73444t.A07;
        if (start != Integer.MIN_VALUE) {
            int start2 = c73444t.A00;
            if (start2 < 0) {
                int i4 = c73444t.A07;
                int start3 = c73444t.A00;
                c73444t.A07 = i4 + start3;
            }
            A0e(c73724w, c73444t);
        }
        int i5 = c73444t.A00;
        int start4 = c73444t.A02;
        int i6 = i5 + start4;
        C73434S c73434s = this.A0E;
        while (true) {
            if ((!c73444t.A09 && i6 <= 0) || !c73444t.A05(c737953)) {
                break;
            }
            c73434s.A00();
            A2D(c73724w, c737953, c73444t, c73434s);
            if (!c73434s.A01) {
                int i7 = c73444t.A06;
                int remainingSpace = c73434s.A00;
                int start5 = c73444t.A05;
                c73444t.A06 = i7 + (remainingSpace * start5);
                if (!c73434s.A03 || this.A07.A08 != null || !c737953.A07()) {
                    int remainingSpace2 = c73444t.A00;
                    int start6 = c73434s.A00;
                    c73444t.A00 = remainingSpace2 - start6;
                    int start7 = c73434s.A00;
                    i6 -= start7;
                }
                int start8 = c73444t.A07;
                if (start8 != Integer.MIN_VALUE) {
                    int remainingSpace3 = c73444t.A07;
                    int start9 = c73434s.A00;
                    c73444t.A07 = remainingSpace3 + start9;
                    int start10 = c73444t.A00;
                    if (start10 < 0) {
                        int remainingSpace4 = c73444t.A07;
                        int start11 = c73444t.A00;
                        c73444t.A07 = remainingSpace4 + start11;
                    }
                    A0e(c73724w, c73444t);
                }
                if (z2 && c73434s.A02) {
                    break;
                }
            } else {
                break;
            }
        }
        int start12 = c73444t.A00;
        return i3 - start12;
    }

    private int A09(C737953 c737953) {
        if (A0W() == 0) {
            return 0;
        }
        A29();
        return AbstractC738357.A00(c737953, this.A04, A0R(!this.A0B, true), A0Q(!this.A0B, true), this, this.A0B);
    }

    private int A0A(C737953 c737953) {
        if (A0W() != 0) {
            A29();
            return AbstractC738357.A02(c737953, this.A04, A0R(!this.A0B, true), A0Q(!this.A0B, true), this, this.A0B, this.A05);
        }
        if (A0G[3].charAt(25) != '2') {
            throw new RuntimeException();
        }
        A0G[1] = "J9JFedtgHh7lzsKv2wGVe5URJzbGPRgH";
        return 0;
    }

    private int A0B(C737953 c737953) {
        if (A0W() == 0) {
            return 0;
        }
        A29();
        return AbstractC738357.A01(c737953, this.A04, A0R(!this.A0B, true), A0Q(!this.A0B, true), this, this.A0B);
    }

    private final int A0C(C737953 c737953) {
        if (c737953.A06()) {
            return this.A04.A0B();
        }
        return 0;
    }

    private View A0D() {
        return A0H(0, A0W());
    }

    private View A0E() {
        return A0H(A0W() - 1, -1);
    }

    private View A0F() {
        return A0t(this.A05 ? 0 : A0W() - 1);
    }

    private View A0G() {
        return A0t(this.A05 ? A0W() - 1 : 0);
    }

    private final View A0H(int i3, int i4) {
        int next;
        int acceptableBoundsFlag;
        int preferredBoundsFlag;
        A29();
        if (i4 > i3) {
            next = 1;
        } else {
            next = i4 < i3 ? -1 : 0;
        }
        if (next == 0) {
            return A0t(i3);
        }
        int preferredBoundsFlag2 = this.A04.A0F(A0t(i3));
        int next2 = this.A04.A0A();
        if (preferredBoundsFlag2 < next2) {
            acceptableBoundsFlag = 16644;
            preferredBoundsFlag = 16388;
        } else {
            acceptableBoundsFlag = 4161;
            preferredBoundsFlag = 4097;
        }
        int next3 = this.A00;
        if (next3 == 0) {
            return super.A04.A00(i3, i4, acceptableBoundsFlag, preferredBoundsFlag);
        }
        return super.A05.A00(i3, i4, acceptableBoundsFlag, preferredBoundsFlag);
    }

    private final View A0J(int i3, int i4, boolean z2, boolean z3) {
        int i5;
        A29();
        int i6 = 0;
        if (z2) {
            i5 = 24579;
        } else {
            i5 = 320;
        }
        if (z3) {
            i6 = 320;
        }
        int i7 = this.A00;
        int acceptableBoundsFlag = A0G[5].charAt(29);
        if (acceptableBoundsFlag != 69) {
            throw new RuntimeException();
        }
        A0G[5] = "CO2lCdhiUyNnJNyVLVKK7uQ85cne8EHP";
        if (i7 == 0) {
            return super.A04.A00(i3, i4, i5, i6);
        }
        return super.A05.A00(i3, i4, i5, i6);
    }

    private View A0K(C73724w c73724w, C737953 c737953) {
        return A28(c73724w, c737953, 0, A0W(), c737953.A03());
    }

    private View A0L(C73724w c73724w, C737953 c737953) {
        return A28(c73724w, c737953, A0W() - 1, -1, c737953.A03());
    }

    private View A0M(C73724w c73724w, C737953 c737953) {
        return this.A05 ? A0D() : A0E();
    }

    private View A0N(C73724w c73724w, C737953 c737953) {
        return this.A05 ? A0E() : A0D();
    }

    private View A0O(C73724w c73724w, C737953 c737953) {
        return this.A05 ? A0K(c73724w, c737953) : A0L(c73724w, c737953);
    }

    private View A0P(C73724w c73724w, C737953 c737953) {
        return this.A05 ? A0L(c73724w, c737953) : A0K(c73724w, c737953);
    }

    private View A0Q(boolean z2, boolean z3) {
        if (this.A05) {
            return A0J(0, A0W(), z2, z3);
        }
        return A0J(A0W() - 1, -1, z2, z3);
    }

    private View A0R(boolean z2, boolean z3) {
        if (this.A05) {
            return A0J(A0W() - 1, -1, z2, z3);
        }
        return A0J(0, A0W(), z2, z3);
    }

    private final C73444T A0S() {
        return new C73444T();
    }

    private void A0U() {
        if (this.A00 == 1 || !A2F()) {
            this.A05 = this.A0A;
        } else {
            this.A05 = !this.A0A;
        }
    }

    private void A0W(int i3, int i4) {
        this.A07.A00 = this.A04.A07() - i4;
        this.A07.A03 = this.A05 ? -1 : 1;
        this.A07.A01 = i3;
        this.A07.A05 = 1;
        this.A07.A06 = i4;
        this.A07.A07 = Integer.MIN_VALUE;
    }

    private void A0X(int i3, int i4) {
        this.A07.A00 = i4 - this.A04.A0A();
        this.A07.A01 = i3;
        this.A07.A03 = this.A05 ? 1 : -1;
        this.A07.A05 = -1;
        this.A07.A06 = i4;
        this.A07.A07 = Integer.MIN_VALUE;
    }

    private void A0Y(int i3, int i4, boolean z2, C737953 c737953) {
        int iA0A;
        this.A07.A09 = A0i();
        this.A07.A02 = A0C(c737953);
        this.A07.A05 = i3;
        int i5 = -1;
        if (i3 == 1) {
            this.A07.A02 += this.A04.A08();
            View viewA0F = A0F();
            C73444T c73444t = this.A07;
            if (!this.A05) {
                i5 = 1;
            }
            c73444t.A03 = i5;
            this.A07.A01 = A0p(viewA0F) + this.A07.A03;
            this.A07.A06 = this.A04.A0C(viewA0F);
            iA0A = this.A04.A0C(viewA0F) - this.A04.A07();
        } else {
            View viewA0G = A0G();
            this.A07.A02 += this.A04.A0A();
            this.A07.A03 = this.A05 ? 1 : -1;
            this.A07.A01 = A0p(viewA0G) + this.A07.A03;
            this.A07.A06 = this.A04.A0F(viewA0G);
            iA0A = (-this.A04.A0F(viewA0G)) + this.A04.A0A();
        }
        this.A07.A00 = i4;
        if (z2) {
            C73444T c73444t2 = this.A07;
            int scrollingOffset = c73444t2.A00;
            c73444t2.A00 = scrollingOffset - iA0A;
        }
        this.A07.A07 = iA0A;
    }

    private void A0Z(C73424R c73424r) {
        A0W(c73424r.A01, c73424r.A00);
    }

    private void A0a(C73424R c73424r) {
        A0X(c73424r.A01, c73424r.A00);
    }

    private void A0b(C73724w c73724w, int i3) {
        int iA0W = A0W();
        if (i3 < 0) {
            return;
        }
        int iA06 = this.A04.A06() - i3;
        boolean z2 = this.A05;
        int limit = A0G[3].charAt(25);
        if (limit != 50) {
            throw new RuntimeException();
        }
        A0G[1] = "5eQap7viEGWOuRbzagNYDGjkAWEMIhVp";
        if (z2) {
            for (int i4 = 0; i4 < iA0W; i4++) {
                View viewA0t = A0t(i4);
                int childCount = this.A04.A0F(viewA0t);
                if (childCount >= iA06) {
                    int childCount2 = this.A04.A0H(viewA0t);
                    if (childCount2 >= iA06) {
                    }
                }
                int limit2 = A0G[4].length();
                if (limit2 != 13) {
                    String[] strArr = A0G;
                    strArr[6] = "EiwXPaP";
                    strArr[2] = "4OvxlWI";
                    A0d(c73724w, 0, i4);
                    return;
                }
                A0d(c73724w, 0, i4);
                return;
            }
            return;
        }
        for (int i5 = iA0W - 1; i5 >= 0; i5--) {
            View viewA0t2 = A0t(i5);
            int childCount3 = this.A04.A0F(viewA0t2);
            if (childCount3 >= iA06) {
                int childCount4 = this.A04.A0H(viewA0t2);
                if (childCount4 >= iA06) {
                }
            }
            int childCount5 = iA0W - 1;
            A0d(c73724w, childCount5, i5);
            return;
        }
    }

    private void A0c(C73724w c73724w, int i3) {
        if (i3 < 0) {
            return;
        }
        int iA0W = A0W();
        if (this.A05) {
            for (int i4 = iA0W - 1; i4 >= 0; i4--) {
                View viewA0t = A0t(i4);
                AbstractC73484Y abstractC73484Y = this.A04;
                int childCount = A0G[5].charAt(29);
                if (childCount != 69) {
                    throw new RuntimeException();
                }
                A0G[3] = "CCkneFsBnjHsOQTiipl2DNgji2H70UcR";
                int limit = abstractC73484Y.A0C(viewA0t);
                if (limit <= i3) {
                    int limit2 = this.A04.A0G(viewA0t);
                    if (limit2 <= i3) {
                    }
                }
                int limit3 = iA0W - 1;
                A0d(c73724w, limit3, i4);
                return;
            }
            return;
        }
        for (int i5 = 0; i5 < iA0W; i5++) {
            View viewA0t2 = A0t(i5);
            int limit4 = this.A04.A0C(viewA0t2);
            if (limit4 <= i3) {
                int limit5 = this.A04.A0G(viewA0t2);
                if (limit5 <= i3) {
                }
            }
            A0d(c73724w, 0, i5);
            return;
        }
    }

    private void A0d(C73724w c73724w, int i3, int i4) {
        if (i3 == i4) {
            return;
        }
        if (i4 > i3) {
            for (int i5 = i4 - 1; i5 >= i3; i5--) {
                A14(i5, c73724w);
            }
            return;
        }
        while (i3 > i4) {
            A14(i3, c73724w);
            i3--;
        }
    }

    private void A0e(C73724w c73724w, C73444T c73444t) {
        if (!c73444t.A0B || c73444t.A09) {
            return;
        }
        if (c73444t.A05 == -1) {
            A0b(c73724w, c73444t.A07);
        } else {
            A0c(c73724w, c73444t.A07);
        }
    }

    private void A0f(C73724w c73724w, C737953 c737953, int scrapExtraEnd, int scrapExtraEnd2) {
        if (!c737953.A08() || A0W() == 0 || c737953.A07() || !A22()) {
            return;
        }
        int iA0D = 0;
        int scrapExtraStart = 0;
        List<AbstractC738256> listA0J = c73724w.A0J();
        int i3 = listA0J.size();
        int iA0p = A0p(A0t(0));
        for (int scrapSize = 0; scrapSize < i3; scrapSize++) {
            AbstractC738256 abstractC738256 = listA0J.get(scrapSize);
            if (!abstractC738256.A0a()) {
                int direction = 1;
                if ((abstractC738256.A0I() < iA0p) != this.A05) {
                    direction = -1;
                }
                if (direction == -1) {
                    iA0D += this.A04.A0D(abstractC738256.A0H);
                } else {
                    scrapExtraStart += this.A04.A0D(abstractC738256.A0H);
                }
            }
        }
        this.A07.A08 = listA0J;
        if (iA0D > 0) {
            A0X(A0p(A0G()), scrapExtraEnd);
            this.A07.A02 = iA0D;
            this.A07.A00 = 0;
            this.A07.A04();
            A08(c73724w, this.A07, c737953, false);
        }
        if (scrapExtraStart > 0) {
            A0W(A0p(A0F()), scrapExtraEnd2);
            this.A07.A02 = scrapExtraStart;
            this.A07.A00 = 0;
            this.A07.A04();
            A08(c73724w, this.A07, c737953, false);
        }
        this.A07.A08 = null;
    }

    private void A0g(C73724w c73724w, C737953 c737953, C73424R c73424r) {
        if (A0k(c737953, c73424r) || A0j(c73724w, c737953, c73424r)) {
            return;
        }
        c73424r.A02();
        c73424r.A01 = this.A0C ? c737953.A03() - 1 : 0;
    }

    private final void A0h(boolean z2) {
        A1y(null);
        if (z2 == this.A0A) {
            return;
        }
        this.A0A = z2;
        A0y();
    }

    private final boolean A0i() {
        return this.A04.A09() == 0 && this.A04.A06() == 0;
    }

    private boolean A0j(C73724w c73724w, C737953 c737953, C73424R c73424r) {
        View viewA0P;
        int iA0A;
        if (A0W() == 0) {
            return false;
        }
        View viewA0s = A0s();
        if (viewA0s != null && c73424r.A06(viewA0s, c737953)) {
            c73424r.A05(viewA0s);
            return true;
        }
        if (this.A08 != this.A0C) {
            return false;
        }
        if (c73424r.A02) {
            viewA0P = A0O(c73724w, c737953);
        } else {
            viewA0P = A0P(c73724w, c737953);
        }
        if (viewA0P == null) {
            return false;
        }
        c73424r.A04(viewA0P);
        if (!c737953.A07() && A22()) {
            if (this.A04.A0F(viewA0P) >= this.A04.A07() || this.A04.A0C(viewA0P) < this.A04.A0A()) {
                if (c73424r.A02) {
                    iA0A = this.A04.A07();
                } else {
                    iA0A = this.A04.A0A();
                }
                c73424r.A00 = iA0A;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b2, code lost:
    
        if ((r7 - r6) < 0) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b4, code lost:
    
        r10.A00 = r8.A04.A0A();
        r10.A02 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00be, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00c7, code lost:
    
        if ((r7 - r6) < 0) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ca, code lost:
    
        r1 = r8.A04.A07() - r8.A04.A0C(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00d7, code lost:
    
        if (r1 >= 0) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00d9, code lost:
    
        r10.A00 = r8.A04.A07();
        r10.A02 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00e3, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00e6, code lost:
    
        if (r10.A02 == false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00e8, code lost:
    
        r1 = r8.A04.A0C(r5);
        r1 = r1 + r8.A04.A05();
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00f5, code lost:
    
        r10.A00 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00f8, code lost:
    
        r1 = r8.A04.A0F(r5);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0k(C737953 c737953, C73424R c73424r) {
        if (c737953.A07() || this.A01 == -1) {
            return false;
        }
        int i3 = this.A01;
        if (A0G[7].charAt(1) != 'F') {
            throw new RuntimeException();
        }
        A0G[7] = "TFIDoufW7PPC7ZEj7Y5tPHllsDSURNN1";
        if (i3 < 0 || this.A01 >= c737953.A03()) {
            this.A01 = -1;
            this.A02 = Integer.MIN_VALUE;
            return false;
        }
        c73424r.A01 = this.A01;
        if (this.A03 != null && this.A03.A01()) {
            c73424r.A02 = this.A03.A02;
            if (c73424r.A02) {
                c73424r.A00 = this.A04.A07() - this.A03.A00;
            } else {
                c73424r.A00 = this.A04.A0A() + this.A03.A00;
            }
            return true;
        }
        if (this.A02 == Integer.MIN_VALUE) {
            View viewA1m = A1m(this.A01);
            if (viewA1m != null) {
                if (this.A04.A0D(viewA1m) > this.A04.A0B()) {
                    c73424r.A02();
                    return true;
                }
                int iA0F = this.A04.A0F(viewA1m);
                int iA0A = this.A04.A0A();
                if (A0G[7].charAt(1) != 'F') {
                    A0G[1] = "BfWLqmz6tLXTBl9sOf8GvQUpsUyqil7O";
                } else {
                    A0G[3] = "F1yYn32nqotC7GL2fjmWFlYeH2UBHhCV";
                }
            } else {
                if (A0W() > 0) {
                    View child = A0t(0);
                    c73424r.A02 = (this.A01 < A0p(child)) == this.A05;
                }
                c73424r.A02();
            }
            return true;
        }
        boolean z2 = this.A05;
        if (A0G[5].charAt(29) != 'E') {
            throw new RuntimeException();
        }
        A0G[7] = "6FIelR57229tmCeHfVqBadRckpOvBeMr";
        c73424r.A02 = z2;
        if (this.A05) {
            c73424r.A00 = this.A04.A07() - this.A02;
        } else {
            c73424r.A00 = this.A04.A0A() + this.A02;
        }
        return true;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC73644o
    public int A1d(int i3, C73724w c73724w, C737953 c737953) {
        if (this.A00 == 1) {
            return 0;
        }
        return A04(i3, c73724w, c737953);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC73644o
    public int A1e(int i3, C73724w c73724w, C737953 c737953) {
        if (this.A00 == 0) {
            return 0;
        }
        return A04(i3, c73724w, c737953);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC73644o
    public final int A1f(C737953 c737953) {
        return A09(c737953);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC73644o
    public final int A1g(C737953 c737953) {
        return A0A(c737953);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC73644o
    public final int A1h(C737953 c737953) {
        return A0B(c737953);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC73644o
    public final int A1i(C737953 c737953) {
        return A09(c737953);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC73644o
    public final int A1j(C737953 c737953) {
        return A0A(c737953);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC73644o
    public final int A1k(C737953 c737953) {
        return A0B(c737953);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC73644o
    public final Parcelable A1l() {
        if (this.A03 != null) {
            return new WrappedParcelable(new LinearLayoutManager$SavedState(this.A03));
        }
        LinearLayoutManager$SavedState linearLayoutManager$SavedState = new LinearLayoutManager$SavedState();
        if (A0W() > 0) {
            A29();
            boolean didLayoutFromEnd = this.A08 ^ this.A05;
            linearLayoutManager$SavedState.A02 = didLayoutFromEnd;
            if (didLayoutFromEnd) {
                View refChild = A0F();
                linearLayoutManager$SavedState.A00 = this.A04.A07() - this.A04.A0C(refChild);
                linearLayoutManager$SavedState.A01 = A0p(refChild);
            } else {
                View viewA0G = A0G();
                linearLayoutManager$SavedState.A01 = A0p(viewA0G);
                linearLayoutManager$SavedState.A00 = this.A04.A0F(viewA0G) - this.A04.A0A();
            }
        } else {
            linearLayoutManager$SavedState.A00();
        }
        return new WrappedParcelable(linearLayoutManager$SavedState);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC73644o
    public final View A1m(int i3) {
        int firstChild = A0W();
        if (firstChild == 0) {
            return null;
        }
        int childCount = i3 - A0p(A0t(0));
        if (childCount >= 0 && childCount < firstChild) {
            View viewA0t = A0t(childCount);
            if (A0p(viewA0t) == i3) {
                return viewA0t;
            }
        }
        return super.A1m(i3);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC73644o
    public View A1n(View view, int i3, C73724w c73724w, C737953 c737953) {
        int maxScroll;
        View nextFocus;
        View viewA0F;
        A0U();
        if (A0W() == 0 || (maxScroll = A27(i3)) == Integer.MIN_VALUE) {
            return null;
        }
        A29();
        A29();
        int layoutDir = this.A04.A0B();
        A0Y(maxScroll, (int) (layoutDir * 0.33333334f), false, c737953);
        this.A07.A07 = Integer.MIN_VALUE;
        this.A07.A0B = false;
        A08(c73724w, this.A07, c737953, true);
        if (maxScroll == -1) {
            nextFocus = A0N(c73724w, c737953);
        } else {
            nextFocus = A0M(c73724w, c737953);
        }
        if (maxScroll == -1) {
            viewA0F = A0G();
        } else {
            viewA0F = A0F();
        }
        if (viewA0F.hasFocusable()) {
            if (nextFocus == null) {
                return null;
            }
            return viewA0F;
        }
        return nextFocus;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC73644o
    public C73654p A1o() {
        return new C73654p(-2, -2);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC73644o
    public void A1p(int i3) {
        this.A01 = i3;
        this.A02 = Integer.MIN_VALUE;
        if (this.A03 != null) {
            this.A03.A00();
        }
        A0y();
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC73644o
    public final void A1q(int i3, int i4, C737953 c737953, InterfaceC73624m interfaceC73624m) {
        if (this.A00 != 0) {
            i3 = i4;
        }
        int delta = A0W();
        if (delta == 0 || i3 == 0) {
            return;
        }
        A29();
        int i5 = i3 > 0 ? 1 : -1;
        int delta2 = Math.abs(i3);
        A0Y(i5, delta2, true, c737953);
        A2E(c737953, this.A07, interfaceC73624m);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC73644o
    public final void A1r(int i3, InterfaceC73624m interfaceC73624m) {
        boolean z2;
        int direction;
        if (this.A03 != null && this.A03.A01()) {
            z2 = this.A03.A02;
            direction = this.A03.A01;
        } else {
            A0U();
            z2 = this.A05;
            if (this.A01 == -1) {
                direction = z2 ? i3 - 1 : 0;
            } else {
                direction = this.A01;
            }
        }
        int anchorPos = z2 ? -1 : 1;
        for (int i4 = 0; i4 < this.A06 && direction >= 0 && direction < i3; i4++) {
            interfaceC73624m.A3o(direction, 0);
            direction += anchorPos;
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC73644o
    public final void A1s(Parcelable parcelable) {
        ClassLoader classLoader;
        if (!(parcelable instanceof WrappedParcelable) || (classLoader = getClass().getClassLoader()) == null) {
            return;
        }
        Parcelable state = ((WrappedParcelable) parcelable).unwrap(classLoader);
        if (state instanceof LinearLayoutManager$SavedState) {
            this.A03 = (LinearLayoutManager$SavedState) state;
            A0y();
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC73644o
    public final void A1t(AccessibilityEvent accessibilityEvent) {
        super.A1t(accessibilityEvent);
        if (A0W() > 0) {
            accessibilityEvent.setFromIndex(A24());
            if (A0G[1].charAt(13) == 'I') {
                throw new RuntimeException();
            }
            String[] strArr = A0G;
            strArr[6] = "JM0e54P";
            strArr[2] = "62qYDCA";
            accessibilityEvent.setToIndex(A25());
        }
    }

    /* JADX WARN: Code duplicated, block: B:86:0x0242  */
    @Override // com.facebook.ads.redexgen.core.AbstractC73644o
    public void A1u(C73724w c73724w, C737953 c737953) {
        int startOffset;
        int fixOffset;
        int extraForStart;
        View viewA1m;
        int fixOffset2;
        int extraForStart2 = -1;
        if ((this.A03 != null || this.A01 != -1) && c737953.A03() == 0) {
            A1I(c73724w);
            return;
        }
        if (this.A03 != null && this.A03.A01()) {
            this.A01 = this.A03.A01;
        }
        A29();
        C73444T c73444t = this.A07;
        if (A0G[4].length() == 13) {
            throw new RuntimeException();
        }
        String[] strArr = A0G;
        strArr[6] = "TEU8GGg";
        strArr[2] = "lg12FnG";
        c73444t.A0B = false;
        A0U();
        View viewA0s = A0s();
        if (!this.A0D.A03 || this.A01 != -1 || this.A03 != null) {
            this.A0D.A03();
            this.A0D.A02 = this.A05 ^ this.A0C;
            A0g(c73724w, c737953, this.A0D);
            this.A0D.A03 = true;
        } else if (viewA0s != null) {
            int startOffset2 = this.A04.A0F(viewA0s);
            int lastElement = this.A04.A07();
            if (A0G[0].charAt(9) != '8') {
                A0G[1] = "cu8BBcv0k6hBgzqZsr0VN3sfifuVMQ62";
                if (startOffset2 < lastElement) {
                    if (this.A04.A0C(viewA0s) <= this.A04.A0A()) {
                    }
                }
            } else if (startOffset2 < lastElement) {
                if (this.A04.A0C(viewA0s) <= this.A04.A0A()) {
                }
            }
            this.A0D.A05(viewA0s);
        }
        int lastElement2 = A0C(c737953);
        if (this.A07.A04 >= 0) {
            startOffset = 0;
        } else {
            startOffset = lastElement2;
            lastElement2 = 0;
        }
        int current = startOffset + this.A04.A0A();
        int startOffset3 = lastElement2 + this.A04.A08();
        if (c737953.A07() && this.A01 != -1 && this.A02 != Integer.MIN_VALUE && (viewA1m = A1m(this.A01)) != null) {
            if (this.A05) {
                fixOffset2 = (this.A04.A07() - this.A04.A0C(viewA1m)) - this.A02;
            } else {
                fixOffset2 = this.A02 - (this.A04.A0F(viewA1m) - this.A04.A0A());
            }
            if (fixOffset2 > 0) {
                current += fixOffset2;
            } else {
                startOffset3 -= fixOffset2;
            }
        }
        if (this.A0D.A02) {
            if (this.A05) {
                extraForStart2 = 1;
            }
        } else if (!this.A05) {
            extraForStart2 = 1;
        }
        A2C(c73724w, c737953, this.A0D, extraForStart2);
        A1H(c73724w);
        this.A07.A09 = A0i();
        this.A07.A0A = c737953.A07();
        if (this.A0D.A02) {
            A0a(this.A0D);
            this.A07.A02 = current;
            A08(c73724w, this.A07, c737953, false);
            extraForStart = this.A07.A06;
            int extraForEnd = this.A07.A01;
            if (this.A07.A00 > 0) {
                C73444T c73444t2 = this.A07;
                if (A0G[7].charAt(1) != 'F') {
                    String[] strArr2 = A0G;
                    strArr2[6] = "MJWLhmn";
                    strArr2[2] = "Xdeja1C";
                    startOffset3 += c73444t2.A00;
                } else {
                    A0G[3] = "HkWuM96xU0ciNRE25G4cwktgC29lbS6I";
                    startOffset3 += c73444t2.A00;
                }
            }
            A0Z(this.A0D);
            this.A07.A02 = startOffset3;
            this.A07.A01 += this.A07.A03;
            A08(c73724w, this.A07, c737953, false);
            fixOffset = this.A07.A06;
            if (this.A07.A00 > 0) {
                int i3 = this.A07.A00;
                A0X(extraForEnd, extraForStart);
                this.A07.A02 = i3;
                A08(c73724w, this.A07, c737953, false);
                extraForStart = this.A07.A06;
            }
        } else {
            A0Z(this.A0D);
            this.A07.A02 = startOffset3;
            A08(c73724w, this.A07, c737953, false);
            fixOffset = this.A07.A06;
            int extraForEnd2 = this.A07.A01;
            if (this.A07.A00 > 0) {
                current += this.A07.A00;
            }
            A0a(this.A0D);
            this.A07.A02 = current;
            this.A07.A01 += this.A07.A03;
            A08(c73724w, this.A07, c737953, false);
            extraForStart = this.A07.A06;
            if (this.A07.A00 > 0) {
                int i4 = this.A07.A00;
                A0W(extraForEnd2, fixOffset);
                this.A07.A02 = i4;
                A08(c73724w, this.A07, c737953, false);
                fixOffset = this.A07.A06;
            }
        }
        if (A0W() > 0) {
            if (this.A05 ^ this.A0C) {
                int iA05 = A05(fixOffset, c73724w, c737953, true);
                int extraForStart3 = extraForStart + iA05;
                int fixOffset3 = fixOffset + iA05;
                int iA06 = A06(extraForStart3, c73724w, c737953, false);
                extraForStart = extraForStart3 + iA06;
                fixOffset = fixOffset3 + iA06;
            } else {
                int iA07 = A06(extraForStart, c73724w, c737953, true);
                int extraForStart4 = extraForStart + iA07;
                int fixOffset4 = fixOffset + iA07;
                int iA08 = A05(fixOffset4, c73724w, c737953, false);
                extraForStart = extraForStart4 + iA08;
                fixOffset = fixOffset4 + iA08;
            }
        }
        A0f(c73724w, c737953, extraForStart, fixOffset);
        if (!c737953.A07()) {
            this.A04.A0I();
        } else {
            this.A0D.A03();
        }
        this.A08 = this.A0C;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC73644o
    public void A1v(C737953 c737953) {
        super.A1v(c737953);
        this.A03 = null;
        this.A01 = -1;
        this.A02 = Integer.MIN_VALUE;
        this.A0D.A03();
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC73644o
    public final void A1w(C7980FL c7980fl, C73724w c73724w) {
        super.A1w(c7980fl, c73724w);
        if (this.A09) {
            A1I(c73724w);
            c73724w.A0P();
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC73644o
    public void A1x(C7980FL c7980fl, C737953 c737953, int i3) {
        C9298as linearSmoothScroller = new C9298as(c7980fl.getContext());
        linearSmoothScroller.A0A(i3);
        A1L(linearSmoothScroller);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC73644o
    public final void A1y(String str) {
        if (this.A03 == null) {
            super.A1y(str);
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC73644o
    public final boolean A1z() {
        return (A0Y() == 1073741824 || A0i() == 1073741824 || !A1S()) ? false : true;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC73644o
    public final boolean A20() {
        return this.A00 == 0;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC73644o
    public final boolean A21() {
        return this.A00 == 1;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC73644o
    public boolean A22() {
        return this.A03 == null && this.A08 == this.A0C;
    }

    public final int A23() {
        View child = A0J(0, A0W(), true, false);
        if (child == null) {
            return -1;
        }
        return A0p(child);
    }

    public final int A24() {
        View child = A0J(0, A0W(), false, true);
        if (child == null) {
            return -1;
        }
        return A0p(child);
    }

    public final int A25() {
        View child = A0J(A0W() - 1, -1, false, true);
        if (child == null) {
            return -1;
        }
        return A0p(child);
    }

    public final int A26() {
        return this.A00;
    }

    public final int A27(int i3) {
        switch (i3) {
            case 1:
                if (this.A00 == 1) {
                    return -1;
                }
                boolean zA2F = A2F();
                if (A0G[4].length() != 13) {
                    A0G[7] = "JFBGAdvw0W46p1IiHd184rfjlhxsbjRk";
                    return zA2F ? 1 : -1;
                }
                break;
            case 2:
                return (this.A00 != 1 && A2F()) ? -1 : 1;
            case 17:
                if (this.A00 == 0) {
                    return -1;
                }
                return Integer.MIN_VALUE;
            case 33:
                if (this.A00 == 1) {
                    return -1;
                }
                return Integer.MIN_VALUE;
            case 66:
                int i4 = this.A00;
                String[] strArr = A0G;
                if (strArr[6].length() == strArr[2].length()) {
                    A0G[0] = "A4gNOGqmCbgTlyYHXDAs3UqrHjABAhAn";
                    return i4 == 0 ? 1 : Integer.MIN_VALUE;
                }
                break;
            case TsExtractor.TS_STREAM_TYPE_HDMV_DTS /* 130 */:
                return this.A00 == 1 ? 1 : Integer.MIN_VALUE;
            default:
                return Integer.MIN_VALUE;
        }
        throw new RuntimeException();
    }

    public View A28(C73724w c73724w, C737953 c737953, int i3, int i4, int i5) {
        A29();
        View view = null;
        View view2 = null;
        int iA0A = this.A04.A0A();
        int boundsEnd = this.A04.A07();
        int boundsStart = i4 > i3 ? 1 : -1;
        while (i3 != i4) {
            View outOfBoundsMatch = A0t(i3);
            int iA0p = A0p(outOfBoundsMatch);
            if (iA0p >= 0 && iA0p < i5) {
                if (((C73654p) outOfBoundsMatch.getLayoutParams()).A02()) {
                    if (view == null) {
                        view = outOfBoundsMatch;
                    }
                } else if (this.A04.A0F(outOfBoundsMatch) >= boundsEnd || this.A04.A0C(outOfBoundsMatch) < iA0A) {
                    if (view2 == null) {
                        view2 = outOfBoundsMatch;
                    }
                } else {
                    return outOfBoundsMatch;
                }
            }
            i3 += boundsStart;
        }
        return view2 != null ? view2 : view;
    }

    public final void A29() {
        if (this.A07 == null) {
            C73444T c73444tA0S = A0S();
            if (A0G[3].charAt(25) != '2') {
                throw new RuntimeException();
            }
            A0G[7] = "6FRvOBuqOIFmnj4QgnBJgNDOjl7oudHL";
            this.A07 = c73444tA0S;
        }
        if (this.A04 == null) {
            this.A04 = AbstractC73484Y.A02(this, this.A00);
        }
    }

    public final void A2A(int i3) {
        if (i3 == 0 || i3 == 1) {
            A1y(null);
            if (i3 == this.A00) {
                return;
            }
            this.A00 = i3;
            this.A04 = null;
            A0y();
            return;
        }
        throw new IllegalArgumentException(A0T(0, 20, 45) + i3);
    }

    public final void A2B(int i3, int i4) {
        this.A01 = i3;
        this.A02 = i4;
        if (this.A03 != null) {
            this.A03.A00();
        }
        A0y();
    }

    public void A2C(C73724w c73724w, C737953 c737953, C73424R c73424r, int i3) {
    }

    public void A2D(C73724w c73724w, C737953 c737953, C73444T c73444t, C73434S c73434s) {
        int iA0g;
        int right;
        int iA0e;
        int iA0E;
        View viewA03 = c73444t.A03(c73724w);
        if (viewA03 == null) {
            c73434s.A01 = true;
            return;
        }
        C73654p c73654p = (C73654p) viewA03.getLayoutParams();
        if (c73444t.A08 == null) {
            if (this.A05 == (c73444t.A05 == -1)) {
                A17(viewA03);
            } else {
                A19(viewA03, 0);
            }
        } else {
            boolean z2 = this.A05;
            int bottom = c73444t.A05;
            if (z2 == (bottom == -1)) {
                A16(viewA03);
            } else {
                A18(viewA03, 0);
            }
        }
        A1A(viewA03, 0, 0);
        c73434s.A00 = this.A04.A0D(viewA03);
        if (this.A00 == 1) {
            if (A2F()) {
                iA0E = A0h() - A0f();
                iA0e = iA0E - this.A04.A0E(viewA03);
            } else {
                iA0e = A0e();
                iA0E = this.A04.A0E(viewA03) + iA0e;
            }
            if (c73444t.A05 == -1) {
                right = c73444t.A06;
                iA0g = c73444t.A06 - c73434s.A00;
            } else {
                iA0g = c73444t.A06;
                right = c73444t.A06 + c73434s.A00;
            }
        } else {
            iA0g = A0g();
            right = this.A04.A0E(viewA03) + iA0g;
            int bottom2 = c73444t.A05;
            if (bottom2 == -1) {
                iA0E = c73444t.A06;
                int i3 = c73444t.A06;
                int bottom3 = c73434s.A00;
                iA0e = i3 - bottom3;
            } else {
                iA0e = c73444t.A06;
                int i4 = c73444t.A06;
                int bottom4 = c73434s.A00;
                iA0E = i4 + bottom4;
            }
        }
        A1B(viewA03, iA0e, iA0g, iA0E, right);
        if (c73654p.A02() || c73654p.A01()) {
            c73434s.A03 = true;
        }
        c73434s.A02 = viewA03.hasFocusable();
    }

    public void A2E(C737953 c737953, C73444T c73444t, InterfaceC73624m interfaceC73624m) {
        int i3 = c73444t.A01;
        if (i3 >= 0) {
            int pos = c737953.A03();
            if (i3 < pos) {
                int pos2 = c73444t.A07;
                interfaceC73624m.A3o(i3, Math.max(0, pos2));
            }
        }
    }

    public final boolean A2F() {
        return A0a() == 1;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC737650
    public final PointF A4k(int i3) {
        if (A0W() == 0) {
            return null;
        }
        boolean z2 = i3 < A0p(A0t(0));
        boolean z3 = this.A05;
        int firstChildPos = A0G[4].length();
        if (firstChildPos == 13) {
            throw new RuntimeException();
        }
        A0G[7] = "FFnbbIQmxzlcCB5QJgqtb02Njm6aLfkX";
        int i4 = z2 != z3 ? -1 : 1;
        int direction = this.A00;
        if (direction == 0) {
            return new PointF(i4, 0.0f);
        }
        return new PointF(0.0f, i4);
    }
}
