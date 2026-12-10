package com.facebook.ads.redexgen.core;

import android.text.TextUtils;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ms */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC8436Ms implements View.OnClickListener {
    public final /* synthetic */ C71661Z A00;
    public final /* synthetic */ C8216JF A01;
    public final /* synthetic */ InterfaceC8409MR A02;
    public final /* synthetic */ C8437Mt A03;
    public final /* synthetic */ String A04;

    public ViewOnClickListenerC8436Ms(C8437Mt c8437Mt, C8216JF c8216jf, InterfaceC8409MR interfaceC8409MR, String str, C71661Z c71661z) {
        this.A03 = c8437Mt;
        this.A01 = c8216jf;
        this.A02 = interfaceC8409MR;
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
            if (this.A03.A01.A0O(this.A03.A02.A01(), true)) {
                this.A02.A9l(this.A04, this.A00);
            } else if (!TextUtils.isEmpty(this.A00.A00())) {
                C8322L2.A0M(new C8322L2(), this.A03.A02, AbstractC8325L5.A00(this.A00.A00()), this.A04);
            }
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }
}
