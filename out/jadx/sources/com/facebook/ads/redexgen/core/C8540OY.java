package com.facebook.ads.redexgen.core;

import android.animation.AnimatorListenerAdapter;
import android.os.Handler;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.OY */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8540OY implements InterfaceC8685Qt {
    public View A00;
    public C8822T7 A01;
    public EnumC8697R5 A02;
    public boolean A03;
    public final Handler A04;
    public final AbstractC8799Sj A05;
    public final AbstractC8793Sd A06;
    public final AbstractC8741Rn A07;
    public final AbstractC8689Qx A08;
    public final boolean A09;
    public final boolean A0A;

    public C8540OY(View view, EnumC8697R5 enumC8697R5, boolean z2) {
        this(view, enumC8697R5, z2, false);
    }

    public C8540OY(View view, EnumC8697R5 enumC8697R5, boolean z2, boolean z3) {
        this.A06 = new AbstractC8793Sd() { // from class: com.facebook.ads.redexgen.X.8R
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.core.AbstractC76068x
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C76349P c76349p) {
                this.A00.A06(1, 0);
            }
        };
        this.A07 = new AbstractC8741Rn() { // from class: com.facebook.ads.redexgen.X.8Q
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.core.AbstractC76068x
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C8789SZ c8789sz) {
                if (!this.A00.A03) {
                    return;
                }
                if (this.A00.A02 == EnumC8697R5.A02 || this.A00.A09) {
                    this.A00.A02 = null;
                    this.A00.A05();
                } else {
                    this.A00.A06(0, 8);
                }
            }
        };
        this.A05 = new AbstractC8799Sj() { // from class: com.facebook.ads.redexgen.X.8P
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.core.AbstractC76068x
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C76369R c76369r) {
                if (this.A00.A02 == EnumC8697R5.A03) {
                    return;
                }
                this.A00.A00.setAlpha(1.0f);
                this.A00.A00.setVisibility(0);
            }
        };
        this.A08 = new C75658H(this);
        this.A03 = true;
        this.A04 = new Handler();
        this.A09 = z2;
        this.A0A = z3;
        A08(view, enumC8697R5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A05() {
        this.A00.animate().alpha(0.0f).setDuration(500L).setListener(new C8696R4(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A06(int i3, int i4) {
        this.A04.removeCallbacksAndMessages(null);
        this.A00.clearAnimation();
        this.A00.setAlpha(i3);
        this.A00.setVisibility(i4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A07(AnimatorListenerAdapter animatorListenerAdapter) {
        this.A00.setVisibility(0);
        this.A00.animate().alpha(1.0f).setDuration(500L).setListener(animatorListenerAdapter);
    }

    private final void A08(View view, EnumC8697R5 enumC8697R5) {
        this.A02 = enumC8697R5;
        this.A00 = view;
        this.A00.clearAnimation();
        if (enumC8697R5 == EnumC8697R5.A03) {
            this.A00.setAlpha(0.0f);
            this.A00.setVisibility(8);
        } else {
            this.A00.setAlpha(1.0f);
            this.A00.setVisibility(0);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8685Qt
    public final void A9r(C8822T7 c8822t7) {
        this.A01 = c8822t7;
        c8822t7.getEventBus().A03(this.A06, this.A07, this.A08, this.A05);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8685Qt
    public final void AHD(C8822T7 c8822t7) {
        A06(1, 0);
        c8822t7.getEventBus().A04(this.A05, this.A08, this.A07, this.A06);
        this.A01 = null;
    }
}
