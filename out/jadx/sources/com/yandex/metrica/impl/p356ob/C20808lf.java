package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.lf */
/* JADX INFO: loaded from: classes2.dex */
public class C20808lf implements InterfaceC20835mf {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20816ln f148149a;

    public C20808lf() {
        this(new C20816ln());
    }

    @VisibleForTesting
    C20808lf(@NonNull C20816ln c20816ln) {
        this.f148149a = c20816ln;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20835mf
    @NonNull
    /* JADX INFO: renamed from: a */
    public byte[] mo131022a(@NonNull C20432Xe c20432Xe, @NonNull C20756jh c20756jh) {
        byte[] bArrM131472a = new byte[0];
        try {
            bArrM131472a = C20368V0.m131472a(c20432Xe.f146745b);
        } catch (Throwable unused) {
        }
        byte[] bArrMo132132a = this.f148149a.m132610a(c20432Xe.f146761r).mo132132a(bArrM131472a);
        return bArrMo132132a == null ? new byte[0] : bArrMo132132a;
    }
}
