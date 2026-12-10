package com.facebook.ads.redexgen.core;

import android.os.Bundle;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9S */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C76379S extends C8804So {
    public static String[] A0F = {"r3hDWnB1R9y4pEiKAURNp99h2b", "kj3t6dP2tWSOfb61zMSBvgjhGLqlygll", "", "sX8uIgx32JWe8q5WuLHBMtkPG7d", "ZlH8xHdCAMZsgB23qoj", "6lejLSjHGD", "XsRzuVWfX96s5Dei3zwO9zjz9s6FXTfu", "pCK0u"};
    public int A00;
    public C8674Qi A01;
    public boolean A02;
    public final AbstractC76068x<C76369R> A03;
    public final AbstractC76068x<C76349P> A04;
    public final AbstractC76068x<C8789SZ> A05;
    public final AbstractC76068x<C76339O> A06;
    public final AbstractC76068x<C8698R6> A07;
    public final AbstractC76068x<C8692R0> A08;
    public final AbstractC76068x<C8691Qz> A09;
    public final AbstractC76068x<C8656QQ> A0A;
    public final AbstractC76068x<C8655QP> A0B;
    public final C8822T7 A0C;
    public final AbstractC8701R9 A0D;
    public final AbstractC8671Qf A0E;

    public C76379S(C9237Zs c9237Zs, InterfaceC8208J7 interfaceC8208J7, C8822T7 c8822t7, String str) {
        this(c9237Zs, interfaceC8208J7, c8822t7, str, 0, 0, false, null, null);
    }

    public C76379S(C9237Zs c9237Zs, InterfaceC8208J7 interfaceC8208J7, C8822T7 c8822t7, String str, int i3, int i4, boolean z2, Bundle bundle, Map<String, String> map) {
        super(c9237Zs, interfaceC8208J7, c8822t7, str, !c8822t7.A0i(), i3, i4, z2, bundle, map, new C8803Sn(c9237Zs, c8822t7));
        this.A0E = new AbstractC8671Qf() { // from class: com.facebook.ads.redexgen.X.9T
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.core.AbstractC76068x
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C8688Qw c8688Qw) {
                this.A00.A0e();
            }
        };
        this.A08 = new C8814Sy(this);
        this.A04 = new C8813Sx(this);
        this.A05 = new C8812Sw(this);
        this.A06 = new C8811Sv(this);
        this.A03 = new C8810Su(this);
        this.A07 = new C8809St(this);
        this.A0A = new C8808Ss(this);
        this.A0B = new C8807Sr(this);
        this.A09 = new C8821T6(this);
        this.A0D = new AbstractC8701R9() { // from class: com.facebook.ads.redexgen.X.9U
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.core.AbstractC76068x
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C8734Rg c8734Rg) {
                this.A00.A00 = this.A00.A0C.getDuration();
            }
        };
        this.A02 = false;
        this.A0C = c8822t7;
        this.A0C.getEventBus().A03(this.A0E, this.A06, this.A08, this.A05, this.A04, this.A03, this.A07, this.A0A, this.A0B, this.A0D, this.A09);
        if (C8187Im.A2h(c9237Zs)) {
            this.A01 = new C8674Qi(c8822t7, str, null);
        }
    }

    public C76379S(C9237Zs c9237Zs, InterfaceC8208J7 interfaceC8208J7, C8822T7 c8822t7, String str, Bundle bundle, Map<String, String> extraParams) {
        this(c9237Zs, interfaceC8208J7, c8822t7, str, 0, 0, false, bundle, extraParams);
    }

    @Override // com.facebook.ads.redexgen.core.C8804So
    public final void A0m(EnumC8678Qm enumC8678Qm, Map<String, String> map) {
        super.A0m(enumC8678Qm, map);
        if (this.A01 != null && enumC8678Qm == EnumC8678Qm.A09) {
            Map<String, String> params = this.A01.A05();
            String[] strArr = A0F;
            if (strArr[0].length() == strArr[3].length()) {
                throw new RuntimeException();
            }
            A0F[2] = "tc9";
            map.putAll(params);
        }
    }

    public final void A0o() {
        C8815Sz c8815Sz = new C8815Sz(this);
        if (this.A0C.A0m()) {
            ExecutorC8379Lx.A00(c8815Sz);
            return;
        }
        C8822T7 c8822t7 = this.A0C;
        String[] strArr = A0F;
        if (strArr[4].length() == strArr[6].length()) {
            throw new RuntimeException();
        }
        A0F[1] = "nFCp2DExxe9bklz52WjNRol8ULAuMoj6";
        c8822t7.getStateHandler().post(c8815Sz);
    }
}
