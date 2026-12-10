package com.facebook.ads.redexgen.core;

import android.text.TextUtils;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.MN */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC8405MN implements View.OnClickListener {
    public final /* synthetic */ C71661Z A00;
    public final /* synthetic */ C8216JF A01;
    public final /* synthetic */ C8406MO A02;
    public final /* synthetic */ InterfaceC8409MR A03;
    public final /* synthetic */ String A04;

    public ViewOnClickListenerC8405MN(C8406MO c8406mo, C8216JF c8216jf, InterfaceC8409MR interfaceC8409MR, String str, C71661Z c71661z) {
        this.A02 = c8406mo;
        this.A01 = c8216jf;
        this.A03 = interfaceC8409MR;
        this.A04 = str;
        this.A00 = c71661z;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            this.A01.A04(EnumC8215JE.A0A, null);
            if (this.A02.A02.A0O(this.A02.A03.A01(), true)) {
                this.A03.A9l(this.A04, this.A00);
            } else if (!TextUtils.isEmpty(this.A00.A00())) {
                C8322L2.A0M(new C8322L2(), this.A02.A03, AbstractC8325L5.A00(this.A00.A00()), this.A04);
            }
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
