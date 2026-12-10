package com.facebook.ads.redexgen.core;

import android.view.ViewGroup;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.TJ */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8834TJ extends AbstractC73524c<C8832TH> {
    public final int A00;
    public final C9237Zs A01;
    public final ViewOnClickListenerC8921Ui A02;
    public final List<String> A03;

    public C8834TJ(C9237Zs c9237Zs, List<String> screenshotUrls, int i3, ViewOnClickListenerC8921Ui viewOnClickListenerC8921Ui) {
        this.A03 = screenshotUrls;
        this.A00 = i3;
        this.A01 = c9237Zs;
        this.A02 = viewOnClickListenerC8921Ui;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.AbstractC73524c
    /* JADX INFO: renamed from: A02, reason: merged with bridge method [inline-methods] */
    public final C8832TH A0C(ViewGroup viewGroup, int i3) {
        C8833TI c8833ti = new C8833TI(this.A01);
        if (C8187Im.A17(this.A01)) {
            c8833ti.setOnClickListener(new ViewOnClickListenerC8667Qb(this));
        }
        return new C8832TH(c8833ti);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.AbstractC73524c
    /* JADX INFO: renamed from: A03, reason: merged with bridge method [inline-methods] */
    public final void A0D(C8832TH c8832th, int i3) {
        String str = this.A03.get(i3);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -1);
        int startSpacing = this.A00 * 4;
        if (i3 != 0) {
            startSpacing = this.A00;
        }
        marginLayoutParams.setMargins(startSpacing, 0, i3 >= A0E() + (-1) ? this.A00 * 4 : this.A00, 0);
        c8832th.A0j().setLayoutParams(marginLayoutParams);
        c8832th.A0j().A00(str);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC73524c
    public final int A0E() {
        return this.A03.size();
    }
}
