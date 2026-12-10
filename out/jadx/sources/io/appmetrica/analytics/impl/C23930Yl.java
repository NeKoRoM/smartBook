package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Yl */
/* JADX INFO: loaded from: classes.dex */
public final class C23930Yl extends AbstractC23506H4 {

    /* JADX INFO: renamed from: g */
    public final InterfaceC23524Hm f164230g;

    public C23930Yl(@NonNull String str, @NonNull String str2, @NonNull InterfaceC23524Hm interfaceC23524Hm, @NonNull InterfaceC24352on interfaceC24352on, @NonNull AbstractC23743R2 abstractC23743R2) {
        super(0, str, str2, interfaceC24352on, abstractC23743R2);
        this.f164230g = interfaceC23524Hm;
    }

    @Override // io.appmetrica.analytics.impl.AbstractC23506H4
    /* JADX INFO: renamed from: a */
    public final void mo143946a(@NonNull C24007bn c24007bn) {
        String str = (String) this.f164230g.mo144229a((String) this.f163332f);
        c24007bn.f164449d.f164612a = str == null ? new byte[0] : str.getBytes();
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: h */
    public final InterfaceC23524Hm m144799h() {
        return this.f164230g;
    }
}
