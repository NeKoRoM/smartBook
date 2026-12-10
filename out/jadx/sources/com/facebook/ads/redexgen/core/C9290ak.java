package com.facebook.ads.redexgen.core;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ak */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9290ak implements InterfaceC738559 {
    public final /* synthetic */ AbstractC73644o A00;

    public C9290ak(AbstractC73644o abstractC73644o) {
        this.A00 = abstractC73644o;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC738559
    public final View A6k(int i3) {
        return this.A00.A0t(i3);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC738559
    public final int A6m(View view) {
        return this.A00.A0j(view) + ((C73654p) view.getLayoutParams()).bottomMargin;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC738559
    public final int A6n(View view) {
        return this.A00.A0o(view) - ((C73654p) view.getLayoutParams()).topMargin;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC738559
    public final int A7y() {
        return this.A00.A0X() - this.A00.A0d();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC738559
    public final int A7z() {
        return this.A00.A0g();
    }
}
