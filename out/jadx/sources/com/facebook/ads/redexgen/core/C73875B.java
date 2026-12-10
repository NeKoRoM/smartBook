package com.facebook.ads.redexgen.core;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5B */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C73875B {
    public C738458 A00 = new C738458();
    public final InterfaceC738559 A01;

    public C73875B(InterfaceC738559 interfaceC738559) {
        this.A01 = interfaceC738559;
    }

    public final View A00(int i3, int i4, int i5, int i6) {
        int iA7z = this.A01.A7z();
        int next = this.A01.A7y();
        int childEnd = i4 > i3 ? 1 : -1;
        View view = null;
        while (i3 != i4) {
            View viewA6k = this.A01.A6k(i3);
            int iA6n = this.A01.A6n(viewA6k);
            int i7 = this.A01.A6m(viewA6k);
            this.A00.A03(iA7z, next, iA6n, i7);
            if (i5 != 0) {
                this.A00.A01();
                this.A00.A02(i5);
                if (this.A00.A04()) {
                    return viewA6k;
                }
            }
            if (i6 != 0) {
                this.A00.A01();
                this.A00.A02(i6);
                if (this.A00.A04()) {
                    view = viewA6k;
                }
            }
            i3 += childEnd;
        }
        return view;
    }
}
