package com.facebook.ads.redexgen.core;

import android.view.View;
import android.widget.RelativeLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.OD */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class ViewOnClickListenerC8519OD extends RelativeLayout implements InterfaceC8685Qt, View.OnClickListener {
    public C8822T7 A00;
    public final AbstractC8799Sj A01;
    public final AbstractC8793Sd A02;
    public final AbstractC8741Rn A03;
    public final AbstractC8701R9 A04;
    public final C8705RD A05;
    public static final int A07 = (int) (AbstractC8345LP.A02 * 16.0f);
    public static final int A06 = (int) (AbstractC8345LP.A02 * 6.0f);

    public ViewOnClickListenerC8519OD(C9237Zs c9237Zs) {
        super(c9237Zs);
        this.A04 = new AbstractC8701R9() { // from class: com.facebook.ads.redexgen.X.8A
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.core.AbstractC76068x
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C8734Rg c8734Rg) {
                this.A00.setVisibility(0);
            }
        };
        this.A02 = new AbstractC8793Sd() { // from class: com.facebook.ads.redexgen.X.7c
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.core.AbstractC76068x
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C76349P c76349p) {
                this.A00.A05.setChecked(true);
            }
        };
        this.A03 = new AbstractC8741Rn() { // from class: com.facebook.ads.redexgen.X.7Z
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.core.AbstractC76068x
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C8789SZ c8789sz) {
                this.A00.A05.setChecked(false);
            }
        };
        this.A01 = new AbstractC8799Sj() { // from class: com.facebook.ads.redexgen.X.7X
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.core.AbstractC76068x
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C76369R c76369r) {
                this.A00.A05.setChecked(true);
            }
        };
        AbstractC8385M3.A0S(this, AbstractC8385M3.A06(855638016, A06));
        this.A05 = new C8705RD(c9237Zs, true);
        this.A05.setChecked(true);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(A07, A07);
        layoutParams.addRule(13);
        setVisibility(8);
        addView(this.A05, layoutParams);
        setClickable(true);
        setFocusable(true);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8685Qt
    public final void A9r(C8822T7 c8822t7) {
        this.A00 = c8822t7;
        setOnClickListener(this);
        this.A05.setOnClickListener(this);
        if (this.A00 != null) {
            this.A00.getEventBus().A03(this.A04, this.A01, this.A02, this.A03);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8685Qt
    public final void AHD(C8822T7 c8822t7) {
        if (this.A00 != null) {
            this.A00.getEventBus().A04(this.A03, this.A02, this.A01, this.A04);
        }
        setOnClickListener(null);
        this.A05.setOnClickListener(null);
        this.A00 = null;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            if (this.A00 == null) {
                return;
            }
            if (this.A00.getState() == EnumC8735Rh.A07 || this.A00.getState() == EnumC8735Rh.A05 || this.A00.getState() == EnumC8735Rh.A06) {
                this.A00.A0b(EnumC8684Qs.A04, 11);
            } else if (this.A00.getState() == EnumC8735Rh.A0A) {
                this.A00.A0e(true, 7);
            }
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }

    public void setPauseAccessibilityLabel(String str) {
        this.A05.setPauseAccessibilityLabel(str);
    }

    public void setPlayAccessibilityLabel(String str) {
        this.A05.setPlayAccessibilityLabel(str);
    }
}
