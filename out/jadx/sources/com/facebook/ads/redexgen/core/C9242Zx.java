package com.facebook.ads.redexgen.core;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zx */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9242Zx extends AbstractRunnableC8294KY {
    public static String[] A05 = {"peP5GJDM9me8QDpiMTE0HYbhk5UQvsuj", "UmJsGkUZcFFvxG21gGzKuNxtLbnsNH0B", "InCZKAYVJ2xyVT3RLHGk", "cxu83bHx4KSubY78z6WW", "55WyHuuOCemh1dLUozRA9kNqY", "hUMsj3tCoCX6inz1bILbzXUTN", "Ib1pT8H4oQaxudtz", "STVRCs5pIYaR1pHj"};
    public final /* synthetic */ InterfaceC74706X A00;
    public final /* synthetic */ C74716Y A01;
    public final /* synthetic */ C74786f A02;
    public final /* synthetic */ ArrayList A03;
    public final /* synthetic */ ArrayList A04;

    public C9242Zx(C74786f c74786f, ArrayList arrayList, C74716Y c74716y, InterfaceC74706X interfaceC74706X, ArrayList arrayList2) {
        this.A02 = c74786f;
        this.A03 = arrayList;
        this.A01 = c74716y;
        this.A00 = interfaceC74706X;
        this.A04 = arrayList2;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC8294KY
    public final void A06() {
        AtomicBoolean atomicBooleanA0D = C74786f.A0D(this.A03);
        if (this.A02.A04 instanceof C9237Zs) {
            C9237Zs c9237Zs = (C9237Zs) this.A02.A04;
            if (this.A01.A00 == -1) {
                boolean z2 = atomicBooleanA0D.get();
                String[] strArr = A05;
                if (strArr[6].length() == strArr[7].length()) {
                    String[] strArr2 = A05;
                    strArr2[3] = "VVOoEaVD2AhQqE2eihnl";
                    strArr2[2] = "7KTPepw5ZZxiUEMCto3C";
                    if (z2) {
                        c9237Zs.A0E().A4U(C8376Lu.A01(this.A02.A00));
                    } else {
                        c9237Zs.A0E().A4S(C8376Lu.A01(this.A02.A00));
                    }
                }
                throw new RuntimeException();
            }
            if (atomicBooleanA0D.get()) {
                InterfaceC70980S interfaceC70980SA0E = c9237Zs.A0E();
                long jA01 = C8376Lu.A01(this.A02.A00);
                C74716Y c74716y = this.A01;
                String[] strArr3 = A05;
                if (strArr3[4].length() == strArr3[5].length()) {
                    String[] strArr4 = A05;
                    strArr4[4] = "xsAs6ZK2AKeTr6tr707KlGvOM";
                    strArr4[5] = "GxI5mwrGpMJ9ldsuxbhmmAcT7";
                    interfaceC70980SA0E.A4V(jA01, c74716y.A00);
                }
                throw new RuntimeException();
            }
            c9237Zs.A0E().A4T(C8376Lu.A01(this.A02.A00), this.A01.A00);
        }
        this.A02.A02.post(new C9243Zy(this, atomicBooleanA0D));
        C74786f.A0D(this.A04);
    }
}
