package com.facebook.ads.redexgen.core;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Z5 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9188Z5 implements InterfaceC7734B2 {
    public final C9182Yz A00 = new C9182Yz();
    public final C9181Yy A01 = new C9181Yy();
    public final InterfaceC7712Ag[] A02;

    public C9188Z5(InterfaceC7712Ag... interfaceC7712AgArr) {
        this.A02 = (InterfaceC7712Ag[]) Arrays.copyOf(interfaceC7712AgArr, interfaceC7712AgArr.length + 2);
        this.A02[interfaceC7712AgArr.length] = this.A00;
        this.A02[interfaceC7712AgArr.length + 1] = this.A01;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7734B2
    public final C7672A2 A3x(C7672A2 c7672a2) {
        this.A00.A0B(c7672a2.A02);
        return new C7672A2(this.A01.A01(c7672a2.A01), this.A01.A00(c7672a2.A00), c7672a2.A02);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7734B2
    public final InterfaceC7712Ag[] A6S() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7734B2
    public final long A7m(long j3) {
        return this.A01.A02(j3);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7734B2
    public final long A8O() {
        return this.A00.A0A();
    }
}
