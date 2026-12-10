package com.facebook.ads.redexgen.core;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.RA */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC8702RA implements View.OnClickListener {
    public final /* synthetic */ C75087G A00;

    public ViewOnClickListenerC8702RA(C75087G c75087g) {
        this.A00 = c75087g;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
        }
        try {
            if (this.A00.getVideoView() != null) {
                if (this.A00.A02 != null) {
                    this.A00.A02.A04(EnumC8215JE.A0v, null);
                }
                this.A00.A01.A0E().A3R();
                switch (this.A00.getVideoView().getState()) {
                    case A07:
                    case A04:
                    case A05:
                    case A06:
                        this.A00.getVideoView().A0b(EnumC8684Qs.A04, 12);
                        break;
                    case A0A:
                        this.A00.getVideoView().A0e(true, 8);
                        break;
                    default:
                        break;
                }
            }
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
