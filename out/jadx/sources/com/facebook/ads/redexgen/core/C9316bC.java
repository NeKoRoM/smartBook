package com.facebook.ads.redexgen.core;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bC */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9316bC implements InterfaceC72352g {
    public final RectF A00 = new RectF();

    private C72382j A00(Context context, ColorStateList colorStateList, float f3, float f4, float f5) {
        return new C72382j(context.getResources(), colorStateList, f3, f4, f5);
    }

    private C72382j A01(InterfaceC72342f interfaceC72342f) {
        return (C72382j) interfaceC72342f.A6h();
    }

    public final void A02(InterfaceC72342f interfaceC72342f) {
        Rect rect = new Rect();
        A01(interfaceC72342f).A0K(rect);
        interfaceC72342f.AGX((int) Math.ceil(A7q(interfaceC72342f)), (int) Math.ceil(A7p(interfaceC72342f)));
        interfaceC72342f.AGe(rect.left, rect.top, rect.right, rect.bottom);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC72352g
    public final ColorStateList A6U(InterfaceC72342f interfaceC72342f) {
        return A01(interfaceC72342f).A0F();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC72352g
    public final float A7H(InterfaceC72342f interfaceC72342f) {
        return A01(interfaceC72342f).A0E();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC72352g
    public final float A7k(InterfaceC72342f interfaceC72342f) {
        return A01(interfaceC72342f).A0B();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC72352g
    public final float A7p(InterfaceC72342f interfaceC72342f) {
        return A01(interfaceC72342f).A0C();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC72352g
    public final float A7q(InterfaceC72342f interfaceC72342f) {
        return A01(interfaceC72342f).A0D();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC72352g
    public final float A8A(InterfaceC72342f interfaceC72342f) {
        return A01(interfaceC72342f).A0A();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC72352g
    public void A9G() {
        C72382j.A0G = new C9317bD(this);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC72352g
    public final void A9H(InterfaceC72342f interfaceC72342f, Context context, ColorStateList colorStateList, float f3, float f4, float f5) {
        C72382j c72382jA00 = A00(context, colorStateList, f3, f4, f5);
        c72382jA00.A0L(interfaceC72342f.A89());
        interfaceC72342f.AGK(c72382jA00);
        A02(interfaceC72342f);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC72352g
    public final void ABY(InterfaceC72342f interfaceC72342f) {
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC72352g
    public final void ADD(InterfaceC72342f interfaceC72342f) {
        A01(interfaceC72342f).A0L(interfaceC72342f.A89());
        A02(interfaceC72342f);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC72352g
    public final void AGJ(InterfaceC72342f interfaceC72342f, ColorStateList colorStateList) {
        A01(interfaceC72342f).A0J(colorStateList);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC72352g
    public final void AGP(InterfaceC72342f interfaceC72342f, float f3) {
        A01(interfaceC72342f).A0I(f3);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC72352g
    public final void AGW(InterfaceC72342f interfaceC72342f, float f3) {
        A01(interfaceC72342f).A0H(f3);
        A02(interfaceC72342f);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC72352g
    public final void AGc(InterfaceC72342f interfaceC72342f, float f3) {
        A01(interfaceC72342f).A0G(f3);
        A02(interfaceC72342f);
    }
}
