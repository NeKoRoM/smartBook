package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.We */
/* JADX INFO: loaded from: classes11.dex */
public class C20407We implements InterfaceC20835mf {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20816ln f146649a;

    public C20407We() {
        this(new C20816ln());
    }

    @VisibleForTesting
    C20407We(@NonNull C20816ln c20816ln) {
        this.f146649a = c20816ln;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20835mf
    @NonNull
    /* JADX INFO: renamed from: a */
    public byte[] mo131022a(@NonNull C20432Xe c20432Xe, @NonNull C20756jh c20756jh) {
        String str = c20432Xe.f146745b;
        return this.f146649a.m132610a(c20432Xe.f146761r).mo132132a(str != null ? C20196O2.m130864c(str) : new byte[0]);
    }
}
