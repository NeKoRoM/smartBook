package com.facebook.ads.redexgen.core;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cc */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9404cc implements InterfaceC8594PQ {
    public final /* synthetic */ C8040GL A00;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.core.InterfaceC8594PQ
    public final void A9k() {
        String strA00 = this.A00.A03.A1S().A00();
        if (TextUtils.isEmpty(strA00)) {
            return;
        }
        C8322L2.A0M(new C8322L2(), this.A00.A04, AbstractC8325L5.A00(strA00), this.A00.A6r());
    }

    public C9404cc(C8040GL c8040gl) {
        this.A00 = c8040gl;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8594PQ
    public final void ABp(C7755BN c7755bn) {
        new Handler(Looper.getMainLooper()).postDelayed(new C9405cd(this, c7755bn), 1L);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8594PQ
    public final void AC4() {
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8594PQ
    public final void ADo(View view, MotionEvent motionEvent) {
    }
}
