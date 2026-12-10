package com.facebook.ads.redexgen.core;

import android.content.Intent;
import android.os.Build;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.widget.RelativeLayout;
import com.facebook.ads.internal.view.FullScreenAdToolbar;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.VP */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC8964VP extends RelativeLayout implements InterfaceC8410MS {
    public static byte[] A0F;
    public View A00;
    public C8337LH A01;
    public C8637Q7 A02;
    public boolean A03;
    public boolean A04;
    public C71421B A05;
    public C8668Qc A06;
    public boolean A07;
    public final ViewOnSystemUiVisibilityChangeListenerC8372Lq A08;
    public final InterfaceC8409MR A09;
    public final AbstractC9379cD A0A;
    public final C9237Zs A0B;
    public final InterfaceC8208J7 A0C;
    public final C8216JF A0D;
    public final AbstractC8408MQ A0E;

    static {
        A0P();
    }

    public static String A0M(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0F, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 37);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0P() {
        A0F = new byte[]{-93, -81, -83, 110, -90, -95, -93, -91, -94, -81, -81, -85, 110, -95, -92, -77, 110, -87, -82, -76, -91, -78, -77, -76, -87, -76, -87, -95, -84, 110, -87, -83, -80, -78, -91, -77, -77, -87, -81, -82, 110, -84, -81, -89, -89, -91, -92};
    }

    public abstract boolean A0b();

    public abstract int getCloseButtonStyle();

    public AbstractC8964VP(C9237Zs c9237Zs, InterfaceC8208J7 interfaceC8208J7, InterfaceC8409MR interfaceC8409MR, AbstractC9379cD abstractC9379cD) {
        super(c9237Zs);
        this.A07 = false;
        this.A04 = false;
        this.A03 = false;
        this.A0B = c9237Zs;
        this.A0C = interfaceC8208J7;
        this.A09 = interfaceC8409MR;
        this.A08 = new ViewOnSystemUiVisibilityChangeListenerC8372Lq(this);
        this.A0A = abstractC9379cD;
        this.A0D = new C8216JF(this.A0A.A1U(), this.A0C);
        this.A0E = new FullScreenAdToolbar(this.A0B, getAudienceNetworkListener(), this.A0D, 0, this.A0A.A1J(), false);
    }

    private C71551O A0K(int i3) {
        if (i3 == 1) {
            return this.A05.A01();
        }
        return this.A05.A00();
    }

    private void A0N() {
        removeAllViews();
        AbstractC8385M3.A0J(this);
    }

    private void A0O() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        if (A0Y() && this.A02 == null) {
            this.A04 = true;
            this.A02 = new C8635Q5(this.A0B, this.A0A.A1P().A0F(), this.A0A.A1S()).A0A(this.A0A.A1O().A01()).A0F();
            AbstractC8218JH.A04(this.A02, this.A0D, EnumC8215JE.A0U);
            this.A09.A3p(this, 0, layoutParams);
            this.A09.A3p(this.A02, 1, layoutParams);
            this.A02.A04(new C8966VR(this));
            return;
        }
        this.A09.A3p(this, 0, layoutParams);
    }

    private void A0Q(C71551O c71551o, boolean z2) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, this.A0E.getToolbarHeight());
        layoutParams.addRule(10);
        this.A0E.A09(c71551o, ViewOnClickListenerC8921Ui.A08(this.A0A));
        addView(this.A0E, layoutParams);
    }

    public final void A0T() {
        if (this.A00 == null || !(this.A00 instanceof AbstractC8550Oi)) {
            return;
        }
        if (A0Z()) {
            ((AbstractC8550Oi) this.A00).A0z();
        } else {
            ((AbstractC8550Oi) this.A00).A0y();
        }
    }

    public final void A0U(int i3) {
        this.A01 = new C8337LH(i3, new C8965VQ(this, i3));
        this.A03 = true;
        A0T();
        this.A01.A07();
    }

    public final void A0V(View view, boolean z2, int i3) {
        this.A0E.setFullscreen(z2);
        this.A00 = view;
        this.A08.A05(EnumC8371Lp.A02);
        A0N();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.setMargins(0, z2 ? 0 : this.A0E.getToolbarHeight(), 0, 0);
        layoutParams.addRule(12);
        addView(view, layoutParams);
        C71551O c71551oA0K = A0K(i3);
        A0Q(c71551oA0K, z2);
        AbstractC8385M3.A0M(this, c71551oA0K.A07(false));
        if (this.A09 != null) {
            A0O();
            if (z2 && Build.VERSION.SDK_INT >= 19) {
                this.A08.A05(EnumC8371Lp.A03);
            }
        }
    }

    public final void A0W(C74025Q c74025q) {
        this.A08.A04(c74025q.A05().getWindow());
        this.A05 = this.A0A.A1O();
        C71461F c71461fA1P = null;
        C71461F adInfo = this.A0A.A1P();
        if (adInfo != null) {
            C71461F adInfo2 = this.A0A.A1P();
            if (adInfo2 != null) {
                c71461fA1P = this.A0A.A1P();
            }
        }
        this.A0E.setPageDetails(this.A0A.A1S(), this.A0A.A1U(), c71461fA1P != null ? c71461fA1P.A0E().A03() : 0, this.A0A.A1T());
        this.A0E.setToolbarListener(new C8968VT(this, c74025q));
    }

    public final void A0X(C74025Q c74025q) {
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(200L);
        alphaAnimation.setAnimationListener(new AnimationAnimationListenerC8421Md(this, this, c74025q));
        startAnimation(alphaAnimation);
    }

    public final boolean A0Y() {
        return !this.A0A.A1W().isEmpty() && this.A0A.A1P().A0R();
    }

    public final boolean A0Z() {
        return this.A03;
    }

    public final boolean A0a() {
        return this.A04;
    }

    public void ACz(boolean z2) {
        if (this.A01 != null && this.A01.A05()) {
            this.A01.A06();
        }
    }

    public void ADN(boolean z2) {
        if (this.A01 != null && !this.A01.A04()) {
            this.A01.A07();
        }
    }

    public InterfaceC8208J7 getAdEventManager() {
        return this.A0C;
    }

    public InterfaceC8409MR getAudienceNetworkListener() {
        return this.A09;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8410MS
    public String getCurrentClientToken() {
        return this.A0A.A1U();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8410MS
    public final boolean onActivityResult(int i3, int i4, Intent intent) {
        return false;
    }

    public void onDestroy() {
        this.A08.A03();
        this.A0E.setToolbarListener(null);
        A0N();
    }

    public void setImpressionRecordingFlag(C8377Lv c8377Lv) {
        c8377Lv.A05();
        if (getAudienceNetworkListener() != null) {
            if (this.A07) {
                getAudienceNetworkListener().A4P(new C8944V5().A7Z());
            } else {
                getAudienceNetworkListener().A4P(A0M(0, 47, 27));
            }
        }
    }

    public void setListener(InterfaceC8409MR interfaceC8409MR) {
    }

    public void setServerSideRewardHandler(C8668Qc c8668Qc) {
        this.A06 = c8668Qc;
    }
}
