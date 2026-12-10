package com.facebook.ads.redexgen.core;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.facebook.ads.internal.view.FullScreenAdToolbar;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Tm */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8863Tm extends FrameLayout implements InterfaceC8410MS {
    public static byte[] A0L;
    public static String[] A0M = {"2u2dP7fJh3RTJE0f5j", "V84xfC9vRBWBw28ag3Wa", "AJ9OWsf0IOCB9JkMwpi03POlIdxFWB0O", "t4KHUJW6pNylT", "agpCzVGtSfjd9ImL9ArnGOWeGltiI7KT", "yQxi0n265GvpKMbNVeZVKXQg4YYx4N", "9gQlnw56", "rIoCFSW2UJYE3I7OlTOsSCWVSaoSra"};
    public static final RelativeLayout.LayoutParams A0N;
    public int A00;
    public int A01;
    public int A02;
    public C8526OK A03;
    public AbstractC8883U6 A04;
    public C8668Qc A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public final C9377cB A0A;
    public final InterfaceC74085W A0B;
    public final C74786f A0C;
    public final C9237Zs A0D;
    public final InterfaceC8208J7 A0E;
    public final C8216JF A0F;
    public final ViewOnSystemUiVisibilityChangeListenerC8372Lq A0G;
    public final InterfaceC8409MR A0H;
    public final FullScreenAdToolbar A0I;
    public final InterfaceC8453N9 A0J;
    public final ArrayList<C8633Q3> A0K;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private AbstractC8883U6 A08(boolean z2, int i3) {
        C8865To c8865To = new C8865To(this, i3);
        AbstractC9379cD abstractC9379cDA1N = this.A0A.A1N(this.A00);
        boolean z3 = this.A0A.A1V() && this.A00 > 0;
        C9377cB c9377cB = this.A0A;
        String[] strArr = A0M;
        if (strArr[0].length() == strArr[1].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0M;
        strArr2[5] = "3gdOFv01Kz0ZnyucWuUEmXxf6IoafQ";
        strArr2[7] = "fC48jcODpmlfGlCBCMGbrb6lg5xDB9";
        boolean z4 = c9377cB.A1U() && this.A00 > 0;
        String strA1P = this.A0A.A1P();
        if (!A0V(abstractC9379cDA1N)) {
            if (abstractC9379cDA1N.A1P().A0P()) {
                this.A0D.A0E().AGg(EnumC71100e.A07);
                this.A0D.A0E().AGL(this.A00);
                this.A0D.A0E().A4Z(strA1P);
                return new C7676A6(this.A0D, this.A0E, this.A0I, abstractC9379cDA1N, this.A0C, this.A0J, this.A00, this.A0H, this.A0F, i3, z3, z4, c8865To);
            }
            this.A0D.A0E().AGg(EnumC71100e.A07);
            this.A0D.A0E().AGL(this.A00);
            this.A0D.A0E().A4Z(strA1P);
            return new C7707Ab(this.A0D, this.A0E, abstractC9379cDA1N, this.A0C, this.A0J, this.A00, this.A0H, this.A0F, this.A0A.A0S(), i3, this.A0A.A1J(), z2, this.A0A.A1L(), this.A0A.A1W(), z3, z4, c8865To);
        }
        int i4 = this.A00;
        String[] strArr3 = A0M;
        if (strArr3[2].charAt(19) == strArr3[4].charAt(19)) {
            throw new RuntimeException();
        }
        String[] strArr4 = A0M;
        strArr4[0] = "X43UyhT2SnEGqWLDn0";
        strArr4[1] = "NDqgRgGPAErBzSE9x3wi";
        int iA01 = A01(i4);
        if (iA01 == 0) {
            this.A09 = true;
        }
        this.A0D.A0E().AGg(EnumC71100e.A06);
        this.A0D.A0E().AGL(this.A00);
        this.A0D.A0E().A4Z(strA1P);
        return new C7740B8(this.A0D, this.A0J, this.A00, this.A0E, abstractC9379cDA1N, this.A0H, this.A0I, z3, z4, c8865To, iA01);
    }

    public static String A09(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0L, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 100);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0D() {
        A0L = new byte[]{-103, -24, -33, -103, -1, 34, -34};
    }

    static {
        A0D();
        A0N = new RelativeLayout.LayoutParams(-1, -1);
    }

    public C8863Tm(C9237Zs c9237Zs, InterfaceC8453N9 interfaceC8453N9, InterfaceC8208J7 interfaceC8208J7, C9377cB c9377cB, C74786f c74786f, InterfaceC8409MR interfaceC8409MR) {
        super(c9237Zs);
        this.A0K = new ArrayList<>();
        this.A09 = false;
        this.A07 = false;
        this.A08 = false;
        this.A06 = true;
        this.A02 = 1;
        this.A00 = 0;
        this.A01 = 0;
        this.A0B = new C8866Tp(this);
        this.A0D = c9237Zs;
        this.A0J = interfaceC8453N9;
        this.A0E = interfaceC8208J7;
        this.A0A = c9377cB;
        this.A0C = c74786f;
        this.A0H = interfaceC8409MR;
        this.A0F = new C8216JF(this.A0A.A1N(0).A1U(), this.A0E);
        this.A0G = new ViewOnSystemUiVisibilityChangeListenerC8372Lq(this);
        this.A0G.A05(EnumC8371Lp.A02);
        this.A05 = new C8668Qc(this.A0D, this.A0J, this.A0A.A0m(), interfaceC8409MR);
        this.A0I = A05();
        addView(this.A0I, new FrameLayout.LayoutParams(-1, this.A0I.getToolbarHeight()));
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00b6, code lost:
    
        if (r5 == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00b8, code lost:
    
        A0C();
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00bb, code lost:
    
        return 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00c8, code lost:
    
        if (r5 == false) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int A00() {
        if (!this.A09) {
            if (this.A04 == null || !this.A04.A16() || this.A0A.A1J() != 1) {
                return 0;
            }
            A0R(false, this.A02);
            return 1;
        }
        if (A0S() && this.A04 != null && (this.A04.A16() || this.A0A.A1J() == 2 || !this.A04.A15())) {
            if (!this.A0A.A1W()) {
                this.A08 = true;
            }
            A0R(false, this.A02);
            String[] strArr = A0M;
            if (strArr[5].length() != strArr[7].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0M;
            strArr2[5] = "Fu5VcCLRWlCVSPev3Ny5pnjuJiPpeN";
            strArr2[7] = "hy8N08k5Vw4Z8hL9UmI1FpStaZ0OSb";
            return 2;
        }
        if (this.A04 != null && this.A04.A15()) {
            this.A0I.setToolbarActionMode(0);
            this.A0D.A0E().A4b();
            this.A04.A11();
            return 3;
        }
        if (A0T()) {
            boolean zA0U = A0U();
            String[] strArr3 = A0M;
            if (strArr3[5].length() == strArr3[7].length()) {
                String[] strArr4 = A0M;
                strArr4[6] = "AFtEA7yR";
                strArr4[3] = "Q8ZNY7QUzDAYM";
            }
        }
        if ((this.A04 instanceof C7740B8) && A0S()) {
            A0R(false, this.A02);
            return 5;
        }
        this.A0F.A04(EnumC8215JE.A07, null);
        A0H(4);
        return 6;
    }

    private int A01(int i3) {
        if (this.A0A.A1W()) {
            C9377cB c9377cB = this.A0A;
            String[] strArr = A0M;
            if (strArr[0].length() == strArr[1].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0M;
            strArr2[5] = "SFVCTE3Hv2F6eV4jkYzgVN3BuZvLlt";
            strArr2[7] = "be2ILDbetBMqGPrAeiZBpkZxeTc1wp";
            if (i3 < c9377cB.A1R().size() && i3 >= 0) {
                return this.A0A.A1R().get(i3).intValue();
            }
        }
        return this.A0A.A0S();
    }

    public static /* synthetic */ int A02(C8863Tm c8863Tm, int i3) {
        int i4 = c8863Tm.A01 + i3;
        c8863Tm.A01 = i4;
        return i4;
    }

    private FullScreenAdToolbar A05() {
        FullScreenAdToolbar fullScreenAdToolbar = new FullScreenAdToolbar(this.A0D, this.A0H, this.A0F, 2, -1, false);
        fullScreenAdToolbar.setFullscreen(true);
        fullScreenAdToolbar.setToolbarListener(new C8864Tn(this));
        return fullScreenAdToolbar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0A() {
        int iA00 = A00();
        if (iA00 != 0) {
            this.A0D.A0E().A4c(iA00);
        }
    }

    private void A0B() {
        if (this.A00 > 0 && !TextUtils.isEmpty(this.A0A.A1N(this.A00 - 1).A1U())) {
            InterfaceC8208J7 interfaceC8208J7 = this.A0E;
            String strA1U = this.A0A.A1N(this.A00 - 1).A1U();
            C8514O8 c8514o8A03 = new C8514O8().A03(this.A04 != null ? this.A04.getAdViewabilityChecker() : null);
            AbstractC8883U6 abstractC8883U6 = this.A04;
            String[] strArr = A0M;
            if (strArr[6].length() == strArr[3].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0M;
            strArr2[2] = "pDlFeLBfyToKKboIUgGc0hC9I32LVeJD";
            strArr2[4] = "3B6yIVnUpbF0PBycHqRFA1bh2UEjPzxQ";
            interfaceC8208J7.A9x(strA1U, c8514o8A03.A02(abstractC8883U6 != null ? this.A04.getTouchDataRecorder() : null).A05());
        }
    }

    private void A0C() {
        this.A0D.A0E().A4a();
        this.A07 = true;
        this.A03 = new C8526OK(this.A0D, this.A0A, this.A0E, this.A0H, this.A0I.getToolbarHeight(), this.A02);
        C8633Q3 c8633q3 = null;
        for (C8633Q3 s2 : this.A0K) {
            if (s2.A00 == C8633Q3.A06) {
                c8633q3 = s2;
                break;
            }
        }
        if (c8633q3 != null) {
            A0I(this.A03, c8633q3);
        } else if (!this.A0K.isEmpty()) {
            A0I(this.A03, this.A0K.get(0));
        }
        A0Q(true);
        this.A0I.setOnlyPageDetails(null);
        if (this.A04 != null) {
            AbstractC8385M3.A0J(this.A04);
            this.A04.A0z();
            this.A04 = null;
        }
        AbstractC8385M3.A0J(this.A03);
        AbstractC8385M3.A0G(IronSourceConstants.RV_API_HAS_AVAILABILITY_FALSE, this.A03);
        addView(this.A03, 0, new FrameLayout.LayoutParams(-1, -1));
    }

    private final void A0E() {
        if (Build.VERSION.SDK_INT < 19) {
            return;
        }
        this.A0G.A05(EnumC8371Lp.A03);
    }

    private synchronized void A0F() {
        this.A0H.A4P(this.A0J.A6F());
        this.A05.A05();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0G(float f3) {
        float seenCurrentPosMS;
        float fA01 = A01(this.A00 - 1);
        float seenCurrentPosMS2 = (this.A0A.A1W() ? 0 : this.A01) + f3;
        if (fA01 > 0.0f) {
            seenCurrentPosMS = seenCurrentPosMS2 / fA01;
        } else {
            seenCurrentPosMS = 1.0f;
        }
        if (this.A06 && this.A0A.A1W()) {
            this.A06 = false;
            this.A0I.setProgressImmediate(0.0f);
        }
        float unskippableSeconds = 100.0f * seenCurrentPosMS;
        this.A0I.setProgress(unskippableSeconds);
        if (seenCurrentPosMS >= 1.0f && !this.A09) {
            this.A09 = true;
            this.A0I.setToolbarActionMode(1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0H(int i3) {
        this.A0D.A0E().A4X(i3);
        this.A09 = true;
        A0F();
        A0B();
        this.A0H.A4P(this.A0J.A7I());
    }

    private void A0I(ViewGroup viewGroup, C8633Q3 c8633q3) {
        if (c8633q3.A00 == C8633Q3.A06 && c8633q3.A03 != null) {
            AbstractC8543Ob.A00(this.A0D, viewGroup, c8633q3.A03);
        } else {
            int i3 = c8633q3.A01;
            String[] strArr = A0M;
            if (strArr[0].length() == strArr[1].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0M;
            strArr2[5] = "6Qw2GncBlIK9qwoUetngT0jkAnHCQL";
            strArr2[7] = "iVxLMdIUnWJTFKOlNtOcmcGRsmSn6x";
            AbstractC8385M3.A0M(viewGroup, i3);
        }
        this.A0I.setFullscreen(c8633q3.A05);
        this.A0I.A09(c8633q3.A02, c8633q3.A04);
    }

    private void A0J(AbstractC9379cD abstractC9379cD) {
        if (A0V(abstractC9379cD) && this.A02 == 2) {
            this.A0I.setOnlyPageDetails(abstractC9379cD.A1S());
        } else {
            this.A0I.setOnlyPageDetails(null);
        }
    }

    private final void A0K(C74025Q c74025q) {
        c74025q.A0A(this.A0B);
        int i3 = c74025q.A05().getResources().getConfiguration().orientation;
        this.A02 = i3;
        A0R(this.A0A.A1T(), i3);
        A0E();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:25:0x00a4  */
    public void A0Q(boolean z2) {
        boolean z3;
        if (!A0T() || A0S()) {
            z3 = false;
        } else {
            boolean zA0U = A0U();
            String[] strArr = A0M;
            if (strArr[0].length() == strArr[1].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0M;
            strArr2[2] = "abX2oERzf98UggHhJlwc5xOu8ehA434Q";
            strArr2[4] = "mcfqurarHSiAo6r6yfyhrMyo3UPU5OrE";
            if (zA0U) {
                z3 = false;
            } else {
                z3 = true;
            }
        }
        boolean willShowCombinedEndCards = A0S();
        if (!willShowCombinedEndCards && !z3) {
            this.A09 = true;
            if (z2) {
                this.A0I.setToolbarActionMessage(A09(0, 0, 85));
            }
            FullScreenAdToolbar fullScreenAdToolbar = this.A0I;
            String[] strArr3 = A0M;
            if (strArr3[6].length() == strArr3[3].length()) {
                throw new RuntimeException();
            }
            String[] strArr4 = A0M;
            strArr4[0] = "6hDdRvQvhZI2wvmWyf";
            strArr4[1] = "dfELTL2TgrvtcbRt37j2";
            fullScreenAdToolbar.setToolbarActionMode(0);
            return;
        }
        FullScreenAdToolbar fullScreenAdToolbar2 = this.A0I;
        String[] strArr5 = A0M;
        if (strArr5[0].length() != strArr5[1].length()) {
            String[] strArr6 = A0M;
            strArr6[2] = "JMDiVFyp4yY8WixxdBAiYWzIdfNljSYZ";
            strArr6[4] = "DEcXsd0kn675y00aYcKTg0COR2JcG3d3";
            fullScreenAdToolbar2.setToolbarActionMode(1);
            return;
        }
        String[] strArr7 = A0M;
        strArr7[6] = "uCb48oA3";
        strArr7[3] = "eCwSqnipc7icS";
        fullScreenAdToolbar2.setToolbarActionMode(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x0077  */
    /* JADX WARN: Code duplicated, block: B:22:0x0096  */
    /* JADX WARN: Code duplicated, block: B:24:0x00a3  */
    public void A0R(boolean z2, int i3) {
        boolean isLoaded;
        String[] strArr;
        if (this.A04 != null) {
            this.A04.A0z();
            this.A04.removeAllViews();
            AbstractC8385M3.A0J(this.A04);
        }
        if (!A0S()) {
            this.A09 = true;
            if (A0T()) {
                A0C();
                return;
            } else {
                A0H(1);
                return;
            }
        }
        if (this.A0A.A1W()) {
            this.A09 = false;
            FullScreenAdToolbar fullScreenAdToolbar = this.A0I;
            String[] strArr2 = A0M;
            if (strArr2[0].length() != strArr2[1].length()) {
                String[] strArr3 = A0M;
                strArr3[5] = "hirdpqFqEpTGRF7TvzfLNB23PEQWY5";
                strArr3[7] = "Eb3FssofDa3ImZpKtnPvm2BrdUNNTg";
                fullScreenAdToolbar.setProgressImmediate(0.0f);
                isLoaded = this.A0D.A00().A9M(this.A0A.A1N(this.A00).A1U(), this.A0A.A1O());
                if (!isLoaded) {
                    this.A0D.A0E().A4Y();
                    A0H(2);
                    strArr = A0M;
                    if (strArr[6].length() != strArr[3].length()) {
                        String[] strArr4 = A0M;
                        strArr4[0] = "SeXhCWKDArfU2xbUHE";
                        strArr4[1] = "icHjaKCGoPIgSTYVXjnx";
                        return;
                    }
                } else {
                    AbstractC8883U6 abstractC8883U6A08 = A08(z2, i3);
                    this.A04 = abstractC8883U6A08;
                    setupToolbarForAd(abstractC8883U6A08);
                    addView(this.A04, 0, A0N);
                    this.A00++;
                    this.A04.A12();
                    return;
                }
            }
        } else {
            isLoaded = this.A0D.A00().A9M(this.A0A.A1N(this.A00).A1U(), this.A0A.A1O());
            if (!isLoaded) {
                this.A0D.A0E().A4Y();
                A0H(2);
                strArr = A0M;
                if (strArr[6].length() != strArr[3].length()) {
                    String[] strArr5 = A0M;
                    strArr5[0] = "SeXhCWKDArfU2xbUHE";
                    strArr5[1] = "icHjaKCGoPIgSTYVXjnx";
                    return;
                }
            } else {
                AbstractC8883U6 abstractC8883U6A09 = A08(z2, i3);
                this.A04 = abstractC8883U6A09;
                setupToolbarForAd(abstractC8883U6A09);
                addView(this.A04, 0, A0N);
                this.A00++;
                this.A04.A12();
                return;
            }
        }
        throw new RuntimeException();
    }

    private boolean A0S() {
        return this.A00 < this.A0A.A1K();
    }

    private boolean A0T() {
        return this.A0A.A1J() == 2;
    }

    private final boolean A0U() {
        return this.A07;
    }

    public static boolean A0V(AbstractC9379cD abstractC9379cD) {
        return TextUtils.isEmpty(abstractC9379cD.A1P().A0E().A08());
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8410MS
    public final void A9q(Intent intent, Bundle bundle, C74025Q c74025q) {
        this.A0H.A3q(this, A0N);
        A0K(c74025q);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8410MS
    public final void ACz(boolean z2) {
        if (this.A04 != null) {
            this.A04.A13(z2);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8410MS
    public final void ADN(boolean z2) {
        if (this.A04 != null) {
            this.A04.A14(z2);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8410MS
    public final void AFx(Bundle bundle) {
    }

    public AbstractC8883U6 getContentView() {
        return this.A04;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8410MS
    public String getCurrentClientToken() {
        return null;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8410MS
    public final boolean onActivityResult(int i3, int i4, Intent intent) {
        return false;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.A02 = configuration.orientation;
        if (this.A04 != null) {
            this.A04.onConfigurationChanged(configuration);
        }
        if (this.A04 instanceof C7740B8) {
            A0I(this.A04, this.A04.getFullScreenAdStyle());
            A0J(this.A04.getAdDataBundle());
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8410MS
    public final void onDestroy() {
        if (this.A04 != null) {
            this.A04.A0z();
            this.A04 = null;
        }
        this.A0D.A00().A4d(this.A0A.A1O());
        this.A0G.A03();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return super.onInterceptTouchEvent(motionEvent);
    }

    public void setListener(InterfaceC8409MR interfaceC8409MR) {
    }

    public void setServerSideRewardHandler(C8668Qc c8668Qc) {
        this.A05 = c8668Qc;
    }

    private void setupToolbarForAd(AbstractC8883U6 abstractC8883U6) {
        if (this.A0I == null) {
            return;
        }
        this.A06 = true;
        AbstractC9379cD abstractC9379cDA1N = this.A0A.A1N(this.A00);
        this.A0I.A0C(this.A0D, abstractC9379cDA1N.A1J());
        this.A0I.A0B(abstractC9379cDA1N.A1S(), abstractC9379cDA1N.A1U(), A01(this.A00));
        C8633Q3 fullScreenAdStyle = abstractC8883U6.getFullScreenAdStyle();
        A0I(abstractC8883U6, fullScreenAdStyle);
        this.A0K.add(fullScreenAdStyle);
        this.A0I.setToolbarActionMessage(A09(4, 3, 90) + (this.A00 + 1) + A09(0, 4, 21) + this.A0A.A1K());
        if (this.A08) {
            this.A0I.setToolbarActionMode(1);
        }
        A0J(abstractC9379cDA1N);
    }
}
