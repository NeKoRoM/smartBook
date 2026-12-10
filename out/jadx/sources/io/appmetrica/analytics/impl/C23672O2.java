package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.O2 */
/* JADX INFO: loaded from: classes.dex */
public final class C23672O2 implements InterfaceC24352on {
    @Override // io.appmetrica.analytics.impl.InterfaceC24352on
    /* JADX INFO: renamed from: a */
    public final C24300mn mo143960a(Object obj) {
        C24007bn[] c24007bnArr = ((C24087en) obj).f164757a;
        return (c24007bnArr == null || c24007bnArr.length == 0) ? new C24300mn(this, false, "attributes list is empty") : new C24300mn(this, true, "");
    }
}
