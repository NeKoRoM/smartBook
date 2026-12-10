package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.On */
/* JADX INFO: loaded from: classes13.dex */
public class C20217On<T> implements InterfaceC20242Pn<T> {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final InterfaceC20242Pn<T> f145846a;

    public C20217On(@NonNull InterfaceC20242Pn<T> interfaceC20242Pn, @Nullable T t2) {
        this.f145846a = interfaceC20242Pn;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20242Pn
    @Nullable
    /* JADX INFO: renamed from: a */
    public T mo130191a(@Nullable T t2) {
        return t2 != this.f145846a.mo130191a(t2) ? "<truncated data was not sent, see METRIKALIB-4568>" : t2;
    }
}
