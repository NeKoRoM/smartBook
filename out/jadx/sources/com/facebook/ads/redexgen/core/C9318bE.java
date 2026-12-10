package com.facebook.ads.redexgen.core;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bE */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9318bE implements InterfaceC72352g {
    private C72362h A00(InterfaceC72342f interfaceC72342f) {
        return (C72362h) interfaceC72342f.A6h();
    }

    public final void A01(InterfaceC72342f interfaceC72342f) {
        if (!interfaceC72342f.A8e()) {
            interfaceC72342f.AGe(0, 0, 0, 0);
            return;
        }
        float fA7k = A7k(interfaceC72342f);
        float fA8A = A8A(interfaceC72342f);
        float elevation = C72382j.A00(fA7k, fA8A, interfaceC72342f.A89());
        int vPadding = (int) Math.ceil(elevation);
        float elevation2 = C72382j.A01(fA7k, fA8A, interfaceC72342f.A89());
        int iCeil = (int) Math.ceil(elevation2);
        interfaceC72342f.AGe(vPadding, iCeil, vPadding, iCeil);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC72352g
    public final ColorStateList A6U(InterfaceC72342f interfaceC72342f) {
        return A00(interfaceC72342f).A05();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC72352g
    public final float A7H(InterfaceC72342f interfaceC72342f) {
        return interfaceC72342f.A6i().getElevation();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC72352g
    public final float A7k(InterfaceC72342f interfaceC72342f) {
        return A00(interfaceC72342f).A03();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC72352g
    public final float A7p(InterfaceC72342f interfaceC72342f) {
        return A8A(interfaceC72342f) * 2.0f;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC72352g
    public final float A7q(InterfaceC72342f interfaceC72342f) {
        return A8A(interfaceC72342f) * 2.0f;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC72352g
    public final float A8A(InterfaceC72342f interfaceC72342f) {
        return A00(interfaceC72342f).A04();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC72352g
    public final void A9G() {
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC72352g
    public final void A9H(InterfaceC72342f interfaceC72342f, Context context, ColorStateList colorStateList, float f3, float f4, float f5) {
        C72362h background = new C72362h(colorStateList, f3);
        interfaceC72342f.AGK(background);
        View view = interfaceC72342f.A6i();
        view.setClipToOutline(true);
        view.setElevation(f4);
        AGW(interfaceC72342f, f5);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC72352g
    public final void ABY(InterfaceC72342f interfaceC72342f) {
        AGW(interfaceC72342f, A7k(interfaceC72342f));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC72352g
    public final void ADD(InterfaceC72342f interfaceC72342f) {
        AGW(interfaceC72342f, A7k(interfaceC72342f));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC72352g
    public final void AGJ(InterfaceC72342f interfaceC72342f, ColorStateList colorStateList) {
        A00(interfaceC72342f).A08(colorStateList);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC72352g
    public final void AGP(InterfaceC72342f interfaceC72342f, float f3) {
        interfaceC72342f.A6i().setElevation(f3);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC72352g
    public final void AGW(InterfaceC72342f interfaceC72342f, float f3) {
        A00(interfaceC72342f).A07(f3, interfaceC72342f.A8e(), interfaceC72342f.A89());
        A01(interfaceC72342f);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC72352g
    public final void AGc(InterfaceC72342f interfaceC72342f, float f3) {
        A00(interfaceC72342f).A06(f3);
    }
}
