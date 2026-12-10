package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.hf */
/* JADX INFO: loaded from: classes14.dex */
public final class C24160hf implements InterfaceC24352on {
    @Override // io.appmetrica.analytics.impl.InterfaceC24352on
    /* JADX INFO: renamed from: a */
    public final C24300mn mo143960a(Object obj) {
        Integer num = (Integer) obj;
        if (num == null || num.intValue() > 0) {
            return new C24300mn(this, true, "");
        }
        return new C24300mn(this, false, "Invalid quantity value " + num);
    }
}
