package com.facebook.ads.redexgen.core;

import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.KQ */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC8286KQ {
    public static final Set<Object> A00 = Collections.newSetFromMap(new WeakHashMap());
    public static final AtomicBoolean A01 = new AtomicBoolean(true);
    public static final AtomicReference<InterfaceC8284KO> A02 = new AtomicReference<>();

    public static void A00(Throwable th, Object obj) throws Throwable {
        if (A01.get()) {
            A00.add(obj);
            AbstractC8301Kf.A00().A9s(3306, th);
            InterfaceC8284KO contextRepairHelper = A02.get();
            if (contextRepairHelper != null) {
                contextRepairHelper.AFg(th, obj);
                return;
            }
            return;
        }
        throw th;
    }

    public static void A01(boolean z2, InterfaceC8284KO interfaceC8284KO) {
        A01.set(z2);
        A02.set(interfaceC8284KO);
    }

    public static boolean A02(Object obj) {
        return A00.contains(obj);
    }
}
