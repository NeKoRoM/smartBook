package com.facebook.ads.redexgen.core;

import android.graphics.Rect;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wc */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9038Wc {
    public static String[] A02 = {"P6MYZTOvDAaFen8GvswQ7TN6uAA4LWVv", "hYZBnkN7eg3Goj1fCi2fLRcc1xaBLP0T", "hgTfm2gsKyXruwHhjUk", "Xl5p6SNgJSz0NngEgDitAc249tQNQ8ta", "gXDmJbn0MXLGD1TV1woO3x4WUye", "irvXIfdrm7YhWQVUx8qen3XIyPBMomv3", "r42H5ZZ7hG", "IBnhtff"};
    public final Rect A00 = new Rect();
    public final Rect A01 = new Rect();

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.do != com.instagram.common.viewpoint.core.ViewpointData<com.facebook.ads.internal.impressionsecondchannel.model.Impression, com.facebook.ads.internal.impressionsecondchannel.state.ImpressionState> */
    public static boolean A00(C9467do<C8194It, C8199Iy> c9467do) {
        if (c9467do.A03.A05()) {
            return c9467do.A04.A07();
        }
        if (!c9467do.A03.A06()) {
            return true;
        }
        return c9467do.A04.A06();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0070  */
    /* JADX WARN: Code duplicated, block: B:24:0x0084  */
    /* JADX WARN: Code duplicated, block: B:30:0x009d  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:34:0x00aa  */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.do != com.instagram.common.viewpoint.core.ViewpointData<com.facebook.ads.internal.impressionsecondchannel.model.Impression, com.facebook.ads.internal.impressionsecondchannel.state.ImpressionState> */
    private boolean A01(C9467do<C8194It, C8199Iy> c9467do, InterfaceC9456dd interfaceC9456dd) {
        boolean z2;
        int i3;
        int i4;
        float fA8k = -1.0f;
        try {
            fA8k = interfaceC9456dd.A8k(c9467do);
        } catch (IllegalStateException unused) {
        }
        if (A02[6].length() == 7) {
            throw new RuntimeException();
        }
        A02[5] = "l0GJDJ6h98NWCV6pJLy8cxtVoo076bMe";
        if (fA8k > 0.0f && A00(c9467do)) {
            return true;
        }
        if (c9467do.A03.A00().getGlobalVisibleRect(this.A01) && this.A01.bottom - this.A01.top > 0 && A00(c9467do)) {
            return true;
        }
        interfaceC9456dd.A8j(this.A00);
        if (A02[2].length() != 2) {
            A02[2] = "WH3ZGQ";
            interfaceC9456dd.A7W(c9467do, this.A01);
            if (this.A00.bottom - this.A00.top > 0) {
                i3 = this.A01.bottom;
                i4 = this.A00.top;
                if (A02[7].length() != 7) {
                    throw new RuntimeException();
                }
                A02[1] = "8dStYXDidh9UFB7oEkGa7ohf6JNszk5F";
                z2 = i3 - i4 > 0;
            }
            return !z2 && A00(c9467do);
        }
        interfaceC9456dd.A7W(c9467do, this.A01);
        if (this.A00.bottom - this.A00.top > 0) {
            i3 = this.A01.bottom;
            i4 = this.A00.top;
            if (A02[7].length() != 7) {
                throw new RuntimeException();
            }
            A02[1] = "8dStYXDidh9UFB7oEkGa7ohf6JNszk5F";
            if (i3 - i4 > 0) {
            }
        }
        if (z2) {
        }
        if (z2) {
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.do != com.instagram.common.viewpoint.core.ViewpointData<com.facebook.ads.internal.impressionsecondchannel.model.Impression, com.facebook.ads.internal.impressionsecondchannel.state.ImpressionState> */
    public final void A02(C9467do<C8194It, C8199Iy> c9467do, InterfaceC9456dd interfaceC9456dd) {
        if (c9467do.A04.A04() && A01(c9467do, interfaceC9456dd)) {
            c9467do.A04.A01();
            c9467do.A03.A02().AAQ(c9467do.A03.A03(), c9467do.A03.A04());
        }
        if (c9467do.A04.A05() && C8187Im.A1b(c9467do.A03.A01())) {
            c9467do.A04.A02();
            c9467do.A03.A02().AA8(c9467do.A03.A03(), c9467do.A03.A04());
        }
    }
}
