package com.facebook.ads.redexgen.core;

import android.animation.ValueAnimator;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.M9 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8391M9 implements InterfaceC8707RF {
    public ValueAnimator A00;
    public EnumC8706RE A01 = EnumC8706RE.A04;
    public final int A02;
    public final int A03;
    public final int A04;
    public final View A05;

    public C8391M9(View view, int i3, int i4, int i5) {
        this.A05 = view;
        this.A02 = i3;
        this.A04 = i4;
        this.A03 = i5;
    }

    private ValueAnimator A00(View view, int i3, int i4) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i3, i4);
        valueAnimatorOfInt.setDuration(this.A02);
        valueAnimatorOfInt.addUpdateListener(new C8716RO(this, view));
        return valueAnimatorOfInt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A04() {
        if (this.A00 != null) {
            this.A00.removeAllListeners();
            this.A00 = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A08(boolean z2) {
        if (z2) {
            this.A01 = EnumC8706RE.A05;
            this.A00 = A00(this.A05, this.A03, this.A04);
            this.A00.addListener(new C8715RN(this));
            this.A00.start();
            return;
        }
        this.A05.setTranslationY(this.A04);
        AbstractC8385M3.A0H(this.A05);
        this.A01 = EnumC8706RE.A04;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A09(boolean z2) {
        AbstractC8385M3.A0L(this.A05);
        if (z2) {
            this.A01 = EnumC8706RE.A03;
            this.A00 = A00(this.A05, this.A04, this.A03);
            this.A00.addListener(new C8714RM(this));
            this.A00.start();
            return;
        }
        this.A05.setTranslationY(this.A03);
        this.A01 = EnumC8706RE.A02;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8707RF
    public final void A3u(boolean z2, boolean z3) {
        if (z3) {
            A08(z2);
        } else {
            A09(z2);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8707RF
    public final EnumC8706RE A8Q() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8707RF
    public final void cancel() {
        if (this.A00 != null) {
            this.A00.cancel();
        }
    }
}
