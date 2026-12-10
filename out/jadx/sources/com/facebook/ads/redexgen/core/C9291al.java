package com.facebook.ads.redexgen.core;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.al */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9291al implements InterfaceC738559 {
    public final /* synthetic */ AbstractC73644o A00;

    public C9291al(AbstractC73644o abstractC73644o) {
        this.A00 = abstractC73644o;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC738559
    public final View A6k(int i3) {
        return this.A00.A0t(i3);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC738559
    public final int A6m(View view) {
        return this.A00.A0n(view) + ((C73654p) view.getLayoutParams()).rightMargin;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC738559
    public final int A6n(View view) {
        return this.A00.A0k(view) - ((C73654p) view.getLayoutParams()).leftMargin;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC738559
    public final int A7y() {
        return this.A00.A0h() - this.A00.A0f();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC738559
    public final int A7z() {
        return this.A00.A0e();
    }
}
