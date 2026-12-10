package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Cd */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AbstractC19907Cd<T> implements InterfaceC20994sc<T> {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20270R2 f144939a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final InterfaceC20206Oc f144940b;

    public AbstractC19907Cd(@NonNull InterfaceC20206Oc interfaceC20206Oc, @NonNull C20270R2 c20270r2) {
        this.f144940b = interfaceC20206Oc;
        this.f144939a = c20270r2;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    protected abstract String mo130141a();

    /* JADX INFO: renamed from: a */
    protected boolean m130142a(long j3) {
        return this.f144939a.m131144b(this.f144940b.mo130706a(), j3, "last " + mo130141a() + " scan attempt");
    }
}
