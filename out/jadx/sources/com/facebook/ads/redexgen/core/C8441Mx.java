package com.facebook.ads.redexgen.core;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.os.Handler;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Mx */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8441Mx implements InterfaceC8707RF {
    public TransitionDrawable A00;
    public TransitionDrawable A01;
    public final int A03;
    public final Drawable A04;
    public final Drawable A05;
    public final View A07;
    public final Handler A06 = new Handler();
    public EnumC8706RE A02 = EnumC8706RE.A04;

    public C8441Mx(View view, int i3, Drawable drawable, Drawable drawable2) {
        this.A03 = i3;
        this.A07 = view;
        this.A05 = drawable;
        this.A04 = drawable2;
        this.A01 = new TransitionDrawable(new Drawable[]{drawable, drawable2});
        this.A01.setCrossFadeEnabled(true);
        this.A00 = new TransitionDrawable(new Drawable[]{drawable2, drawable});
        this.A00.setCrossFadeEnabled(true);
        AbstractC8385M3.A0S(this.A07, this.A01);
    }

    private void A04(boolean z2) {
        this.A06.removeCallbacksAndMessages(null);
        if (z2) {
            this.A02 = EnumC8706RE.A05;
            AbstractC8385M3.A0S(this.A07, this.A00);
            this.A00.startTransition(this.A03);
            this.A06.postDelayed(new C8442My(this), this.A03);
            return;
        }
        AbstractC8385M3.A0S(this.A07, this.A05);
        this.A02 = EnumC8706RE.A04;
    }

    private void A05(boolean z2) {
        this.A06.removeCallbacksAndMessages(null);
        if (z2) {
            this.A02 = EnumC8706RE.A03;
            AbstractC8385M3.A0S(this.A07, this.A01);
            this.A01.startTransition(this.A03);
            this.A06.postDelayed(new C8444N0(this), this.A03);
            return;
        }
        AbstractC8385M3.A0S(this.A07, this.A04);
        this.A02 = EnumC8706RE.A02;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8707RF
    public final void A3u(boolean z2, boolean z3) {
        if (z3) {
            A04(z2);
        } else {
            A05(z2);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8707RF
    public final EnumC8706RE A8Q() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8707RF
    public final void cancel() {
        EnumC8706RE enumC8706RE;
        this.A06.removeCallbacksAndMessages(null);
        this.A01.resetTransition();
        this.A00.resetTransition();
        if (this.A02 == EnumC8706RE.A03) {
            enumC8706RE = EnumC8706RE.A04;
        } else {
            enumC8706RE = EnumC8706RE.A02;
        }
        this.A02 = enumC8706RE;
    }
}
