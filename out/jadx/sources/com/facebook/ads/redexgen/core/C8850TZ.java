package com.facebook.ads.redexgen.core;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.TZ */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8850TZ extends FrameLayout implements InterfaceC8410MS {
    public static final RelativeLayout.LayoutParams A0B = new RelativeLayout.LayoutParams(-1, -1);
    public C74025Q A00;
    public Intent A01;
    public Bundle A02;
    public InterfaceC8410MS A03;
    public final AbstractC9379cD A04;
    public final AbstractC9379cD A05;
    public final C74025Q A06;
    public final C9237Zs A07;
    public final InterfaceC8208J7 A08;
    public final ViewOnSystemUiVisibilityChangeListenerC8372Lq A09;
    public final InterfaceC8409MR A0A;

    public C8850TZ(C9237Zs c9237Zs, InterfaceC8208J7 interfaceC8208J7, AbstractC9379cD abstractC9379cD, AbstractC9379cD abstractC9379cD2, InterfaceC8409MR interfaceC8409MR, C74025Q c74025q) {
        super(c9237Zs);
        this.A07 = c9237Zs;
        this.A08 = interfaceC8208J7;
        this.A05 = abstractC9379cD;
        this.A04 = abstractC9379cD2;
        this.A0A = interfaceC8409MR;
        this.A06 = c74025q;
        this.A09 = new ViewOnSystemUiVisibilityChangeListenerC8372Lq(this);
        this.A09.A05(EnumC8371Lp.A02);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C8949VA A05() {
        return new C8949VA(this.A07, this.A08, new C7942Ej(this.A06), this.A04, this.A04.A0m(), new C8944V5(), true);
    }

    private C76459a A06() {
        if (this.A04.A1P().A0E().A06() != null) {
            this.A05.A0y(this.A04.A1P().A0E().A06().A0M());
            this.A05.A0z(this.A04.A1P().A0E().A06().A0O());
        }
        C76459a c76459a = new C76459a(this.A07, new C8944V5(), this.A08, this.A05, new C74786f(this.A07), new C7942Ej(this.A06));
        c76459a.setVideoLeadingPlayableAdListener(new C8851Ta(this));
        return c76459a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A07() {
        if (this.A03 != null) {
            this.A03.onDestroy();
            if (this.A03 instanceof View) {
                removeView((View) this.A03);
            }
        }
    }

    private final void A08(Intent intent, Bundle bundle, C74025Q c74025q) {
        this.A03 = A06();
        this.A03.A9q(intent, bundle, c74025q);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8410MS
    public final void A9q(Intent intent, Bundle bundle, C74025Q c74025q) {
        this.A01 = intent;
        this.A02 = bundle;
        this.A00 = c74025q;
        this.A0A.A3q(this, A0B);
        A08(intent, bundle, c74025q);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8410MS
    public final void ACz(boolean z2) {
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8410MS
    public final void ADN(boolean z2) {
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8410MS
    public final void AFx(Bundle bundle) {
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8410MS
    public String getCurrentClientToken() {
        return this.A05.A1U();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8410MS
    public final boolean onActivityResult(int i3, int i4, Intent intent) {
        return false;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8410MS
    public final void onDestroy() {
    }

    public void setListener(InterfaceC8409MR interfaceC8409MR) {
    }
}
