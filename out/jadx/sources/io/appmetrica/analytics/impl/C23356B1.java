package io.appmetrica.analytics.impl;

import android.content.Intent;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.B1 */
/* JADX INFO: loaded from: classes7.dex */
public final class C23356B1 implements InterfaceC23599L1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C23381C1 f162984a;

    public C23356B1(C23381C1 c23381c1) {
        this.f162984a = c23381c1;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23599L1
    /* JADX INFO: renamed from: a */
    public final void mo143969a(Intent intent) {
        this.f162984a.getClass();
        C24235ka.f165164C.m145387s().m145888a(AbstractC23995bb.m144930e(intent.getStringExtra("screen_size")));
    }
}
