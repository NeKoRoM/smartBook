package com.facebook.ads.redexgen.core;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.OP */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC8531OP implements View.OnClickListener {
    public final /* synthetic */ C8534OS A00;

    public ViewOnClickListenerC8531OP(C8534OS c8534os) {
        this.A00 = c8534os;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            this.A00.A04.ACc();
            if (this.A00.A00 != null) {
                AbstractC8385M3.A0L(this.A00.A00);
            }
            for (View view2 : this.A00.A06) {
                AbstractC8385M3.A0N(view2, 0);
            }
            AbstractC8385M3.A0J(this.A00);
            if (this.A00.A05 == null) {
                return;
            }
            AbstractC8385M3.A0N(this.A00.A05, 0);
            this.A00.A05.A0b(EnumC8684Qs.A02, 14);
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
