package com.facebook.ads.redexgen.core;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.widget.FrameLayout;
import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import java.util.Arrays;
import okhttp3.internal.p420ws.WebSocketProtocol;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9a */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C76459a extends AbstractC8867Tq {
    public static byte[] A0T;
    public static String[] A0U = {"", "YtQm2387uXJs", "MlRkJczYYxJD4Wwp0SHW4B9CEOUSnddR", "Rw6HEQ3C6e1KGOQ0gaz0SQKaqXM6WP6s", "SVsTOXJGQLTRlrov45UN9nTiloFn5X8Y", "Icuwm310fXqoj23c8ds7ElfBFjsMoXLO", "Pjvv6hw4WD5DyhE4XvR8T7jl", "KYBHBzoeYb2kbTAqfKJN2TrMGpQFpmBq"};
    public int A00;
    public EnumC8215JE A01;
    public AbstractC8550Oi A02;
    public InterfaceC8642QC A03;
    public C8668Qc A04;
    public EnumC8684Qs A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public final Handler A0F;
    public final InterfaceC74085W A0G;
    public final InterfaceC8641QB A0H;
    public final C8827TC A0I;
    public final C8822T7 A0J;
    public final C76379S A0K;
    public final AbstractC8799Sj A0L;
    public final AbstractC8797Sh A0M;
    public final AbstractC8793Sd A0N;
    public final AbstractC8741Rn A0O;
    public final AbstractC8701R9 A0P;
    public final AbstractC8700R8 A0Q;
    public final C8503Nx A0R;
    public final C8449N5 A0S;

    public static String A06(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0T, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ WebSocketProtocol.PAYLOAD_SHORT);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0B() {
        A0T = new byte[]{Ascii.ETB, Utf8.REPLACEMENT_BYTE, 41, 47, Utf8.REPLACEMENT_BYTE, 17};
    }

    static {
        A0B();
    }

    public C76459a(C9237Zs c9237Zs, InterfaceC8453N9 interfaceC8453N9, InterfaceC8208J7 interfaceC8208J7, AbstractC9379cD abstractC9379cD, C74786f c74786f, InterfaceC8409MR interfaceC8409MR) {
        super(c9237Zs, interfaceC8453N9, interfaceC8208J7, abstractC9379cD, c74786f, interfaceC8409MR);
        this.A0G = new C8854Td(this);
        this.A0P = new C7673A3(this);
        this.A0O = new AbstractC8741Rn() { // from class: com.facebook.ads.redexgen.X.9i
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.core.AbstractC76068x
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C8789SZ c8789sz) {
                this.A00.A0E = true;
                this.A00.A0V();
            }
        };
        this.A0N = new AbstractC8793Sd() { // from class: com.facebook.ads.redexgen.X.9g
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.core.AbstractC76068x
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C76349P c76349p) {
            }
        };
        this.A0Q = new AbstractC8700R8() { // from class: com.facebook.ads.redexgen.X.9f
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.core.AbstractC76068x
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C76339O c76339o) {
                this.A00.A0L(c76339o);
                this.A00.A0K(c76339o);
                this.A00.A02.A0E(c76339o);
            }
        };
        this.A0L = new AbstractC8799Sj() { // from class: com.facebook.ads.redexgen.X.9d
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.core.AbstractC76068x
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C76369R c76369r) {
                this.A00.A0J(c76369r, this.A00.A0J.getState() != EnumC8735Rh.A06, false);
            }
        };
        this.A0M = new C76479c(this);
        boolean z2 = false;
        this.A0D = false;
        this.A0E = false;
        this.A0C = false;
        this.A0B = false;
        this.A09 = false;
        this.A00 = 0;
        this.A06 = false;
        this.A08 = false;
        this.A01 = EnumC8215JE.A0a;
        this.A0F = new Handler(Looper.getMainLooper());
        this.A0H = new C8853Tc(this);
        this.A0J = new C8822T7(super.A03);
        this.A0J.setFunnelLoggingHandler(super.A05);
        this.A0J.getEventBus().A03(this.A0P, this.A0O, this.A0N, this.A0Q, this.A0L, this.A0M);
        this.A0A = abstractC9379cD.A1E();
        this.A0K = new C76379S(super.A03, super.A04, this.A0J, super.A01.A1U());
        if (C8187Im.A1q(super.A03)) {
            this.A0I = new C8827TC(super.A03, super.A04, this.A0J, super.A01.A1U(), this.A0K, null);
        } else {
            this.A0I = null;
        }
        this.A04 = new C8668Qc(super.A03, super.A09, super.A01.A0m(), interfaceC8409MR);
        this.A0R = new C8503Nx(super.A03, super.A05);
        this.A0S = new C8449N5(super.A03);
        if (this.A0A) {
            this.A0S.setVisibility(8);
        }
        A0A();
        this.A0J.setVideoURI(super.A02.A0S(super.A01.A1P().A0E().A08()));
        A08();
        int iA03 = super.A01.A1P().A0E().A03();
        if (C8187Im.A2F(super.A03)) {
            this.A0B = iA03 == 0;
        } else {
            this.A0B = iA03 <= 0;
        }
        if (super.A01.A1P().A0O() && super.A01.A1P().A0E().A02() > 0) {
            z2 = true;
        }
        this.A07 = z2;
        AbstractC8385M3.A0M(this, super.A01.A1O().A01().A07(true));
        if (C8187Im.A29(super.A03)) {
            super.A07.setProgressSpinnerInvisible(true);
        }
    }

    private int A00(int i3, int i4, int i5) {
        int i6 = 0;
        if (this.A0A) {
            int completedVideoCycleDuration = this.A00;
            i6 = i5 * completedVideoCycleDuration;
        }
        int completedVideoCycleDuration2 = i3 / 1000;
        return (i4 - i6) - completedVideoCycleDuration2;
    }

    private AbstractC8550Oi A02(int i3) {
        C8553Ol c8553OlA0K = new C8553Ol(super.A03, super.A04, super.A08, super.A01, this.A0J, super.A0A, super.A06).A0F(super.A07.getToolbarHeight()).A0J(super.A07).A0E(i3).A0G(this.A0R).A0K(this.A0S);
        if (super.A01.A1P().A0O() && C8187Im.A1T(super.A03) && super.A01.A1P().A0I() != null) {
            c8553OlA0K.A0I(getPackageInstallListener());
        }
        return AbstractC8551Oj.A00(c8553OlA0K.A0M(), null, true);
    }

    private void A07() {
        this.A0J.postDelayed(new C8852Tb(this), C8187Im.A0M(super.A03));
    }

    private void A08() {
        this.A0J.postDelayed(new C8857Tg(this), C8187Im.A0N(super.A03));
    }

    private void A09() {
        this.A0B = true;
        super.A07.A06();
        if (this.A02 != null) {
            this.A02.A0y();
        }
    }

    private void A0A() {
        this.A0J.A0c(this.A0S);
        this.A0J.A0c(this.A0R);
        if (!TextUtils.isEmpty(super.A01.A1P().A0E().A07())) {
            C75197V c75197v = new C75197V(super.A03);
            this.A0J.A0c(c75197v);
            c75197v.setImage(super.A01.A1P().A0E().A07());
        }
        C75087G c75087g = new C75087G(super.A03, true, super.A05);
        this.A0J.A0c(c75087g);
        this.A0J.A0c(new C8540OY(c75087g, EnumC8697R5.A02, true));
        this.A0J.A0c(new C75127L(super.A03));
    }

    private void A0C(EnumC8215JE enumC8215JE) {
        new C8216JF(super.A01.A1U(), super.A03.A09()).A04(enumC8215JE, null);
        super.A08.A4P(super.A09.A6F());
        this.A04.A05();
        if (this.A02 instanceof C7765BX) {
            ((C7765BX) this.A02).A17();
        }
        this.A0F.postDelayed(new RunnableC8639Q9(this), 2000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0D(EnumC8215JE enumC8215JE) {
        if (!this.A06) {
            this.A08 = true;
            this.A01 = enumC8215JE;
        } else {
            A0C(enumC8215JE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0J(C76369R c76369r, boolean z2, boolean z3) {
        if (this.A03 != null) {
            this.A03.AFf();
            return;
        }
        if (this.A0C) {
            return;
        }
        if (!z2 && this.A07 && this.A0A) {
            this.A00++;
            this.A0J.A0b(EnumC8684Qs.A02, 20);
            return;
        }
        if (!this.A0B) {
            A09();
        }
        this.A0C = true;
        if (this.A02 != null) {
            this.A02.A0D(c76369r);
        }
        super.A07.setToolbarActionMessage(A06(0, 0, 98));
        A0N(z2, z3);
        super.A07.setToolbarActionMode(getCloseButtonStyle());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0K(C76339O c76339o) {
        if (this.A0J.getState() == EnumC8735Rh.A02 && C8187Im.A1U(super.A03)) {
            this.A0J.postDelayed(new C8856Tf(this, c76339o), DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0L(C76339O c76339o) {
        float fMin;
        int iA00 = c76339o.A00();
        if (this.A07) {
            int totalSecondsForReward = super.A01.A1P().A0E().A02();
            int currentPosMs = super.A01.A1P().A0E().A04();
            int iA01 = A00(iA00, totalSecondsForReward, currentPosMs);
            if (!ViewOnClickListenerC8921Ui.A08(super.A01)) {
                boolean zA1F = super.A01.A1F();
                String strA06 = A06(0, 0, 98);
                if (!zA1F && !super.A01.A1D() && iA01 > 0) {
                    super.A07.setToolbarActionMessage(super.A01.A1T().A02().replace(A06(0, 6, 50), String.valueOf(iA01)));
                } else {
                    super.A07.setToolbarActionMessage(strA06);
                }
            }
            if (iA01 <= 0) {
                A0N(false, false);
            }
        }
        boolean z2 = this.A0A;
        if (A0U[3].charAt(17) != 'M') {
            String[] strArr = A0U;
            strArr[7] = "uMQCRWrhYQnYLwhLQAgpxQMv5WWv5BZx";
            strArr[2] = "9L1nBY5kYCpH57KFfLoLkWPFyXHXe8tQ";
            if (!z2) {
                int iA03 = super.A01.A1P().A0E().A03();
                String[] strArr2 = A0U;
                String str = strArr2[0];
                String str2 = strArr2[1];
                int length = str.length();
                int currentPosMs2 = str2.length();
                if (length != currentPosMs2) {
                    String[] strArr3 = A0U;
                    strArr3[7] = "qF0wWRoQYNHbRw7kiC8WRpThpP8Fmr54";
                    strArr3[2] = "3pcRB14MY6MyksHgyK5pJeiIhpnbS9OL";
                    int currentPosMs3 = this.A0J.getDuration();
                    fMin = Math.min(iA03 * 1000.0f, currentPosMs3);
                }
            } else {
                int currentPosMs4 = super.A01.A1P().A0E().A03();
                fMin = currentPosMs4 * 1000.0f;
            }
            float f3 = iA00;
            if (this.A0A) {
                float unskippableSeconds = this.A0J.getDuration() * this.A00;
                f3 += unskippableSeconds;
            }
            float f4 = f3 / fMin;
            if (!super.A01.A1D()) {
                super.A07.setProgress(100.0f * f4);
            } else {
                int i3 = 0;
                float totalCurrentPosMs = fMin - f3;
                if (totalCurrentPosMs > 0.0f) {
                    int currentPosMs5 = (int) (fMin - f3);
                    i3 = currentPosMs5 / 1000;
                }
                super.A07.A08(100.0f * f4, i3);
            }
            if (f4 >= 1.0f && !this.A0B) {
                A09();
                AbstractC8408MQ abstractC8408MQ = super.A07;
                int currentPosMs6 = getCloseButtonStyle();
                abstractC8408MQ.setToolbarActionMode(currentPosMs6);
                return;
            }
            return;
        }
        throw new RuntimeException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0M(String str) {
        int currentPositionInMillis = 0;
        int duration = 0;
        if (this.A0J != null) {
            currentPositionInMillis = this.A0J.getCurrentPositionInMillis();
            duration = this.A0J.getDuration();
            this.A0J.A0Z(3);
        }
        super.A03.A0E().A3L(str);
        if (C8187Im.A1V(super.A03)) {
            A0J(new C76369R(currentPositionInMillis, duration), false, true);
        } else {
            super.A08.A4P(super.A09.A7M());
            super.A08.A4P(super.A09.A7I());
        }
    }

    private synchronized void A0N(boolean z2, boolean z3) {
        if (this.A03 != null) {
            this.A07 = false;
            return;
        }
        if (this.A07 && !z2 && !z3) {
            super.A08.A4P(super.A09.A6F());
            this.A04.A05();
            this.A07 = false;
            if (this.A02 != null) {
                this.A02.A0w();
            }
            return;
        }
        this.A07 = false;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8867Tq
    public final void A0W() {
        AbstractC8385M3.A0L(this.A02);
        this.A0J.setVisibility(4);
        if (!super.A01.A1C()) {
            A0a();
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8867Tq
    public final void A0Y(C74025Q c74025q) {
        c74025q.A0A(this.A0G);
        int orientation = c74025q.A05().getResources().getConfiguration().orientation;
        this.A02 = A02(orientation);
        addView(this.A02, AbstractC8867Tq.A0E);
        addView(super.A07, new FrameLayout.LayoutParams(-1, super.A07.getToolbarHeight()));
        AbstractC8385M3.A0H(this.A02);
        AbstractC8385M3.A0H(super.A07);
        if (super.A01.A1C() && (this.A02 instanceof C7765BX)) {
            ((C7765BX) this.A02).setVideoAdViewListener(this.A0H);
        }
        setUpFullscreenMode(this.A02 != null && this.A02.A11());
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8867Tq
    public final boolean A0Z() {
        if (this.A02 != null) {
            boolean zA12 = this.A02.A12(this.A07);
            String[] strArr = A0U;
            if (strArr[7].charAt(8) != strArr[2].charAt(8)) {
                throw new RuntimeException();
            }
            A0U[5] = "3q2LSuBAfmgZDuIIO8XYef2gzNnaMySy";
            if (zA12) {
                return true;
            }
        }
        return false;
    }

    public final void A0a() {
        this.A0J.setVisibility(0);
        AbstractC8385M3.A0L(super.A07);
        this.A0J.setVolume(super.A01.A1P().A0E().A09() ? 0.0f : 1.0f);
        this.A0J.A0b(EnumC8684Qs.A02, 20);
        if (this.A02 != null) {
            boolean z2 = this.A07;
            if (A0U[6].length() == 22) {
                throw new RuntimeException();
            }
            A0U[3] = "XEZroGEyqnXPxT1Op21Zo9PGFXXX4LGG";
            if (z2) {
                this.A02.A0x();
            }
        }
        if (this.A02 != null && !this.A0B) {
            this.A02.A0z();
        }
        A07();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8410MS
    public final void ACz(boolean z2) {
        this.A06 = false;
        if (this.A0J.getVisibility() != 0 || this.A0J.A0j()) {
            return;
        }
        this.A05 = this.A0J.getVideoStartReason();
        this.A09 = z2;
        this.A0J.A0e(false, 13);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8410MS
    public final void ADN(boolean z2) {
        this.A06 = true;
        if (this.A08) {
            this.A08 = false;
            A0C(this.A01);
        }
        if (this.A0J.getVisibility() != 0 || this.A0J.A0k() || this.A0C || this.A0J.getState() == EnumC8735Rh.A06 || this.A05 == null) {
            return;
        }
        if (!this.A09 || z2) {
            this.A0J.A0b(this.A05, 19);
        }
    }

    private int getCloseButtonStyle() {
        if (this.A02 != null) {
            return this.A02.getCloseButtonStyle();
        }
        return 0;
    }

    private InterfaceC8355LZ getPackageInstallListener() {
        return new C8855Te(this);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8867Tq, com.facebook.ads.redexgen.core.InterfaceC8410MS
    public final void onDestroy() {
        super.onDestroy();
        if (C8187Im.A1p(super.A03)) {
            super.A03.A0A().AHC(this.A0J);
        }
        if (this.A02 != null) {
            this.A02.A0v();
        }
        if (this.A0J != null) {
            if (!this.A0C) {
                this.A0J.A0a(EnumC8679Qn.A05);
            }
            this.A0J.getEventBus().A04(this.A0P, this.A0O, this.A0N, this.A0Q, this.A0L, this.A0M);
            this.A0J.A0V();
        }
        if (this.A0I != null) {
            this.A0I.A05();
        }
        C76379S c76379s = this.A0K;
        if (A0U[3].charAt(17) == 'M') {
            throw new RuntimeException();
        }
        A0U[5] = "JW7Ky8SZfj6uPXM0M3owDCnBT69Er2UJ";
        c76379s.A0o();
        this.A0F.removeCallbacksAndMessages(null);
    }

    public void setServerSideRewardHandler(C8668Qc c8668Qc) {
        this.A04 = c8668Qc;
    }

    public void setVideoLeadingPlayableAdListener(InterfaceC8642QC interfaceC8642QC) {
        this.A03 = interfaceC8642QC;
    }
}
