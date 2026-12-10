package com.facebook.ads.redexgen.core;

import android.content.Context;
import android.content.ContextWrapper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7j */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C75317j extends ContextWrapper {
    public final InterfaceC75337l A00;
    public final AtomicReference<String> A01;

    public C75317j(Context context, InterfaceC75337l interfaceC75337l) {
        super(context.getApplicationContext());
        this.A01 = new AtomicReference<>();
        this.A00 = interfaceC75337l;
    }

    public final InterfaceC74826j A00() {
        return this.A00.A6j();
    }

    public final C9236Zr A01() {
        return this.A00.A8F(this);
    }

    public final InterfaceC75327k A02() {
        return this.A00.A6Y(this);
    }

    public final InterfaceC75347m A03() {
        return this.A00.A7J(this);
    }

    public final InterfaceC75367o A04() {
        return this.A00.A8E(this);
    }

    public final InterfaceC75377p A05() {
        return this.A00.A8U();
    }

    public final InterfaceC754880 A06() {
        return this.A00.A77(this);
    }

    public final InterfaceC75618D A07() {
        return this.A00.A79(this);
    }

    public final C75908h A08() {
        return this.A00.A8M();
    }

    public final InterfaceC8208J7 A09() {
        return this.A00.A6H(A01());
    }

    public final InterfaceC8220JJ A0A() {
        return this.A00.A8G(A01());
    }

    public final String A0B() {
        return this.A01.get();
    }

    public final void A0C(String str) {
        this.A01.set(str);
    }
}
