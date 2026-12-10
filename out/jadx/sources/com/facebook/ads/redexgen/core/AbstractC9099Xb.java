package com.facebook.ads.redexgen.core;

import android.os.Handler;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xb */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC9099Xb implements InterfaceC7954Ev {
    public InterfaceC9194ZB A00;
    public AbstractC7692AM A01;
    public Object A02;
    public final ArrayList<InterfaceC7953Eu> A04 = new ArrayList<>(1);
    public final C7965F6 A03 = new C7965F6();

    public abstract void A02();

    public abstract void A03(InterfaceC9194ZB interfaceC9194ZB, boolean z2);

    public final C7965F6 A00(C7952Et c7952Et) {
        return this.A03.A02(0, c7952Et, 0L);
    }

    public final void A01(AbstractC7692AM abstractC7692AM, Object obj) {
        this.A01 = abstractC7692AM;
        this.A02 = obj;
        Iterator<InterfaceC7953Eu> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().ADd(this, abstractC7692AM, obj);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7954Ev
    public final void A3k(Handler handler, InterfaceC7968F9 interfaceC7968F9) {
        this.A03.A07(handler, interfaceC7968F9);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7954Ev
    public final void AEa(InterfaceC9194ZB interfaceC9194ZB, boolean z2, InterfaceC7953Eu interfaceC7953Eu) {
        AbstractC8120Hf.A03(this.A00 == null || this.A00 == interfaceC9194ZB);
        this.A04.add(interfaceC7953Eu);
        if (this.A00 == null) {
            this.A00 = interfaceC9194ZB;
            A03(interfaceC9194ZB, z2);
        } else {
            if (this.A01 == null) {
                return;
            }
            interfaceC7953Eu.ADd(this, this.A01, this.A02);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7954Ev
    public final void AF4(InterfaceC7953Eu interfaceC7953Eu) {
        this.A04.remove(interfaceC7953Eu);
        if (this.A04.isEmpty()) {
            this.A00 = null;
            this.A01 = null;
            this.A02 = null;
            A02();
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7954Ev
    public final void AFa(InterfaceC7968F9 interfaceC7968F9) {
        this.A03.A0D(interfaceC7968F9);
    }
}
