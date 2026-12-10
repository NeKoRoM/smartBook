package com.facebook.ads.redexgen.core;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2B */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC72042B {
    public static HandlerC72032A A00;
    public static final AtomicBoolean A01 = new AtomicBoolean();

    public static HandlerC72032A A00(C9236Zr c9236Zr) {
        if (A00 == null) {
            A00 = new HandlerC72032A(c9236Zr);
        }
        return A00;
    }

    public static void A01(C9236Zr c9236Zr) {
        if (AbstractC8190Ip.A0B(c9236Zr)) {
            A03(c9236Zr);
        }
    }

    public static void A02(C9236Zr c9236Zr) {
        if (AbstractC8190Ip.A0A(c9236Zr)) {
            A03(c9236Zr);
        }
    }

    public static void A03(C9236Zr c9236Zr) {
        if (A01.compareAndSet(false, true)) {
            ExecutorC8379Lx.A01.execute(new C9330bQ(c9236Zr));
        }
    }
}
