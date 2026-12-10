package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.dm */
/* JADX INFO: loaded from: classes8.dex */
public final class C24060dm implements InterfaceC23524Hm {

    /* JADX INFO: renamed from: a */
    public final InterfaceC23524Hm f164609a;

    /* JADX INFO: renamed from: b */
    public final Object f164610b;

    public C24060dm(@NonNull InterfaceC23524Hm interfaceC23524Hm, @Nullable Object obj) {
        this.f164609a = interfaceC23524Hm;
        this.f164610b = obj;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23524Hm
    @Nullable
    /* JADX INFO: renamed from: a */
    public final Object mo144229a(@Nullable Object obj) {
        return obj != this.f164609a.mo144229a(obj) ? this.f164610b : obj;
    }
}
