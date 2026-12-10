package com.facebook.ads.redexgen.core;

import android.widget.LinearLayout;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.KW */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC8292KW extends LinearLayout {
    public static final AtomicBoolean A00 = new AtomicBoolean();
    public static final AtomicReference<InterfaceC8284KO> A01 = new AtomicReference<>();

    public static void A00(boolean z2, InterfaceC8284KO interfaceC8284KO) {
        A00.set(z2);
        A01.set(interfaceC8284KO);
    }
}
