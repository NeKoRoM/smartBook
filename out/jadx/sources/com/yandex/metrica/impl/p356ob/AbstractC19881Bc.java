package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Bc */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC19881Bc<T> implements InterfaceC21129xc<T> {

    /* JADX INFO: renamed from: a */
    @NonNull
    private InterfaceExecutorC21005sn f144884a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private volatile Runnable f144885b;

    public AbstractC19881Bc(@NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn) {
        this.f144884a = interfaceExecutorC21005sn;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21129xc
    /* JADX INFO: renamed from: a */
    public void mo130101a() {
        Runnable runnable = this.f144885b;
        if (runnable != null) {
            ((C20978rn) this.f144884a).m132897a(runnable);
            this.f144885b = null;
        }
    }

    /* JADX INFO: renamed from: a */
    void m130102a(@NonNull Runnable runnable, long j3) {
        ((C20978rn) this.f144884a).m132899a(runnable, j3, TimeUnit.SECONDS);
        this.f144885b = runnable;
    }
}
