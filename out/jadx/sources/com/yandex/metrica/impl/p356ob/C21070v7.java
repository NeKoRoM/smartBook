package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.v7 */
/* JADX INFO: loaded from: classes4.dex */
public class C21070v7 implements InterfaceC20614ea<C20908p7, byte[]> {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C21097w7<C20908p7> f148948a;

    public C21070v7() {
        this(new C21097w7(new C19976F7()));
    }

    @VisibleForTesting
    C21070v7(@NonNull C21097w7<C20908p7> c21097w7) {
        this.f148948a = c21097w7;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: a */
    public C20908p7 mo130023a(@NonNull byte[] bArr) {
        throw new UnsupportedOperationException();
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public byte[] m133154a(@NonNull C20908p7 c20908p7) {
        return this.f148948a.m133323a(c20908p7);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20614ea
    @NonNull
    /* JADX INFO: renamed from: b */
    public byte[] mo130024b(@NonNull C20908p7 c20908p7) {
        return this.f148948a.m133323a(c20908p7);
    }
}
